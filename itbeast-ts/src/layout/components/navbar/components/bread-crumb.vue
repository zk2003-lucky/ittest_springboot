<template>
    <el-breadcrumb :separator-icon="ArrowRight">
        <el-breadcrumb-item :to="{ path: '/' }">工作台</el-breadcrumb-item>
        <el-breadcrumb-item v-for="breadcrumb in menuStore.breadcrumbList">{{ breadcrumb }}</el-breadcrumb-item>
    </el-breadcrumb>
</template>

<script lang="ts" setup>
import { useMenuStore } from '@/store/menu-store';
import { ArrowRight } from '@element-plus/icons-vue'
const menuStore = useMenuStore()
</script>