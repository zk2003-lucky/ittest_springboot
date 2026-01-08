import instance from "@/utils/Request"
import type { PagePerfMetricDTO, PerfMetricDetailVO, PerfMetricDTO, PerfMetricVO } from "./types"




/**
 * 分页获取绩效指标api
 */
export const usePagePerfMetricListApi=(param:PagePerfMetricDTO)=>{
    return instance.post<any,IResponse<Page<PerfMetricVO>>>("/admin/perf/metric/page",param)
}

/**
 * 新增绩效指标api
 */
export const useAddPerfMetricApi=(param:PerfMetricDTO)=>{
    return instance.post<any,IResponse<any>>("/admin/perf/metric/create",param)
}

/**
 * 编辑绩效指标api
 */
export const useUpdatePerfMetricApi=(param:PerfMetricDTO)=>{
    return instance.put<any,IResponse<any>>("/admin/perf/metric/update",param)
}

/**
 * 获取绩效指标详情api
 */
export const useDetailPerfMetricApi=(id:number)=>{
    return instance.get<any,IResponse<PerfMetricDetailVO>>(`/admin/perf/metric/${id}/get`)
}

/**
 * 批量删除绩效指标api
 */
export const useDeletedPerfMetricsApi=(ids:number[])=>{
    return instance.delete<any,IResponse<any>>(`/admin/perf/metric/remove`,{data:ids})
}
/**
 * 根据项目ID获取绩效指标列表api
 */
export const useDictDataListApi=(projectId:number)=>{
    return instance.get<any,IResponse<PerfMetricVO[]>>(`/admin/perf/metric/${projectId}/list`)
}




