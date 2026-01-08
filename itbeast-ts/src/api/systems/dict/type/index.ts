import instance from "@/utils/Request"
import type { DictTypeDTO, DictTypeDetailVO, PageDictTypeDTO, PageDictTypeVO } from "./types"


/**
 * 分页获取数据字典api
 */
export const usePageDictTypeListApi=(param:PageDictTypeDTO)=>{
    return instance.post<any,IResponse<Page<PageDictTypeVO>>>("/admin/dict/type/page",param)
}

/**
 * 新增数据字典api
 */
export const useAddDictTypeApi=(param:DictTypeDTO)=>{
    return instance.post<any,IResponse<any>>("/admin/dict/type/create",param)
}

/**
 * 编辑数据字典api
 */
export const useUpdateDictTypeApi=(param:DictTypeDTO)=>{
    return instance.put<any,IResponse<any>>("/admin/dict/type/update",param)
}

/**
 * 获取数据字典详情api
 */
export const useDetailDictTypeApi=(id:number)=>{
    return instance.get<any,IResponse<DictTypeDetailVO>>(`/admin/dict/${id}/type/get`)
}

/**
 * 批量删除数据字典api
 */
export const useDeletedDictTypesApi=(dictCodes:string[])=>{
    return instance.delete<any,IResponse<any>>(`/admin/dict/type/remove`,{data:dictCodes})
}

/**
 * 刷新数据字典缓存接口
 */
export const useRefreshCacheApi=()=>{
    return instance.delete<any,IResponse<any>>('/admin/dict/type/refresh')
}



