import instance from "@/utils/Request"
import type { PagePostDTO, PostDTO, PostDetailVO, PostVO } from "./types"


/**
 * 分页获取岗位数据api
 */
export const usePagePostListApi = (param: PagePostDTO) => {
    return instance.post<any, IResponse<Page<PostVO>>>("/admin/post/page", param)
}

/**
 * 新增岗位api
 * @param PostDTO 
 * @returns 
 */
export const useAddPostApi = (param: PostDTO) => {
    return instance.post<any, IResponse<boolean>>("/admin/post/create", param)
}

/**
 * 编辑岗位api
 * @param PostDTO 
 * @returns 
 */
export const useUpdatePostApi = (param: PostDTO) => {
    return instance.put<any, IResponse<boolean>>("/admin/post/update", param)
}

/**
 * 岗位详情api
 * @param postId 
 * @returns 
 */
export const usePostDetailApi = (postId: number) => {
    return instance.get<any, IResponse<PostDetailVO>>(`/admin/post/${postId}/get`)
}

/**
 * 删除岗位api
 * @returns 
 */
export const useDeletedPostApi = (param: number[]) => {
    return instance.delete<any, IResponse<boolean>>("/admin/post/remove", { data: param })
}

/**
 * 通过岗位名称获取所有岗位(每次最多返回100条数据)api
 * @param pattern 
 * @returns 
 */
export const useGetPostOptionsApi = (pattern: string) => {
    return instance.get<any, IResponse<PostVO[]>>("/admin/post/option/list", { params: { 'pattern': pattern } })
}

