import instance from "@/utils/Request";
import type { NoticeDetailVO, NoticeDTO, NoticeVO, PageNoticeDTO } from "./types";


/**
 * 分页查询公告接口API
 */
export const usePageNoticeApi=(param:PageNoticeDTO)=>{
    return instance.post<any,IResponse<Page<NoticeVO>>>("/admin/notice/page",param)
}

/**
 * 新增公告接口API
 */
export const useAddNoticeApi=(param:NoticeDTO)=>{
    return instance.post<any,IResponse>("/admin/notice/create",param)
}

/**
 * 公告详情接口API
 */
export const useDetailNoticeApi=(noticeId:number)=>{
    return instance.get<any,IResponse<NoticeDetailVO>>(`/admin/notice/${noticeId}/get`)
}

/**
 * 公告编辑接口APi
 */

export const useUpdateNoticeApi=(param:NoticeDTO)=>{
    return instance.put<any,IResponse>("/admin/notice/update",param)
}

/**
 * 删除公告接口API
 */
export const useDeleteNoticeApi=(ids:number[])=>{
    return instance.delete<any,IResponse>("/admin/notice/remove",{
        data:ids
    })
}



