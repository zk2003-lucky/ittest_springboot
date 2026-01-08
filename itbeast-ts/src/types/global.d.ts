/**
 * 全局响应封装
 */
declare interface IResponse<T = any> {
    code: number;
    message: string;
    data: T;
  }
  /**
  * 全局分页响应封装
  */
  declare interface Page<T = any> {
      list: T[];
      total: number;
  }
  /**
   * 分页请求父类
   */
  declare interface BasePageDTO {
      current?: number;
      size?: number;
  }

  /**
 * 通用树
 */
declare interface TreeNode<T>{
    /**
     * id
     */
    id: number,
    /**
     * 上级id
     */
    parentId: number,
    /**
     * 子级数据
     */
    children: T[]

    disabled: boolean
}

/**
 * dialog
 */
declare interface DialogInfo{
    visible: boolean,
    title: string
}


declare module 'virtual:svg-icons-register';

declare module 'lunar-javascript';