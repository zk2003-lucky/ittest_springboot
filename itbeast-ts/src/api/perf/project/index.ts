import instance from "@/utils/Request"
import type { PagePerfProjectDTO, PerfProjectDetailVO, PerfProjectDTO, PerfProjectVO } from "./types"
import type { PostVO } from "@/api/systems/post/types"



/**
 * 分页获取绩效项目api
 */
export const usePagePerfProjectListApi=(param:PagePerfProjectDTO)=>{
    return instance.post<any,IResponse<Page<PerfProjectVO>>>("/admin/perf/project/page",param)
}

/**
 * 新增绩效项目api
 */
export const useAddPerfProjectApi=(param:PerfProjectDTO)=>{
    return instance.post<any,IResponse<any>>("/admin/perf/project/create",param)
}

/**
 * 编辑绩效项目api
 */
export const useUpdatePerfProjectApi=(param:PerfProjectDTO)=>{
    return instance.put<any,IResponse<any>>("/admin/perf/project/update",param)
}

/**
 * 获取绩效项目详情api
 */
export const useDetailPerfProjectApi=(id:number)=>{
    return instance.get<any,IResponse<PerfProjectDetailVO>>(`/admin/perf/project/${id}/get`)
}

/**
 * 批量删除绩效项目api
 */
export const useDeletedPerfProjectsApi=(ids:number[])=>{
    return instance.delete<any,IResponse<any>>(`/admin/perf/project/remove`,{data:ids})
}
/**
 * 岗位列表接口API
 */
export const usePostOptionsApi=(pattern?:string)=>{
    return instance.get<any,IResponse<PostVO[]>>("/admin/post/option/list",{
        params:{
            'pattern':pattern
        }
    })
}





