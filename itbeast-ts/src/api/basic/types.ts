/**
 * 左侧菜单栏接口响应VO
 */
export interface NavMenuVO extends TreeNode<NavMenuVO>{
    name: string,
    path: string,
    component: string,
    icon: string,
    crumbs: string[],
    openWith: string,
    isCache: string,
    isFixed: string
}

/**
 * 数据字典常量选项值结构
 */
export interface DictDataOptionVO{
    id:number;
    dictCode:string;
    dictLabel:string
    dictValue:string;
}
/**
 * 数据字典选项值结构
 */
export interface DictOptionVO{
    dictCode:string;
    dictName:string;
    list:DictDataOptionVO[]
}

/**
 * tab 标签属性
 */
export interface TabNode{
    title: string,
    path: string,
    isClosable: boolean,
    activeIndex: string,
}