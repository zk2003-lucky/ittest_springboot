<template>
    <el-card>
        <template #header>
            <el-form :inline="true" :model="pageDTO" ref="pageFormRef" v-permission="'sys:log:query'">
                <el-form-item prop="operationName" label="操作人">
                    <el-input v-model="pageDTO.operationName" placeholder="请输入操作人" clearable>
                    </el-input>
                </el-form-item>
                <el-form-item prop="ip" label="操作ip">
                    <el-input v-model="pageDTO.ip" placeholder="请输入操作人ip" clearable>
                    </el-input>
                </el-form-item>

                <el-form-item label="操作类型" prop="operationType">
                    <el-select v-model="pageDTO.operationType" placeholder="请选择" clearable style="width: 120px;">
                        <el-option v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_LOG_BIZ)?.list"
                            :key="item.dictValue" :label="item.dictLabel" :value="item.dictValue" />
                    </el-select>
                </el-form-item>
                <el-form-item label="状态" prop="status">
                    <el-select v-model="pageDTO.status" placeholder="请选择状态" clearable style="width: 120px;">
                        <el-option
                            v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_RESULT_STATUS)?.list"
                            :key="item.dictValue" :label="item.dictLabel" :value="item.dictValue" />
                    </el-select>
                </el-form-item>
                <el-form-item label="创建时间" prop="timeRange">
                    <el-date-picker v-model="pageDTO.timeRange" type="datetimerange" range-separator="To"
                        start-placeholder="开始时间" end-placeholder="结束时间" format="YYYY-MM-DD HH:mm:ss"
                        value-format="YYYY-MM-DDTHH:mm:ss.000Z" />
                </el-form-item>
                <el-form-item>
                    <el-button type="success" :icon="Search" @click="handleQuery" plain>搜索</el-button>
                    <el-button type="info" :icon="Refresh" @click="handleRest(pageFormRef)" plain>重置</el-button>
                </el-form-item>
            </el-form>
            <div>

                <el-button type="danger" plain :icon="Delete" @click="handleMultipleDelete" v-permission="'sys:log:remove'">
                    删除 {{ selectIds.length > 0 ? selectIds.length + ' 项' : '' }}
                </el-button>
            </div>
        </template>

        <el-table :data="pageTableData.list" style="width: 100%" @selection-change="handleSelectionChange">
            <el-table-column type="expand">
                <template #default="scope">
                    <el-form class="menu-detail-container">
                        <el-row>
                            <el-col :span="6">
                                <el-form-item label="ID序号:">
                                    <span>{{ scope.row.id }}</span>
                                </el-form-item>
                            </el-col>
                            <el-col :span="6">
                                <el-form-item>
                                    <el-tooltip>
                                        <template #content>
                                            复制
                                        </template>
                                        <el-icon>
                                            <CopyDocument @click="copyValue(scope.row.id)" />
                                        </el-icon>
                                    </el-tooltip>

                                </el-form-item>

                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="6">
                                <el-form-item label="请求地址:">
                                    <span>{{ scope.row.requestUrl }}</span>
                                </el-form-item>
                            </el-col>
                            <el-col :span="6">
                                <el-form-item label="操作类型:">
                                    <span>{{ dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_LOG_BIZ,
                                        scope.row.operationType)
                                        }}</span>
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="6">
                                <el-form-item label="操作地址:">
                                    <span>{{ scope.row.createName }}/{{ scope.row.ip }}/{{ scope.row.ipAddress }}</span>
                                </el-form-item>
                            </el-col>
                            <el-col :span="6">
                                <el-form-item label="请求方式:">
                                    <span>{{ scope.row.requestMethod }}</span>
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="6">
                                <el-form-item label="操作说明：">
                                    <span>{{ scope.row.description }}</span>
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="6">
                                <el-form-item label="操作方法：">
                                    <span>{{ scope.row.method }}</span>
                                </el-form-item>
                            </el-col>
                        </el-row>

                        <el-row>
                            <el-col :span="6">
                                <el-form-item label="请求参数：">
                                    <el-tooltip>
                                        <template #content>
                                            {{ scope.row.requestParam }}
                                        </template>
                                        <el-text type="primary" truncated>{{ scope.row.requestParam }}</el-text>
                                    </el-tooltip>

                                </el-form-item>
                            </el-col>
                            <el-col :span="6">
                                <el-form-item>
                                    <el-tooltip>
                                        <template #content>
                                            复制
                                        </template>
                                        <el-icon>
                                            <CopyDocument @click="copyValue(scope.row.requestParam)" />
                                        </el-icon>
                                    </el-tooltip>

                                </el-form-item>

                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="6">
                                <el-form-item label="响应结果：">
                                    <el-tooltip>
                                        <template #content>
                                            {{ scope.row.result }}
                                        </template>
                                        <el-text type="primary" truncated>{{ scope.row.result }}</el-text>
                                    </el-tooltip>

                                </el-form-item>
                            </el-col>
                            <el-col :span="6">
                                <el-form-item>
                                    <el-tooltip>
                                        <template #content>
                                            复制
                                        </template>
                                        <el-icon>
                                            <CopyDocument @click="copyValue(scope.row.result)" />
                                        </el-icon>
                                    </el-tooltip>

                                </el-form-item>

                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="4">
                                <el-form-item label="操作状态:">
                                    <el-tag
                                        :type="scope.row.status === SystemEnums.ResultStatusEnum.SUCCESS ? 'primary' : 'warning'">{{
                                            dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_RESULT_STATUS,
                                        scope.row.status)
                                        }}</el-tag>
                                </el-form-item>
                            </el-col>
                            <el-col :span="4">
                                <el-form-item label="消耗时间:">
                                    <span>{{ scope.row.costTime }}毫秒</span>
                                </el-form-item>
                            </el-col>
                            <el-col :span="4">
                                <el-form-item label="操作时间:">
                                    <span>{{ scope.row.gmtCreate }}</span>
                                </el-form-item>
                            </el-col>
                        </el-row>
                    </el-form>
                </template>
            </el-table-column>
            <el-table-column type="selection" width="55" />
            <el-table-column prop="id" label="序号" align="center" min-width="150" />

            <el-table-column prop="operationType" label="操作类型" align="center" width="150">
                <template #default="scope">
                    <span>{{ dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_LOG_BIZ, scope.row.operationType)
                        }}</span>
                </template>
            </el-table-column>
            <el-table-column prop="description" label="操作说明" align="center" width="200" />
            <el-table-column prop="createName" label="操作人员" align="center" width="150" />
            <el-table-column prop="ip" label="操作地址" align="center" width="200" />
            <el-table-column prop="ipAddress" label="操作地点" align="center" width="200" />
            <el-table-column label="操作状态" align="center" prop="status" width="150">
                <template #default="scope">
                    <el-tag :type="scope.row.status === SystemEnums.ResultStatusEnum.SUCCESS ? 'primary' : 'warning'">{{
                        dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_RESULT_STATUS, scope.row.status)
                    }}</el-tag>
                </template>
            </el-table-column>

            <el-table-column label="消耗时间" align="center" prop="costTime" width="150" :show-overflow-tooltip="true">
                <template #default="scope">
                    <span>{{ scope.row.costTime }}毫秒</span>
                </template>
            </el-table-column>
 
            <el-table-column prop="gmtCreate" label="操作日期" align="center" :show-overflow-tooltip="true" width="200" />

            <el-table-column fixed="right" label="操作" align="center" min-width="220">
                <template #default="scope">
                    <el-button circle :icon="Delete" @click="handleDelete(scope.row.id)" v-permission="'sys:log:remove'"></el-button>
                </template>
            </el-table-column>
        </el-table>
        <div class="pagination-container">
            <el-pagination v-model:current-page="pageDTO.current" v-model:page-size="pageDTO.size"
                :page-sizes="[10, 30, 50, 100]" :small=false :disabled=false :background=true
                layout="total, sizes, prev, pager, next, jumper" :total="pageTableData.total"
                @size-change="handleSizeChange" @current-change="handleCurrentChange" />
        </div>
    
    </el-card>
</template>

<script setup lang="ts">

import { onMounted, reactive, ref } from 'vue';
import { Search, Refresh, Delete } from '@element-plus/icons-vue'
import { ElMessage, ElNotification, type FormInstance } from 'element-plus';
import { useDictStore } from '@/store/dict-store';
import type { OperationLogVO, PageOperationLogDTO } from '@/api/systems/log/types';
import { useDeleteOperationLog, usePageOperationLogApi } from '@/api/systems/log';
import SystemEnums from '@/common/constants/SystemEnums';
import Swal from 'sweetalert2';
const dictStore = useDictStore()


/**
 * 组件名称
 */
defineOptions({
    name: "日志管理"
})

/**
 * 分页查询表单引用
 */
const pageFormRef = ref<FormInstance>()
/**
 * 分页请求DTO
 */
const pageDTO: PageOperationLogDTO = reactive({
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
const handleSelectionChange = (row: OperationLogVO[]) => {
    selectIds.value = row.map(item => {
        return item.id
    })
}
/**
 * 分页列表响应数据
 */
const pageTableData: Page<OperationLogVO> = reactive({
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
    if (pageDTO.timeRange) {
        pageDTO.endTime = pageDTO.timeRange[1]
        pageDTO.startTime = pageDTO.timeRange[0]
    } else {
        pageDTO.endTime = undefined
        pageDTO.startTime = undefined
    }
    //调用分页接口API
    await usePageOperationLogApi(pageDTO).then(res => {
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
            await useDeleteOperationLog(selectIds.value).then(res => {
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
            await useDeleteOperationLog([id]).then(res => {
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


// 先给要复制的文本或者按钮加上点击事件后，并将要复制的值传过来
const copyValue = async (value: string) => {
    if (navigator.clipboard && window.isSecureContext) {
        // navigator clipboard 向剪贴板写文本
        ElNotification({
            title: 'Success',
            message: "复制成功",
            type: 'success',
        })
        await navigator.clipboard.writeText(value)
    } else {
        // 创建text area
        const textArea = document.createElement('textarea')
        textArea.value = value
        // 使text area不在viewport，同时设置不可见
        document.body.appendChild(textArea)
        textArea.focus()
        textArea.select()
        ElNotification({
            title: 'Success',
            message: "复制成功",
            type: 'success',
        })
        document.execCommand('copy')
        textArea.remove()

    }
}

</script>

<style scoped lang="scss">
.pagination-container {
    padding: 10px 0px 0px;
}
</style>
