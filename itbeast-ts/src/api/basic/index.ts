import instance from "@/utils/Request"
import type { DictOptionVO, NavMenuVO } from "./types"

/**
 * 左侧导航栏菜单接口API
 */
export const useGetNavMenusApi=()=>{
    return instance.get<any,IResponse<NavMenuVO[]>>('/admin/basic/data/nav/list')
}


/**
 * 用户拥有权限编码集合接口API
 */
export const useGetPermsApi=()=>{
    return instance.get<any,IResponse<string[]>>('/admin/basic/data/perm/list')
}

/**
 * 获取所有字典数据api
 */
export const useGetAllDictTypeApi=()=>{
    return instance.get<any,IResponse<DictOptionVO[]>>("/admin/basic/data/type/list")
}


