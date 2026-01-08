<template>
    <el-card>
        <template #header>
            <el-form :inline="true" :model="pageDTO" ref="pageFormRef" v-show="!addOrUpdate" v-permission="'perf:evaluation:query'">
                <el-form-item prop="username" label="员工工号">
                    <el-input v-model="pageDTO.username" placeholder="请输入员工工号" clearable>
                    </el-input>
                </el-form-item>
                <el-form-item prop="perfMonth" label="绩效月份">
                    <el-date-picker v-model="pageDTO.perfMonth" type="month" placeholder="请选择" value-format="YYYY-MM">
                        <template #default="cell">
                            <div class="el-date-table-cell" :class="{ current: cell.isCurrent }">
                                <span class="el-date-table-cell__text">{{ cell.text + 1 }}月</span>
                            </div>
                        </template>
                    </el-date-picker>
                </el-form-item>
                <el-form-item>
                    <el-button type="success" :icon="Search" @click="handleQuery" plain>搜索</el-button>
                    <el-button type="info" :icon="Refresh" @click="handleRest(pageFormRef)" plain>重置</el-button>

                </el-form-item>
            </el-form>
            <div>
                <el-row v-show="!addOrUpdate">
                    <el-button type="danger" plain :icon="Delete" @click="handleMultipleDelete"
                        v-permission="'perf:evaluation:remove'">
                        删除 {{ selectIds.length > 0 ? selectIds.length + ' 项' : '' }}
                    </el-button>
                </el-row>
                <el-row v-show="addOrUpdate">
                </el-row>
            </div>
        </template>

        <el-table :data="pageTableData.list" style="width: 100%" @selection-change="handleSelectionChange"
            :show-overflow-tooltip="true" v-show="!addOrUpdate">
            <el-table-column type="selection" width="55" />
            <el-table-column prop="username" label="员工工号" align="center" min-width="130" />
            <el-table-column prop="realName" label="姓名" align="center" min-width="130" />
            <el-table-column prop="deptName" label="部门名称" align="center" min-width="130" />
            <el-table-column prop="postName" label="岗位名称" align="center" width="150" />
            <el-table-column prop="perfMonth" label="绩效月份" align="center" width="180" />
            <el-table-column prop="score" label="总得分" align="center" width="180" />
            <el-table-column prop="grade" label="绩效等级" align="center" width="180" >
                <template #default="scope">
                    <el-tag type="primary">{{
                        dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_EVALUATION_GARDE, scope.row.grade)
                    }}</el-tag>
                </template>
            </el-table-column>
            <el-table-column prop="remark" label="备注" align="center" width="180" />
            <el-table-column prop="gmtCreate" label="创建时间" align="center" width="180" />
            <el-table-column prop="gmtModified" label="更新时间" align="center" width="180" />
            <el-table-column fixed="right" align="center" label="操作" width="150">
                <template #default="scope">
                    <el-tooltip class="box-item" effect="dark" content="绩效考核" placement="top-start">
                        <el-button circle :icon="Tickets" @click="handlePerfEvaluation(scope.row.id)" v-permission="'perf:evaluation:update'"></el-button>
                    </el-tooltip>
                    <el-button circle :icon="Delete" @click="handleDelete(scope.row.id)" v-permission="'perf:evaluation:remove'">
                    </el-button>
                </template>
            </el-table-column>
        </el-table>
        <div class="pagination-container" v-show="!addOrUpdate">
            <el-pagination v-model:current-page="pageDTO.current" v-model:page-size="pageDTO.size"
                :page-sizes="[10, 30, 50, 100]" :small=false :disabled=false :background=true
                layout="total, sizes, prev, pager, next, jumper" :total="pageTableData.total"
                @size-change="handleSizeChange" @current-change="handleCurrentChange" />
        </div>
    </el-card>
    <PerfEvaluation ref="addOrUpdatemodal" @success="successPerfEvaluation"></PerfEvaluation>
</template>

<script setup lang="ts">

import { onMounted, reactive, ref } from 'vue';
import { Search, Refresh, Delete, Tickets } from '@element-plus/icons-vue'
import { ElMessage, ElNotification, type FormInstance, } from 'element-plus';
import Swal from 'sweetalert2';
import type {  PagePerfEvaluationDTO, PerfEvaluationVO } from '@/api/perf/my/types';
import { useDeletedPerfEvaluationApi, usePagePerfEvaluationListApi } from '@/api/perf/my';
import PerfEvaluation from '@/common/components/PrefEvaluation.vue'
import { useDictStore } from '@/store/dict-store';
import SystemEnums from '@/common/constants/SystemEnums';
const dictStore=useDictStore()
/**
 * 组件名称
 */
defineOptions({
    name: "绩效考核"
})


/**
 * 分页查询表单引用
 */
const pageFormRef = ref<FormInstance>()
/**
 * 分页请求DTO
 */
const pageDTO: PagePerfEvaluationDTO = reactive({
    size: 10,
    current: 1
})
/**
 * 列表选中数据id集合
 */
const selectIds = ref<number[]>([])

/**
 * 列表选中监听事件
 * @param row 
 */
const handleSelectionChange = (row: PerfEvaluationVO[]) => {
    selectIds.value = row.map(item => {
        return item.id
    })
}
/**
 * 分页列表响应数据
 */
const pageTableData: Page<PerfEvaluationVO> = reactive({
    list: [],
    total: 0
})
/**
 * 点击查询按钮事件
 */
const handleQuery = () => {
    loadData()
}
/**
 * 
 * @param formEl 重置分页查询form表单
 */
const handleRest = (formEl: FormInstance | undefined) => {
    if (!formEl) return
    formEl.resetFields()
}
/**
 * 调用后端api查询数据展示
 */
const loadData = async () => {
    //调用分页接口API
    await usePagePerfEvaluationListApi(pageDTO).then(res => {
        pageTableData.list = res.data.list
        pageTableData.total = res.data.total
    }).catch(_err => { })

}
/**
 * 
 * @param _vari 分页左下角切换当前页条数事件
 */
const handleSizeChange = (_vari: number) => {
    pageDTO.current = 1
    loadData()
}
/**
 * 手动切换当前第几页事件
 */
const handleCurrentChange = (vari: number) => {
    pageDTO.current = vari
    loadData()
}
const addOrUpdate = ref<boolean>(false);


/**
 * 页面挂载后执行
 */
onMounted(() => {
    loadData()

})

/**
 * 批量删除
 */
const handleMultipleDelete = () => {
    if (selectIds.value.length === 0) {
        ElMessage('请勾选数据')
        return
    }
    Swal.fire({
        title: '确认要删除选中的数据吗?',
        text: "确认后数据将被永久删除",
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#d33',
        cancelButtonText: '取消',
        confirmButtonText: '确定'
    }).then(async (result) => {
        if (result.value) {
            //确认后调用接口删除菜单
            await useDeletedPerfEvaluationApi(selectIds.value).then(res => {
                ElNotification({
                    title: 'Success',
                    message: res.message,
                    type: 'success',
                })
                loadData()
            }).catch(_err => { })

        }
    })
}
/**
 * 
 * @param id 列表工具栏删除
 */
const handleDelete = (id: number) => {
    Swal.fire({
        title: '确认要删除选中的数据吗?',
        text: "确认后数据将被永久删除",
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#d33',
        cancelButtonText: '取消',
        confirmButtonText: '确定'
    }).then(async (result) => {
        if (result.value) {
            //确认后调用接口删除菜单
            await useDeletedPerfEvaluationApi([id]).then(res => {
                ElNotification({
                    title: 'Success',
                    message: res.message,
                    type: 'success',
                })
                loadData()
            }).catch(_err => { })

        }
    })

}

const addOrUpdatemodal = ref<InstanceType<typeof PerfEvaluation> | null>(null)
const handlePerfEvaluation = (id: number) => {
    addOrUpdatemodal.value?.updateOpen(id,true)
}
const successPerfEvaluation=()=>{
    loadData()
}
</script>

<style scoped lang="scss">
.pagination-container {
    padding: 10px 0px 0px;
}

:deep(.el-tooltip__trigger) {
    outline: unset;
}
</style>
