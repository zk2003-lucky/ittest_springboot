/**
 * 新增/编辑部门
 */
export interface DeptDTO{
    id?:number;
    name:string;
    parentId?:number;
    status:string;
    sort:number;
}

/**
 * 部门树形选择
 */
export interface DeptOptionVO extends TreeNode<DeptOptionVO>{
    name:string;
}

/**
 * 部门详情
 */
export type DeptDetailVO={
    id:number;
    name:string;
    parentId:number;
    status:string;
}
/**
 * 部门列表
 */
export interface DeptVO extends TreeNode<DeptVO>{
    name:string;
    status:string;
    statusName:string;
    gmtCreate:string;
    gmtModified:string;
}

/**
 * 菜单权限列表
 */

export interface DeptsDTO{
    status?: string ;
    name?: string ;
}
