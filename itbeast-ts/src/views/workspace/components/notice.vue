<template>
    <el-card>
        <template #header>
            <div style="display: flex; justify-content: space-between; align-items: center;">
                <span>公告</span>
                <el-button type="primary" text @click="handleMore">查看更多<el-icon>
                        <ArrowRight />
                    </el-icon></el-button>
            </div>
        </template>
        <el-timeline style="max-width: 600px">
            <el-timeline-item v-for="(item, index) in pageTableData.list" :key="index" :timestamp="item.gmtCreate">
                {{ item.content }}
            </el-timeline-item>
        </el-timeline>
    </el-card>

</template>

<script setup lang="ts">
import { usePageNoticeApi } from '@/api/systems/notice';
import type { NoticeVO, PageNoticeDTO } from '@/api/systems/notice/types';
import { onMounted, reactive } from 'vue';
import { useRouter } from 'vue-router';
const router = useRouter()
/**
 * 分页请求DTO
 */
const pageDTO: PageNoticeDTO = reactive({
    size: 10,
    current: 1
})
/**
 * 分页列表响应数据
 */
const pageTableData: Page<NoticeVO> = reactive({
    list: [],
    total: 0
})
/**
 * 调用后端api查询数据展示
 */
const loadData = async () => {
    if (pageDTO.timeRange) {
        pageDTO.endTime = pageDTO.timeRange[1]
        pageDTO.startTime = pageDTO.timeRange[0]
    } else {
        pageDTO.endTime = undefined
        pageDTO.startTime = undefined
    }
    //调用分页接口API
    await usePageNoticeApi(pageDTO).then(res => {
        pageTableData.list = res.data.list
        pageTableData.total = res.data.total
    }).catch(_err => { })

}
/**
 * 页面挂载后执行
 */
onMounted(() => {
    loadData()
})
const handleMore = () => {
    if (isRouteExist('/notice')) {
        router.push('/notice')
    } else {
        router.push('/403')
    }
}
const isRouteExist = (path: string) => {
    try {
        return router.getRoutes().some(route => route.path === path);
    } catch (e) {
        return false;
    }
};
</script>

<style scoped lang="scss"></style>
