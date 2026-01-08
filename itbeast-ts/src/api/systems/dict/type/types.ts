/**
 * 分页获取数据字典请求体
 */
export interface PageDictTypeDTO extends BasePageDTO {
    dictCode?: string;
    dictName?: string;
    status?: string;
    startTime?: string;
    endTime?: string;
    timeRange?: [string, string]

}
/**
 * 新增/编辑字典
 */
export interface DictTypeDTO {
    id?: number;
    dictName: string;
    dictCode: string;
    status?: string;
    remark?: string

}

/**
 * 数据字典分页响应
 */
export interface PageDictTypeVO {
    id: number;
    dictName: string;
    dictCode: string;
    status: string;
    statusName: string;
    remark: string
    gmtCreate: string;
    gmtModified: string;
}

/**
 * 数据字典详情
 */
export type DictTypeDetailVO = Omit<DictTypeDTO,'statusName'>

