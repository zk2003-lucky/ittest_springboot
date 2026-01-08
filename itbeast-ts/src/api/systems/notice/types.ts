export interface PageNoticeDTO extends BasePageDTO {
    title?:string;
    startTime?:string;
    endTime?:string;
    timeRange?: [string, string]
}

export interface NoticeDTO {
    id?:number;
    title:string;
    content:string;
 
}

export interface NoticeVO{
    id:number;
    title:string;
    content:string;
    gmtCreate:string;
    gmtModified:string;
}

export interface NoticeDetailVO{
    id:number;
    title:string;
    content:string;
}