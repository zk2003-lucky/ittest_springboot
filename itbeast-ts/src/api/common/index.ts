import instance from "@/utils/Request"
import type { CaptchaDTO, CaptchaVO } from "./types"

/**
 * 获取图文验证码API
 */
export const useGetCaptchaApi=(data:CaptchaDTO)=>{
    return instance.get<any,IResponse<CaptchaVO>>('/common/captcha/get',{
        params:data
    })
}

/**
 * 上传图片接口
 * @param file 
 * @returns 
 */
export const useUploadImageApi = (data: FormData) => {
    return instance.post<any, IResponse<string>>("/common/image/create", 
        data
    , {
        headers: {
            'Content-Type': 'multipart/form-data'
        }
    })
}