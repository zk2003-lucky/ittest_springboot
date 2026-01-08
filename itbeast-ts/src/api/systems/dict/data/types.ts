/**
 * 标签列表查询
 */
export interface DictDataListDTO {
    dictLabel?: string;
    dictCode?: string;
    status?: string
}
/**
 * 分页获取字典数据请求条件
 */
export interface PageDictDataDTO extends BasePageDTO {
    dictCode: string;
    dictLabel?: string;
    status?: string;

}
/**
 * 新增/编辑字典类型值
 */
export interface DictDataDTO {
    id?: number;
    dictCode: string;
    dictLabel: string
    dictValue: string;
    status?: string;
    remark?: string;

}


/**
 * 字典标签详情
 */
export interface DictDataVO {
    id: number;
    dictCode: string;
    dictLabel: string
    dictValue: string;
    status: string;
    remark: string;
    gmtCreate: string;
    gmtModified: string;
}

export interface DictDataDetailVO {
    id: number;
    dictCode: string;
    dictLabel: string
    dictValue: string;
    status: string;
    statusName: string;
    remark: string;
    gmtCreate: string;
    gmtModified: string;
}
