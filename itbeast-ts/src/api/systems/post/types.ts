export interface PagePostDTO extends BasePageDTO{
    postCode?:string;
    postName?:string;
    status?:string;
}
export interface PostDTO{
    id?:number;
    postCode:string;
    postName:string;
    status:string;
    postSort:number;
}
export interface PostVO{
    id:number;
    postCode:string;
    postName:string;
    status:string;
    postSort:number;
    gmtCreate:string;
    gmtModified:string;
}

export interface PostDetailVO{
    id:number;
    postCode:string;
    postName:string;
    status:string;
    postSort:number;
}