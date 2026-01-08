import instance from "@/utils/Request"
import type {OperationLogVO, PageOperationLogDTO } from "./types"

/**
 * 分页查询操作日志接口API
 */
export const usePageOperationLogApi=(param:PageOperationLogDTO)=>{
    return instance.post<any,IResponse<Page<OperationLogVO>>>("/admin/log/op/get",param)
}

/**
 * 删除操作日志接口API
 */
export const useDeleteOperationLog=(ids:number[])=>{
    return instance.delete<any,IResponse>("/admin/log/op/remove",{
        data:ids
    })
}

