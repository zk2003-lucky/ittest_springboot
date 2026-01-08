import instance from "@/utils/Request";
import type{ PageUserDTO, UserDetailVO, UserDTO, UserVO } from "./types";

/**
 * 分页查询用接口API
 */
export const usePageUserApi=(param:PageUserDTO)=>{
    return instance.post<any,IResponse<Page<UserVO>>>("/admin/user/page",param)
}

/**
 * 新增用户接口API
 */
export const useAddUserApi=(param:UserDTO)=>{
    return instance.post<any,IResponse>("/admin/user/create",param)
}

/**
 * 用户详情接口API
 */
export const useUserDetailApi=(userId:number)=>{
    return instance.get<any,IResponse<UserDetailVO>>(`/admin/user/${userId}/get`)
}

/**
 * 更新用户接口API
 */
export const useUpdateUserApi=(param:UserDTO)=>{
    return instance.put<any,IResponse>("/admin/user/update",param)
}

/**
 * 删除用户接口API
 */
export const useDeleteUserApi=(userIds:number[])=>{
    return instance.delete<any,IResponse>("/admin/user/remove",{
        data:userIds
    })
}

/**
 * 列表重置密码接口API
 */
export const useResetPasswordApi=(userId:number)=>{
    return instance.put<any,IResponse>(`/admin/user/${userId}/pwd/reset`)
}