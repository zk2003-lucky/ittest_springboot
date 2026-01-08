// signatureUtil.js

import {md5} from "js-md5";

export function signatureGenerate(data:any,params:any,url:string|undefined,timestamp: number, nonce: string,secret:string){


  // post参数
  let dataStr = dataSerialize(dataSort(data))
  //get 参数
  let paramStr=dataSerialize(dataSort(params))
  // 生成签名

  let str = dataStr+paramStr + "secret=" + secret +"&nonce="+nonce+ "&timestamp=" + timestamp + "&url=" + url


  return md5(str).toLocaleUpperCase()
}

// 参数排序
function dataSort(obj: any): Record<string, any> {
  if (!obj || JSON.stringify(obj) === "{}") return {};

  // 递归序列化函数
  const serializeValue = (value: any): string => {
    if (value === null || value === undefined) return '';
    if (Array.isArray(value)) {
      // 处理数组中的嵌套对象
      return `[${value.map(item => serializeValue(item)).join(',')}]`;
    } else if (typeof value === 'object') {
      // 处理对象，转换为键值对字符串（如 "key1=value1&key2=value2"）
      const sortedObj = dataSort(value); // 递归排序
      return `{${Object.keys(sortedObj)
        .map(key => `${key}=${serializeValue(sortedObj[key])}`)
        .join(',')}}`;
    } else {
      // 基本类型直接返回
      return value;
    }
  };

  // 主逻辑：排序并序列化
  const sortedKeys = Object.keys(obj).sort();
  const newObj: Record<string, any> = {};
  sortedKeys.forEach(key => {
    const value = obj[key];
    if (value !== undefined && value !== null) {
      newObj[key] = serializeValue(value);
    }
  });

  return newObj;
}

// 参数序列化
function dataSerialize(sortObj:any){
  let strJoin = ''
  for(let key in sortObj){
    strJoin += key + "=" + sortObj[key] + "&"
  }
  return strJoin
}

