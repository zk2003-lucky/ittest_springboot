/**
 * 分页获取绩效项目请求体
 */
export interface PagePerfProjectDTO extends BasePageDTO {
   
    name?: string;


}
/**
 * 新增/编辑绩效项目
 */
export interface PerfProjectDTO {
    id?: number;
    name: string;
    deptId?: number;
    postId?: number;
    remark?: string

}

/**
 * 绩效项目分页响应
 */
export interface PerfProjectVO {
    id: number;
    name: string;
    deptId: number;
    postId: number;
    remark: string
    gmtCreate: string;
    gmtModified: string;
}

/**
 * 绩效项目详情
 */
export interface PerfProjectDetailVO {
    id: number;
    name: string;
    deptId: number;
    postId: number;
    remark?: string

}

