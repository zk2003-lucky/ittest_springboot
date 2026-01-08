import instance from "@/utils/Request"
import type { PerfEvaluationDetailDTO, PerfEvaluationDetailVO, PerfEvaluationDTO } from "./types"

export const usePerfMetricDetailByIdApi=(evaluationId:number)=>{
    return instance.get<any,IResponse<PerfEvaluationDetailVO>>(`/admin/perf/evaluation/${evaluationId}/get`)
}
export const usePerfMetricDetailApi=(param:PerfEvaluationDetailDTO)=>{
    return instance.post<any,IResponse<PerfEvaluationDetailVO>>(`/admin/perf/evaluation/get`,param)
}
export const usePerfMetricCreateOrUpdateApi=(param:PerfEvaluationDTO)=>{
    return instance.post<any,IResponse<PerfEvaluationDetailVO>>(`/admin/perf/evaluation/createOrUpdate`,param)
}