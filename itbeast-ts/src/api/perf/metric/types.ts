/**
 * 分页获取绩效指标请求体
 */
export interface PagePerfMetricDTO extends BasePageDTO {
   
    status?: string;
    projectId?: number;


}
/**
 * 新增/编辑绩效指标
 */
export interface PerfMetricDTO {
    id?: number;
    metricName: string;
    targetValue: number;
    projectId: number;
    remark?: string
    status: string;

}

/**
 * 绩效指标分页响应
 */
export interface PerfMetricVO {
    id: number;
    name: string;
    projectId: number;
    projectName: string;
    metricName: string;
    targetValue: number;
    status: string;
    remark: string
    gmtCreate: string;
    gmtModified: string;
}

/**
 * 绩效指标详情
 */
export interface PerfMetricDetailVO {
    id?: number;
    metricName: string;
    targetValue: number;
    projectId: number;
    remark?: string
    status: string;
}

