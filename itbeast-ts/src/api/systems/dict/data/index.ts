import instance from "@/utils/Request"
import type { DictDataDetailVO, DictDataDTO, DictDataVO, PageDictDataDTO } from "./types"

/**
 * 分页获取字典标签数据
 */
export const usePageDictDataListApi=(param:PageDictDataDTO)=>{
    return instance.post<any,IResponse<Page<DictDataVO>>>("/admin/dict/data/page",param)
}

/**
 * 获取数据字典标签值列表api
 */
export const useDictDataListApi=(dictCode:string)=>{
    return instance.get<any,IResponse<DictDataVO[]>>(`/admin/dict/${dictCode}/data/list`)
}
/**
 * 获取数据字典标签值详情api
 */
export const useDetailDictDataApi=(id:number)=>{
    return instance.get<any,IResponse<DictDataDetailVO>>(`/admin/dict/${id}/data/get`)
}

/**
 * 新增数据字典标签api
 */
export const useAddDictDataApi=(param:DictDataDTO)=>{
    return instance.post<any,IResponse<any>>("/admin/dict/data/create",param)
}

/**
 * 编辑数据字典标签api
 */
export const useUpdateDictDataApi=(param:DictDataDTO)=>{
    return instance.put<any,IResponse<any>>("/admin/dict/data/update",param)
}


/**
 * 删除数据字典标签api
 */
export const useDeletedDictDatasApi=(ids:number[])=>{
    return instance.delete<any,IResponse<any>>(`/admin/dict/data/remove`,{data:ids})
}

