<template>
    <el-tabs v-model="activeName" class="tabs-container" @tab-remove="removeTab" @tab-click="clickTab">
        <el-tab-pane v-for="item in menuStore.tabList" :key="item.activeIndex" :label="item.title"
            :closable="item.isClosable" :name="item.activeIndex">
        </el-tab-pane>
    </el-tabs>
</template>

<script setup lang="ts">
import type { TabNode } from '@/api/basic/types';
import { useMenuStore } from '@/store/menu-store';
import { useUserStore } from '@/store/user-store';
import type { TabPaneName, TabsPaneContext } from 'element-plus';
import { ref, watch } from 'vue';
import { useRoute, useRouter } from 'vue-router';
const route = useRoute()
const router = useRouter()
const menuStore = useMenuStore()
const activeName = ref<string>('')
const userStore=useUserStore()
/**
 * 移除标签事件
 */
const removeTab = (targetName: TabPaneName) => {
    //判断是否是移除当前菜单
    if (activeName.value === targetName) {
        menuStore.tabList.forEach((tab, index) => {
            if (tab.activeIndex === targetName) {
                const nextTab = menuStore.tabList[index + 1] || menuStore.tabList[index - 1]
                if (nextTab) {
                    activeName.value = nextTab.activeIndex
                    router.push(nextTab.path)
                }
            }
        })
    }


    menuStore.tabList = menuStore.tabList.filter((tab) => tab.activeIndex !== targetName)
}

/**
 * 标签点击事件
 */
const clickTab = (pane: TabsPaneContext, _ev: Event) => {
    const tab = menuStore.tabList.find(tabNode => {
        return tabNode.activeIndex === pane.props.name
    })
    if (tab) {
        router.push(tab.path)
    }
}
watch(route, () => {
    if (route.path === '/redirect') {
        const target = router.getRoutes().find(record => {
            return record.meta.activeIndex === route.query.activeIndex
        })

        if (target) {
            const tab: TabNode = {
                title: target.meta.title ?? '',
                path: `/redirect?src=${route.query.src}&activeIndex=${route.query.activeIndex}`,
                isClosable: target.meta.isClosable ?? true,
                activeIndex: target.meta.activeIndex ?? ''

            }
            menuStore.addTabAction(tab)
            activeName.value = tab.activeIndex
            menuStore.setBreadcrumbList(target.meta.crumbs ?? [])
        }
        return
    }
    const tab: TabNode = {
        title: route.meta.title ?? '',
        path: route.path,
        isClosable: route.meta.isClosable ?? true,
        activeIndex: route.meta.activeIndex ?? ''
    }
    menuStore.addTabAction(tab)
    activeName.value = tab.activeIndex
    menuStore.setBreadcrumbList(route.meta.crumbs ?? [])
    userStore.currentMenuId=route.meta.menuId
}, {
    immediate: true
})
</script>

<style scoped lang="scss">
.tabs-container {
    height: 40px;
    :deep(.el-tabs__header){
        margin: 0 0 !important;
    }
    :deep(.el-tabs__nav-prev) {
        padding: 0 10px;
        border-right: #f2f6fc 1px solid;
    }

    :deep(.el-tabs__nav-next) {
        padding: 0 10px;
        border-left: #f2f6fc 1px solid;
    }

    :deep(.is-scrollable) {
        padding: 0 32px;
    }

    :deep(.el-tabs__active-bar) {
        height: 0;
    }

    :deep(.el-tabs__item) {
        .is-icon-close {
            transition: none !important;

            &:hover {
                color: var(--el-color-primary-light-9);
                background-color: var(--el-color-primary);
                border-radius: 50%;
            }
        }
    }

    :deep(.el-tabs__item) {
        padding: 0 15px !important;
        border-right: $theme-border-right-color 1px solid;
        user-select: none;
        color: #8c8c8c;

        &:hover {
            color: #444;
            background: rgba(0, 0, 0, 0.02);
        }

        &.is-active {
            color: var(--el-color-primary);
            background-color: var(--el-color-primary-light-9);
            border-bottom: var(--el-border-color-light) 2px solid;

            &:before {
                background-color: var(--el-color-primary);
            }
        }

        &:before {
            content: '';
            width: 9px;
            height: 9px;
            margin-right: 8px;
            display: inline-block;
            background-color: #ddd;
            border-radius: 50%;
        }
    }

}
</style>
