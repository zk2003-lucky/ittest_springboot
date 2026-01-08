interface MetericDTO{
    metricId:number;
    score:number;
}
export interface PerfEvaluationDTO {
    id?:number;
    userId:number;
    deptId:number;
    postId:number;
    perfMonth:string;
    score:number;
    grade?:string;
    remark?:string;
    username?:string;
    realName?:string;
    metricList:MetericDTO[];
}
export interface PerfEvaluationDetailDTO{
    userId:number;
    perfMonth:string;
}

export interface PerfEvaluationDetailVO{
    id:number;
    username:string;
    userId:number;
    deptId:number;
    postId:number;
    perfMonth:string;
    score:number;
    garde:string;
    realName:string;
    remark?:string;
    evaluationVOList:MetericVO[];
}

interface MetericVO{
    metricId:number;
    score:number;
    metricName:string;
    targetValue:number;
}