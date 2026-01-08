<template>
    <logo title="企业员工评估系统" class="logo-container" :is-cloumn="false" :show-title="!menuStore.isCollapse" :class="{'logo-fold':menuStore.isCollapse}"></logo>
    <ElScrollbar height="800">
    <el-menu class="menu-container" :collapse-transition="false" :collapse="menuStore.isCollapse" :default-active="activeIndex">
        <menu-item v-for="menu in menuStore.menus" :item="menu" :key="menu.id"></menu-item>
    </el-menu>
</ElScrollbar>
</template>

<script setup lang="ts">
import Logo from '@/common/components/Logo.vue'
import { useMenuStore } from '@/store/menu-store';
import MenuItem from './components/menu-item.vue';
import { computed } from 'vue';
import { useRoute } from 'vue-router';
const menuStore=useMenuStore()
const route=useRoute()
const activeIndex=computed(()=>{
    const {meta}= route
    if(route.path==='/redirect'){
        return route.query.activeIndex as string
    }
    return meta.activeIndex
})

</script>

<style scoped lang="scss">
.menu-container{
    border-right: none;
}
.logo-container{
    width: $sidebar-width;
    margin-top: 5px;
}
.logo-fold{
    width: $sidebar-width-collapsed !important;
}
</style>
