import type { App} from 'vue'
import { hasPermission } from './permission/index'

export const initDirective = (app: App<Element>) => {
    app.directive('permission',hasPermission)
}