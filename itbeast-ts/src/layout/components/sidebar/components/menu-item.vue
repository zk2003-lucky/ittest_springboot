<template>
    <el-sub-menu :index="`${props.item.id}`" v-if="props.item.children && props.item.children.length > 0">
        <template #title>
            <el-icon v-if=" props.item.icon">
                <component :is="props.item.icon"></component>
            </el-icon>
            <span>{{ props.item.name }}</span>
        </template>
        <menu-item v-for="menu in props.item.children" :item="menu" :key="menu.id"></menu-item>
    </el-sub-menu>

    <el-menu-item :index="`${props.item.id}`" v-else @click="handleClickMenu(props.item)">
        <el-icon v-if="props.item.icon" >
                <component :is="props.item.icon"></component>
            </el-icon>
        <template #title>{{ props.item.name }}</template>
    </el-menu-item>
</template>

<script setup lang="ts">
import { ElNotification } from 'element-plus';
import { useRouter } from 'vue-router';
import ToolUtils from '@/utils/ToolUtils';
import type { NavMenuVO } from '@/api/basic/types';
import { useUserStore } from '@/store/user-store';
import SystemEnums from '@/common/constants/SystemEnums';
const userStore=useUserStore()
const router = useRouter()
const props = defineProps<{
    item: NavMenuVO
}>()
/**
 * 菜单点击事件
 */
const handleClickMenu = (param: NavMenuVO) => {
    userStore.currentMenuId=param.id
    //判断当前菜单是否配置了路由
    if (!param.path) {
        ElNotification({
            title: 'Warning',
            message: '请在后端菜单管理配置响应的菜单路由',
            type: 'warning',
        })
        return
    }
    if(ToolUtils.isExternalLink(param.path)){
        if(param.openWith===SystemEnums.OpenWithEnum.OUTSIDE){

            window.open(param.path,'_blank')
        }else{
            router.push({
            path: '/redirect',
            query:{
                src:param.path,
                activeIndex: param.id
            }
        })
        }


    }else{
        router.push(param.path)
    }
   
}
</script>

<style scoped lang="scss">
.el-icon:hover{
    color: $theme-hover-color;
}
.svg-icon{
    margin-right: 5px;
    width: 24px !important;
}
.svg-icon-with{
    width: 24px !important;
}
</style>
