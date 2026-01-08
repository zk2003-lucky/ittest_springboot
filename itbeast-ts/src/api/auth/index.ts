import instance from "@/utils/Request"
import type { AccountLoginDTO, AccountRegisterDTO,LoginVO, LogoutDTO } from "./types"

/**
 * 账号登录API
 */
export const useAccountLoginApi = (param: AccountLoginDTO) => {
    return instance.post<any, IResponse<LoginVO>>('/admin/auth/account/login', param)
}

/**
 * 刷新token 接口API
 */
export const useRefreshTokenApi=(data:string)=>{
    return instance.post<any,IResponse<string>>('/admin/auth/token/refresh',{
        refreshToken:data
    })
}

/**
 * 账号注册
 */
export const useAccountRegisterApi=(param:AccountRegisterDTO)=>{
    return instance.post<any,IResponse<LoginVO>>('/admin/auth/account/register',param)
}



/**
 * 登出接口API
 */
export const useLogoutApi=(param:LogoutDTO)=>{
    return instance.post<any,IResponse>('/admin/auth/logout',param)
}
