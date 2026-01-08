import instance from "@/utils/Request"
import type{ DeptDTO, DeptDetailVO, DeptOptionVO, DeptVO, DeptsDTO } from "./types"

/**
 * 获取部门选项树api
 */
export const useDeptTreeOptionsApi = (id?: number, includeRoot?: boolean) => {
    return instance.get<any, IResponse<DeptOptionVO[]>>("/admin/dept/option/list",
        {
            params: {
                id: id,
                includeRoot: includeRoot
            }
        }
    )
}

/**
 * 获取部门列表api
 */
export const useDeptListApi = (param: DeptsDTO) => {
    return instance.post<any, IResponse<DeptVO[]>>("/admin/dept/list", param)
}

/**
 * 获取部门详情api
 */
export const useDeptDetailApi = (deptId: number) => {
    return instance.get<any, IResponse<DeptDetailVO>>(`/admin/${deptId}/dept/get`)
}
/**
 * 新增部门api
 */
export const useAddDeptApi = (param: DeptDTO) => {
    return instance.post<any, IResponse>("/admin/dept/create", param)
}

/**
 * 更新部门api
 */
export const useUpdateDeptApi = (param: DeptDTO) => {
    return instance.put<any, IResponse>("/admin/dept/update", param)
}

/**
 * 删除部门api
 */
export const useDeleteDeptApi = (deptId: number) => {
    return instance.delete<any, IResponse>(`/admin/${deptId}/dept/remove`)
}