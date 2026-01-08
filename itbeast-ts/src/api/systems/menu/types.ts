/**
 * 菜单管理列表接口请求DTO
 */
export interface MenusDTO {
    name?: string,
    status?: string
}
/**
 * 菜单管理列表接口响应VO
 */
export interface MenusVO extends TreeNode<MenusVO> {
    name: string,
    path: string,
    component: string,
    type: number,
    icon: string,
    status: string,
    sort: number,
    gmtCreate: string
}
/**
 * 新增/编辑菜单DTO
 */
export interface MenuDTO {

    id?: number;
    name: string;
    path?: string;
    type: string;
    component?: string;
    icon?: string;
    parentId?: number;
    sort: number;
    isFixed?: string;
    isCache?: string;
    openWith?: string;
    status: string;
    perm?: string;

}

/**
 * 菜单详情VO
 */
export type MenuDetailVO =Required<MenuDTO>

/**
* 菜单选项树VO
*/
export interface MenuOptionsVO extends TreeNode<MenuOptionsVO> {
    name: string;
}