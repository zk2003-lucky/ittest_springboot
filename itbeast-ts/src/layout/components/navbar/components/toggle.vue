<template>
    <div @click="menuStore.isCollapse=!menuStore.isCollapse" class="toggle-container">
        <el-icon v-show="menuStore.isCollapse" size="30"><Expand /></el-icon>
        <el-icon v-show="!menuStore.isCollapse" size="30"><Fold /></el-icon>
    </div>
</template>

<script setup lang="ts">
import { useMenuStore } from '@/store/menu-store';

const menuStore =useMenuStore()
</script>

<style scoped lang="scss">
.toggle-container{
    display: flex;
    align-items: center;
    height: 100%;
    padding: 0 10px;
}

.el-icon:hover{
    color: $theme-hover-color;
}
</style>
