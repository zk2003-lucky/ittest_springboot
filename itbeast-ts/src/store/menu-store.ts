import {  useGetNavMenusApi, useGetPermsApi } from "@/api/basic";
import type { NavMenuVO, TabNode } from "@/api/basic/types";
import SystemEnums from "@/common/constants/SystemEnums";
import { modules } from "@/router";
import ToolUtils from "@/utils/ToolUtils";
import { defineStore } from "pinia";
import { ref } from "vue";
import type { RouteRecordRaw } from "vue-router";

export const useMenuStore = defineStore('menuStoreId', () => {
    /**
    * 菜单状态
    * 默认展开
    */
    const isCollapse = ref<boolean>(false)
    /**
     * 基础数据加载标记
     */
    const basicDataTag = ref<boolean>(true)
    /**
     * 左侧菜单数据状态
     */
    const menus = ref<NavMenuVO[]>()
    /**
     * 请求加载左侧菜单接口action
     */
    const getNavMenusAction = async () => {
        const { data } = await useGetNavMenusApi()
        menus.value = data
        return data
    }
    /**
     * 用户拥有的权限编码集合状态
     */
    const perms = ref<string[]>([])
    /**
     * 加载用户拥有的权限编码集合action
     */
    const getPermsAction = async () => {
        const { data } = await useGetPermsApi()
        perms.value = data
        return data
    }

    /**
    * 缓存页面状态
    */
    const cacheViews = ref<string[]>([])

    /**
     * 添加页面缓存方法
     */
    const addCacheView = (viewName: string) => {
        if (cacheViews.value.includes(viewName)) {
            return
        }
        cacheViews.value.push(viewName)
    }
    /**
    * 动态路由状态
    */
    const dynamicRouters = ref<RouteRecordRaw[]>([])

    /**
     * 构建动态路由action
     */
    const dynamicRouterAction = async () => {
        //父节点crumbs+自己的name当作自己crumbs
        const tree = (menuList: NavMenuVO[], crumbs: string[]) => {
            menuList.forEach(menu => {
                menu.crumbs = [...crumbs]
                menu.crumbs.push(menu.name)
                if (menu.children && menu.children.length > 0) {
                    tree(menu.children, menu.crumbs)
                }
                if (menu.path) {
                    dynamicRouters.value.push(formatRoute(menu))
                }
            })
        }
        tree(menus.value ?? [], [])
    }
    /**
     * 组装路由
     */
    const formatRoute = (menu: NavMenuVO) => {
        const tab: TabNode = {
            title: menu.name,
            path: menu.path,
            isClosable: menu.isFixed!==SystemEnums.LogicalTypeEnum.y,
            activeIndex: `${menu.id}`
        }
        if (ToolUtils.isExternalLink(menu.path)) {
            tab.path = `/redirect?src=${menu.path}&activeIndex=${menu.id}`
            if (menu.openWith === SystemEnums.OpenWithEnum.INNER && menu.isFixed==SystemEnums.LogicalTypeEnum.y) {
                addTabAction(tab)
            }
            const route: RouteRecordRaw = {
                path: '/redirect',
                name: menu.name,
                component: modules[`../views/iframe/index.vue`],
                meta: {
                    activeIndex: `${menu.id}`,
                    title: menu.name,
                    isClosable: menu.isFixed!==SystemEnums.LogicalTypeEnum.y,
                    crumbs: menu.crumbs,
                    menuId:menu.id
                },
                props: route => ({ query: route.query.src })
            }
            return route
        }
        const route: RouteRecordRaw = {
            path: menu.path,
            name: menu.name,
            component: modules[`../views${menu.component}.vue`],
            meta: {
                activeIndex: `${menu.id}`,
                title: menu.name,
                isClosable: menu.isFixed!==SystemEnums.LogicalTypeEnum.y,
                crumbs: menu.crumbs,
                menuId:menu.id
            }
        }
        if (menu.openWith === SystemEnums.OpenWithEnum.INNER && menu.isFixed==SystemEnums.LogicalTypeEnum.y) {
            addTabAction(tab)
        }
        if (menu.isCache===SystemEnums.LogicalTypeEnum.y) {
            addCacheView(menu.name)
        }
        return route
    }
    /**
     * tabs 列表状态
     */
    const tabList = ref<TabNode[]>([])

    /**
     * tabs列表新增数据
     */
    const addTabAction = (tabNode: TabNode) => {
        //判断新增标签数据是否存在
        //如果存在直接return
        if (tabList.value.some((tab: TabNode) => {
            return tab.activeIndex === tabNode.activeIndex
        })) {
            return
        }
        //我们必须要保证首页标签放在在第一位
        if (tabList.value.length === 0 && tabNode.activeIndex !== '/index') {
            tabList.value.push({
                title: '工作台',
                isClosable: false,
                path: '/index',
                activeIndex: '/index'
            })
        }
        tabList.value.push(tabNode)
    }
    
    /**
    * 面包屑数据状态
    */
    const breadcrumbList = ref<string[]>([])

    /**
     * 初始化对应菜单面包屑状态
     */
    const setBreadcrumbList = (data: string[]) => {
        breadcrumbList.value = data
    }
    const checkPerm=(perm:string)=>{
        return perms.value.some(value=>{
            return value===perm
        })
    }
    return {
        basicDataTag,
        getNavMenusAction,
        menus,
        perms,
        getPermsAction,
        cacheViews,
        addCacheView,
        dynamicRouters,
        dynamicRouterAction,
        tabList,
        addTabAction,
        isCollapse,
        breadcrumbList,
        setBreadcrumbList,
        checkPerm
    }
})