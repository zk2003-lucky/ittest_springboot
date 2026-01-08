export interface PagePerfEvaluationDTO extends BasePageDTO {
    username?:string,
    perfMonth?:string
}

export interface PerfEvaluationVO {
    id: number;
    deptName: string;
    postName: string;
    realName: string;
    username: string;
    perfMonth: string;
    score: number;
    grade: string;
    remark: string;
    gmtCreate: string;
    gmtModified: string;
}