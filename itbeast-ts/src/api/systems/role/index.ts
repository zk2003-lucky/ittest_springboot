import instance from "@/utils/Request";
import type{ PageRoleDTO, RoleDetailVO, RoleDTO, RoleOptionsVO, RoleVO } from "./types";


/**
 * 分页查询角色接口API
 */
export const usePageRoleApi=(param:PageRoleDTO)=>{
    return instance.post<any,IResponse<Page<RoleVO>>>("/admin/role/page",param)
}

/**
 * 新增角色接口API
 */
export const useAddRoleApi=(param:RoleDTO)=>{
    return instance.post<any,IResponse>("/admin/role/create",param)
}

/**
 * 角色详情接口API
 */
export const useDetailRoleApi=(roleId:number)=>{
    return instance.get<any,IResponse<RoleDetailVO>>(`/admin/role/${roleId}/get`)
}

/**
 * 角色编辑接口APi
 */

export const useUpdateRoleApi=(param:RoleDTO)=>{
    return instance.put<any,IResponse>("/admin/role/update",param)
}

/**
 * 删除角色接口API
 */
export const useDeleteRoleApi=(ids:number[])=>{
    return instance.delete<any,IResponse>("/admin/role/remove",{
        data:ids
    })
}




/**
 * 角色列表接口API
 */
export const useRoleOptionsApi=(pattern?:string)=>{
    return instance.get<any,IResponse<RoleOptionsVO[]>>("/admin/role/option/list",{
        params:{
            'pattern':pattern
        }
    })
}

