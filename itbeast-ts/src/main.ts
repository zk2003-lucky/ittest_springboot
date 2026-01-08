import { createApp } from 'vue'
import App from './App.vue'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import 'element-plus/theme-chalk/dark/css-vars.css'
import '@/assets/styles/theme.scss'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
import router from './router'
//在vite-plugin-svg-icons配置内引入注册脚本
import 'virtual:svg-icons-register'
import SvgIcon from '@/common/components/SvgIcon.vue'
import { createPinia } from 'pinia'
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate'
import 'sweetalert2/dist/sweetalert2.min.css';
import {initDirective} from '@/common/directives'

//Pinia 实例
const pinia = createPinia()
//createApp(App).mount('#app')
// 函数创建了一个 Vue 应用实例
const app = createApp(App)
//获取所有的图标注册到vue实例中
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}
app.component('svg-icon',SvgIcon)
//使用路由组件
app.use(router)
//在创建的应用实例中使用 ElementPlus 组件库
app.use(ElementPlus)
//在创建pinia实例中使用持久化插件piniaPluginPersistedstate实例
pinia.use(piniaPluginPersistedstate)
//在创建的vue应用实例中使用pinia实例
app.use(pinia)
initDirective(app)
//Vue 应用实例挂载到id为app的div容器中
app.mount('#app')