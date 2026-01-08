import { useDictStore } from "@/store/dict-store"
import { useMenuStore } from "@/store/menu-store"
import { useUserStore } from "@/store/user-store"
import { closeNProgress, startNProgress } from "@/utils/Nprogress"
import { createRouter, createWebHistory, type Router, type RouteRecordRaw } from "vue-router"
export const modules = import.meta.glob('../views/**/*.vue')


const routes: RouteRecordRaw[] = [
  {
    path: '/',
    name: 'Layout',
    redirect: '/index',
    component: () => import('@/layout/index.vue'),
    children: [
      {
        path: 'index',
        name: 'Index',
        component: () => import('@/views/workspace/index.vue'),
        meta: {
          activeIndex: '/index',
          title: '工作台',
          isClosable: false,
          crumbs: []
        }
      },
      {
        path: 'personal/profile',
        name: 'Profile',
        component: () => import('@/views/personal/index.vue'),
        meta: {
          activeIndex: '/views/personal/profile',
          title: '个人中心',
          isClosable: true,
          crumbs: ['个人中心']
        }
      }
    ]
  },
  {
    //没有匹配到路由路径  
    path: '/login',
    name: 'Login',
    component: () => import('@/views/login/index.vue')
  },
  {
    //没有匹配到路由路径  
    path: '/:pathMatch(.*)*',
    name: '404',
    component: () => import('@/views/error/404.vue')
  },
  {
    //没有匹配到路由路径  
    path: '/403',
    name: '403',
    component: () => import('@/views/error/403.vue')
  }
]
const router: Router = createRouter({
  routes: routes,
  history: createWebHistory()
})
/**
 * 路由前置守卫
 */
const whiteList: string[] = import.meta.env.VITE_WHITE_LIST ? import.meta.env.VITE_WHITE_LIST.split(",") : []
router.beforeEach(async (to, _from) => {
  startNProgress()
  const userStore = useUserStore()
  const menuStore = useMenuStore()
  const dictStore = useDictStore()
  //判断当前用户登录状态
  if (!userStore.loginVo.accessToken) {
    if (whiteList.indexOf(to.name as string) === -1) {
      return {
        path: '/login'
      }
    }

  } else if (to.path === '/login') {
    return {
      path: '/index'
    }
  } else {
    //后续请求后端接口获取菜单数据，封装动态菜单路由

    if (menuStore.basicDataTag) {
      try {
        //加载侧边栏菜单数据
        await menuStore.getNavMenusAction()
        //构建动态路由
        await menuStore.dynamicRouterAction()
        menuStore.dynamicRouters.forEach(route => {
          router.addRoute('Layout', route)
        })
        //价格用户拥有的权限编码
        await menuStore.getPermsAction()
        //加载字典数据
        await dictStore.getDictAllDatasAction()
        menuStore.basicDataTag = false


        return {
          path: to.path,
          query: to.query
        }
      } catch (error) {
        //清空当前登录状态
        userStore.saveLoginVo({
          username: '',
          avatar: '',
          accessToken: '',
          refreshToken: '',
          id: NaN,
          nickName: "",
          phone: "",
          email: "",
          gender: "",
          realName:""
        })
        //重定向到login
        router.push('/login')
      }
    }
  }
})
router.afterEach((_to, _from) => {
  closeNProgress()
})
declare module 'vue-router' {
  interface RouteMeta {
    //菜单高亮标识
    activeIndex?: string;
    title?: string;
    isClosable?: boolean,
    crumbs?: string[],
    menuId?: number
  }
}
export default router