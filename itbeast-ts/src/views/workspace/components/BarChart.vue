<template>
    <el-card>
        <template #header>
            <span>绩效考核</span>
        </template>
        <div class="controls">
            <el-select v-model="selectedYear" @change="handleYearChange">
                <el-option v-for="year in yearOptions" :key="year" :label="`${year}年`" :value="year" />
            </el-select>
        </div>

        <div class="chart-container">
            <div ref="chartRef" class="chart" style="width: 100%; height: 400px;"></div>
        </div>
    </el-card>
</template>
<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount, watch } from 'vue'
import { useElementSize } from '@vueuse/core'
import * as echarts from 'echarts/core'
import { BarChart, type BarSeriesOption } from 'echarts/charts'
import {
    GridComponent,
    TooltipComponent,
    type GridComponentOption,
    type TooltipComponentOption
} from 'echarts/components'
import { CanvasRenderer } from 'echarts/renderers'
import { useGetUserPerformanceAPI } from '@/api/dashboard'
import { useUserStore } from '@/store/user-store'
import type { PerformanceData } from '@/api/dashboard/types'
const userStore = useUserStore()

echarts.use([BarChart, GridComponent, TooltipComponent, CanvasRenderer])

type EChartsOption = echarts.ComposeOption<
    BarSeriesOption | GridComponentOption | TooltipComponentOption
>

const chartRef = ref<HTMLElement>()
let myChart: echarts.ECharts
const { width, height } = useElementSize(chartRef)
const isLoading = ref(true)
const errorMessage = ref<string>()

// 颜色映射配置
const GRADE_COLORS: Record<number, string> = {
    4: '#2c9a5c', // 优秀
    3: '#90d878', // 良好
    2: '#f7c45b', // 一般
    1: '#e15759', // 差
    0: '#cccccc'  // 无数据
}
let option: EChartsOption
// 初始化图表
const initChart = () => {
    myChart = echarts.init(chartRef.value)
    option = {
        tooltip: {
            trigger: 'item',
            formatter: (params: any) => {
                const data = params.data as PerformanceData
                return `${data.monthLabel}<br/>绩效等级：${data.levelLabel}`
            }
        },
        xAxis: {
            type: 'category',
            data: [] as string[]
        },
        yAxis: { show: false }, // 隐藏Y轴,
        series: [
            {
                type: 'bar',
                data: [] as any[],
                itemStyle: {
                    color: (params: any) =>
                        GRADE_COLORS[params.data.level] || '#ccc'
                }
            }
        ]
    }

    myChart.setOption(option)
}

// 获取数据
const fetchData = async () => {
    await useGetUserPerformanceAPI(userStore.loginVo.id, selectedYear.value).then(res => {
        isLoading.value = false
        updateChart(res.data.performanceData)

    }).catch(error => {
        errorMessage.value = error.message || '数据加载失败'
    })

}

// 更新图表数据
const updateChart = (data: PerformanceData[]) => {
    myChart.setOption({
        xAxis: {
            data: data.map(d => d.monthLabel)
        },
        series: [{
            data: data.map(d => ({
                value: d.level,
                ...d
            }))
        }]
    })
}

const selectedYear = ref(new Date().getFullYear())
const yearOptions = Array.from({ length: 10 }, (_, i) => 2020 + i) // 生成2020-2029

const handleYearChange = () => {

    fetchData()
}
// 响应式调整
watch([width, height], () => {
    myChart?.resize()
})

onMounted(() => {
    initChart()
    fetchData()
})

onBeforeUnmount(() => {
    myChart?.dispose()
})
</script>



<style scoped>
.chart-container {
    position: relative;
    width: 100%;
}

.loading-overlay,
.error-message {
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    padding: 1rem 2rem;
    background: rgba(255, 255, 255, 0.9);
    border-radius: 4px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.error-message {
    color: #e15759;
}

.controls {
    width: 150px;
}
</style>