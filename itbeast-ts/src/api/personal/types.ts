/**
 * 个人资料响应VO
 */
export interface ProfileVO{
    id:number;
    username:string;
    nickName:string;
    realName:string;
    avatar:string;
    phone:string;
    email:string;
    roleName:string;
    deptName:string;
    gender:string;
    loginIp:string;
    loginLocation:string;
    loginLastTime:string;
    gmtCreate:string;
}

export interface ProfileDTO{
    username?:string;
    nickName?:string;
    phone?:string;
    email?:string;
    avatar?:string;
    gender?:string;
    deptId?:number;
    realName?:string;
}

/**
 * 账号安全校验DTO
 */
export interface BindAccountDTO{
    account:string;
    code:string;
    ticket?: string;
}

/**
 * 账号安全校验DTO
 */
export interface AccountVerifyDTO{
    account:string;
    code:string;
}

/**
 * 个人中心更新密码请求DTO
 */
export interface UpdatePasswordDTO{
    oldPwd:string;
    newPwd:string
    rePwd:string;
}

/**
 * 已帮定的三方账号VO
 */
export interface SocialUserDetailVO{
    id:number;
    username:string;
    nickName:string;
    userId:number;
}

/**
 * 已绑三方账号列表VO
 */
export interface SocialUserBindsVO{
    id:number;
    channelName:string;
    channelType:string;
    channelIcon:string;
    iconType:boolean;
    socialUserDetailVO:SocialUserDetailVO
}

/**
 * 个人中心系统用户绑定三方账号请求DTO
 */
export interface SocialBindingDTO{
    socialUserId:number;
    userId:number;
    socialChannelType:string;
}