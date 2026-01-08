/**
 * 
 * @param url 获取assets静态资源
 * @returns 
 */
const getAssetsFile = (url: string) => {
  return new URL(`../assets/images/${url}`, import.meta.url).href;
}

/**
 * 手机号校验
 * @param phoneNumber 
 * @returns 
 */
const validatePhoneNumber = (phoneNumber: string): boolean => {

  const phoneNumberRegex: RegExp = /^1(3\d|4[5-9]|5[0-35-9]|6[2567]|7[0-8]|8\d|9[0-35-9])\d{8}$/;
  return phoneNumberRegex.test(phoneNumber);
}

/**
 * 密码校验
 * 以字母开头，长度在6~18之间，只能包含字母、数字和下划线
 */
const validatePassword = (password: string): boolean => {

  const passwordRegex: RegExp = /^[a-zA-Z]\w{5,17}$/;
  return passwordRegex.test(password);
}
/**
 * 邮箱校验
 * 
 */
const validateEmail = (email: string): boolean => {

  const emaileRegex: RegExp = /^[A-Za-z0-9\u4e00-\u9fa5]+@[a-zA-Z0-9_-]+(\.[a-zA-Z0-9_-]+)+$/;
  return emaileRegex.test(email);
}

/**
 * 校验验证码
 */
const validateCode = (code: string): boolean => {

  const codeRegex: RegExp = /^[0-9]\d{5}$/;
  return codeRegex.test(code);
}

/**
 * 是否外链
 * @param link 
 * @returns 
 */
const isExternalLink = (link: string): boolean => {
  const regex = /^(http|https|ftp):\/\/[^\s/$.?#].[^\s]*$/;
  return regex.test(link);
};

/**
 * 获取本地src/assets/icons下的svg图标
 */

let imageList = import.meta.glob('/src/assets/icons/*.svg*', { eager: true});
const svgNames: string[]=Object.keys(imageList).map((key) => { 
  // 正则表达式匹配最后一个 '/' 字符之后的所有字符直到 '.svg'
  const match = key.match(/([\w-]+)\.svg$/);
  // 如果匹配到，返回分组1即文件名，否则返回空字符串
  return match ? match[1] : '';
});

/**
 * 
 * @param phone 手机号脱敏
 * @returns 
 */
const desensitizePhone = (phone: string) => {
  if (phone && phone.length === 11) {
    return phone.replace(/^(\d{3})\d{4}(\d{4})$/, '$1****$2');
  } else {
    return phone
  }
}

/**
* 
* @param idCard 身份证号脱敏
* @returns 
*/
const desensitizeIDCard = (idCard: string) => {
  if (idCard && (idCard.length === 15 || idCard.length === 18)) {
    return idCard.replace(/^(.{6})(?:\d+)(.{4})$/, '$1****$2');
  } else {
    return idCard
  }
}

/**
* 
* @param email 邮箱脱敏
* @returns 
*/
const desensitizeEmail = (email: string) => {
  const atIndex = email.indexOf('@');
  if (email && atIndex > 0) {
    const prefix = email.substring(0, atIndex);
    const suffix = email.substring(atIndex);
    const maskedPrefix = prefix.length > 3 ? prefix.slice(0, 3) + '*'.repeat(prefix.length - 3) : prefix;
    return maskedPrefix + suffix;
  } else {
    return email;
  }


}
const isNullOrEmpty = (str: string | null | undefined) => {
  return !str || str.length === 0;
}
/**
* 检测图片
*/
const isImageValid = (fileName: string): boolean => {
  const phoneNumberRegex: RegExp = /.+\.(jpg|jpeg|png)$/;
  return phoneNumberRegex.test(fileName);
}
/**
 * 属性结构通用工具类
 * 设置节点都可以选中或者都不能选中
 * @param nodes 
 * @param disabled 
 * @returns 
 */
const traverseTreeDisabled = <T extends TreeNode<T>>(nodes: T[], disabled: boolean) => {
  if (!nodes || nodes.length === 0) {
    return; // 如果节点列表为空或未定义，则不执行任何操作
  }

  for (const node of nodes) {
    node.disabled = disabled; // 设置当前节点的 disabled 状态
    if (node.children && node.children.length > 0) {
      // 使用 T[] 类型来递归子节点列表
      traverseTreeDisabled(node.children as T[], disabled); // 强制类型转换，因为 children 应当是 T 类型的数组
    }
  }
};
/**
* 字节转换具体文件大小
* @param size 
* @returns 
*/
const getfilesize = (size: number) => {
  if (!size) return "";
  const num = 1024.00; //byte
  if (size < num) {
    return size + "B";
  } else if (size < Math.pow(num, 2)) {
    return (size / num).toFixed(2) + "KB"; //kb
  } else if (size < Math.pow(num, 3)) {
    return (size / Math.pow(num, 2)).toFixed(2) + "MB"; //M
  } else if (size < Math.pow(num, 4)) {
    return (size / Math.pow(num, 3)).toFixed(2) + "G"; //G
  }
  return (size / Math.pow(num, 4)).toFixed(2) + "T"; //T
}
const getUploadSpeed = (fileSize: number, uploadTime: number) => {
  // 计算上传速度（字节/秒）
  const uploadSpeed = fileSize / uploadTime;

  // 将上传速度转换为更常见的单位（如千字节/秒或兆字节/秒）
  if (uploadSpeed < 1024) {
    return uploadSpeed.toFixed(2) + ' b/S';
  } else if (uploadSpeed < 1024 * 1024) {
    return (uploadSpeed / 1024).toFixed(2) + ' kb/s';
  } else {
    return (uploadSpeed / (1024 * 1024)).toFixed(2) + ' mb/S';
  }
}

const isEmpty = (str?: string): boolean => {
  if (
    str === null ||
    str === '' ||
    str === undefined ||
    str.length === 0
  ) {
    return true
  } else {
    return false
  }
};
 const getRandomInteger = (min: number, max: number) => {
  return Math.floor(Math.random() * (max - min + 1)) + min;
}

export default {
  getAssetsFile,
  validatePhoneNumber,
  validatePassword,
  validateEmail,
  validateCode,
  isExternalLink,
  svgNames,
  desensitizePhone,
  desensitizeEmail,
  desensitizeIDCard,
  isNullOrEmpty,
  isImageValid,
  traverseTreeDisabled,
  getfilesize,
  getUploadSpeed,
  isEmpty,
  getRandomInteger
}