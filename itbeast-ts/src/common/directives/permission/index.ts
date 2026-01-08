import { useMenuStore } from "@/store/menu-store";
import type { Directive, DirectiveBinding } from "vue";

/**
 * 是否存在按钮权限
 */
export const hasPermission:Directive={
    
    mounted(el:HTMLElement,binding:DirectiveBinding){
        
        const menuStore=useMenuStore()
        if(binding.value){
            if(!menuStore.perms||menuStore.perms.length==0){
                el.parentNode?.removeChild(el)
                return
            }
            if(binding.value.indexOf('OR')!=-1){
                const perms:string[]=binding.value.split('OR')?.map((value:string)=>value.trim())
                if(menuStore.perms.some((value:string)=>{
                   return perms.includes(value)
                })){
                    return
                }
                el.parentNode?.removeChild(el)
                return
            }
            if(binding.value.indexOf('AND')!=-1){
                const perms:string[]=binding.value.split('AND')?.map((value:string)=>value.trim())
                if(menuStore.perms.every((value:string)=>{
                   return perms.includes(value)
                })){
                    return
                }
                el.parentNode?.removeChild(el)
                return
            }
            if(!menuStore.perms.some((value:string)=>binding.value===value)){
                el.parentNode?.removeChild(el) 
            }
        }
    }
}