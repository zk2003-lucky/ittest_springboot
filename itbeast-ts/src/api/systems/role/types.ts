export interface PageRoleDTO extends BasePageDTO{
    name?: string;
    status?: string;
    startTime?: string;
    endTime?: string;
    timeRange?: [string, string]
}

export interface RoleVO{
    id: number;
    status: string;
    statusName:string;
    name: string;
    remark: string;
    gmtCreate:string;
    gmtModified:string;
}
export interface RoleOptionsVO{
    id: number;
    name: string;
}
export interface RoleDTO{
    id?:number,
    name:string,
    status:string,
    remark?: string,
    menuIds?:number[],
    isDefault?:string
}

export interface RoleDetailVO{
    id:number,
    name:string,
    status:string,
    remark: string,
    sort: number,
    menuIds?:number[]
}

