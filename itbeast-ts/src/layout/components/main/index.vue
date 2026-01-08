<template>
    <router-view v-slot="{Component,route}">
        <keep-alive :include="[...menuStore.cacheViews]">
            <component :is="Component" :key="route.path"></component>
        </keep-alive>
    </router-view>
</template>

<script setup lang="ts">
import {useMenuStore} from '@/store/menu-store.ts'
const menuStore=useMenuStore()
</script>

<style scoped lang="scss">

</style>
