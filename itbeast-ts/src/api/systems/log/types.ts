export interface PageOperationLogDTO extends BasePageDTO{
    operationName?: string,
    ip?: string,
    moduleType?: string,
    operationType?: string,
    status?: number,
    startTime?: string,
    endTime?: string
    timeRange?:[string,string],
    ids?:number[];
    pageStart?:number;
    pageEnd?:number
}

export interface OperationLogVO {
    id:number;
    createName:string;
    description:string;
    moduleType:string;
    operationType:string;
    moduleTypeName:string;
    operationTypeName:string;
    method:string;
    requestMethod:string;
    costTime:string;
    requestUrl:string;
    requestParam:string;
    ip:string;
    ipInfo:string;
    browser:string;
    browserVersion:string;
    os:string;
    status:number;
    statusName:string
    result:string;
    gmtCreate:string;
}
