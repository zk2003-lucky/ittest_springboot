import instance from "@/utils/Request"
import type {  MenuDetailVO, MenuDTO, MenuOptionsVO, MenusDTO, MenusVO } from "./types"

/**
 * 菜单管理列表接口API
 */
export const useGetMenusApi=(param:MenusDTO)=>{
    return instance.post<any,IResponse<MenusVO[]>>('/admin/menu/list',param)
}

/**
 * 新增菜单权限接口API
 */
export const useAddMenuApi=(param:MenuDTO)=>{
    return instance.post<any,IResponse>("/admin/menu/create",param)
}

/**
 * 获取菜单选项树接口API
 */
export const useMenuTreeOptionsApi=(includeRoot?:boolean,excludeBtn?:boolean,id?:number)=>{
    return instance.get<any,IResponse<MenuOptionsVO[]>>("/admin/menu/option/list",{params:{menuId:id??null,excludeBtn:excludeBtn,includeRoot:includeRoot}})
}

/**
 * 菜单详情接口API
 */
export const useGetMenuDetailApi=(menuId:number)=>{
    return instance.get<any,IResponse<MenuDetailVO>>(`/admin/${menuId}/menu/get`)
}

/**
 * 更新菜单接口API
 */
export const useUpdateMenuApi=(param:MenuDTO)=>{
    return instance.put<any,IResponse>('/admin/menu/update',param)
}

/**
 * 删除菜单接口API
 */
export const useDeleteMenuApi=(menuId:number)=>{
    return instance.delete<any,IResponse>(`/admin/${menuId}/menu/remove`)
  }
