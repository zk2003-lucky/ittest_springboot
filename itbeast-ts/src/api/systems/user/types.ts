import type { RoleOptionsVO } from "../role/types";


/**
 * 用户分页请求DTO
 */
export interface PageUserDTO extends BasePageDTO {
    username?: string;
    status?: string;
    startTime?: string;
    endTime?: string;
    timeRange?: [string, string];
    deptId?:number;
    roleId?:number;
    dataScopeId?:number;
}

/**
 * 用户响应VO
 */
export interface UserVO  {
    id: number;
    nickName: string;
    email: string;
    phone: string;
    deptId:number;
    deptName:string;
    gmtCreate: string;
    gmtModified: string;
    status: string;
    statusName: string;
    avatar:string;
}

/**
 * 新增/编辑用户请求DTO
 */
export interface UserDTO{
    id?:number;
    username:string;
    realName:string;
    phone?:string;
    email?:string;
    status:string;
    gender?:string;
    roleIds?:number[];
    deptId?:number;
    avatar?:string;
    postId?:number;
}

/**
 * 用户详情VO
 */
export interface UserDetailVO{
    id:number;
    username:string;
    phone:string;
    avatar:string;
    email:string;
    status:string;
    deptId:number;
    gender:string;
    roleIs:number[];
    roles:RoleOptionsVO[];
}