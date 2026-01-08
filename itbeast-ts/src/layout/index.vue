<template>
    <div class="layout-container">
        <div class="left-container" :class="{'sidebar-fold':menuStore.isCollapse}">
            <div class="aside-container">
                <Sidebar></Sidebar>
            </div>
        </div>
        <div class="right-container">
            <div class="header-container">
                <Navbar></Navbar>
                <Tab></Tab>
            </div>
            <div class="main-container">
                <Main style="margin: 15px 15px;"></Main>
            </div>
        </div>

    </div>
</template>

<script setup lang="ts">
import { useMenuStore } from '@/store/menu-store';
import Main from './components/main/index.vue'
import Navbar from './components/navbar/index.vue'
import Sidebar from './components/sidebar/index.vue'
import Tab from './components/tab/index.vue'


const menuStore =useMenuStore()
</script>

<style scoped lang="scss">
.layout-container {
    width: 100%;
    height: 100%;
    display: flex;

    .left-container {
        width: $sidebar-width;
        transition: width 0.6s;
        border-right: $theme-border-right-color solid 0.1px;
        .aside-container {
            height: auto;
            width: 100%;
            background: $theme-main-bg-color;
            overflow-x: hidden;
            display: flex;
            flex-direction: column;
            
        }
    }
    .sidebar-fold{
        width: $sidebar-width-collapsed !important;
    }
    .right-container {
        width: 0;
        flex: 1;
        display: flex;
        flex-direction: column;
       

        .header-container {
            width: 100%;
            height: 90px;
            padding: 0 !important;
            background-color:$theme-main-bg-color;
        }

        .main-container {
            width: 100%;
            height: 0;
            flex: 1;
            background-color:$theme-main-bg-color;
            overflow-y: auto !important;
            overflow-x: hidden;
            .el-card{
                height: 90vh;
                overflow: auto;
            }
        }
    }
}
</style>
