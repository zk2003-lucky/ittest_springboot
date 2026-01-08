import instance from "@/utils/Request"
import type { PagePerfEvaluationDTO, PerfEvaluationVO } from "./types"


/**
 * 分页获取绩效考核api
 */
export const usePagePerfEvaluationListApi=(param:PagePerfEvaluationDTO)=>{
    return instance.post<any,IResponse<Page<PerfEvaluationVO>>>("/admin/perf/evaluation/page",param)
}
/**
 * 批量删除绩效考核api
 */
export const useDeletedPerfEvaluationApi=(ids:number[])=>{
    return instance.delete<any,IResponse<any>>(`/admin/perf/evaluation/remove`,{data:ids})
}