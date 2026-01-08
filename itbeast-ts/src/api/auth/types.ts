export interface Login {
    account: string;
}

export interface AccountLoginDTO extends Login {
    password: string;
    //图文验证码逻辑
    captcha: string;
    captchaToken: string;
    socialUserId?: number;
    channelType?:string;
    
}

export interface LoginVO{
    id:number,
    avatar:string;
    accessToken:string;
    refreshToken:string;
    username:string;
    nickName:string;
    realName:string;
    phone:string;
    email:string;
    gender:string;
}

export interface Register{
    username:string;
    password:string;
    socialUserId?: number;
    channelType?:string;
}

export interface AccountRegisterDTO extends Register{
    captchaToken:string;
    captcha:string;
    realName:string;
}



/**
 * 退出登录DTO
 */
export interface LogoutDTO{
    refreshToken:string
}