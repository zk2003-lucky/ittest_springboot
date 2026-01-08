import instance from "@/utils/Request"
import type{  ProfileDTO, ProfileVO, UpdatePasswordDTO} from "./types"

/**
 * 查询个人基本资料接口API
 */
export const useGetProfileApi=()=>{
    return instance.get<any,IResponse<ProfileVO>>('/admin/personal/profile/get')
}



/**
 * 更新用户基本资料API
 */
export const useUpdateProfileApi=(param:ProfileDTO)=>{
    return instance.put<any,IResponse>('/admin/personal/profile/update',param)
}

/**
 * 个人中心更换密码API
 * @param data 
 * @returns 
 */
export const useUpdatePasswordApi = (param: UpdatePasswordDTO) => {
	return instance.post<any, IResponse>('/admin/personal/pwd/update', param)
}

/**
 * 上传图片接口
 * @param file 
 * @returns 
 */
export const useUploadAvatarImageApi = (data: FormData) => {
    return instance.post<any, IResponse<string>>("/admin/personal/avatar/create", 
        data
    , {
        headers: {
            'Content-Type': 'multipart/form-data'
        }
    })
}



