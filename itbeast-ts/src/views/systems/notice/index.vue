<template>
    <el-card>
        <template #header>
            <el-form :inline="true" :model="pageDTO" ref="pageFormRef" v-show="!addOrUpdate" v-permission="'sys:notice:query'">
                <el-form-item prop="title" label="公告标题">
                    <el-input v-model="pageDTO.title" placeholder="请输入公告标题" clearable>
                    </el-input>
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
                <el-row v-show="!addOrUpdate">
                    <el-button type="primary" :icon="Plus" plain @click="addNotice()" v-permission="'sys:notice:add'">新增</el-button>
                    <el-button type="danger" plain :icon="Delete" @click="handleMultipleDelete" v-permission="'sys:notice:remove'">
                        删除 {{ selectIds.length > 0 ? selectIds.length + ' 项' : '' }}
                    </el-button>
                </el-row>
                <el-row v-show="addOrUpdate">
                    <el-button type="primary" plain icon="Back" @click="backTable">返回
                    </el-button>
                    <el-button type="success" plain icon="Check" @click="submitForm(addOrUpdateRef)">保存
                    </el-button>
                </el-row>
            </div>
        </template>

        <el-table :data="pageTableData.list" style="width: 100%" @selection-change="handleSelectionChange"
            v-show="!addOrUpdate" :show-overflow-tooltip="true">
            <el-table-column type="selection" width="55" />
            <el-table-column prop="title" label="公告标题" align="center" min-width="220" />
            <el-table-column prop="content" label="内容" align="center" width="280" />
            <el-table-column prop="gmtCreate" label="创建时间" align="center" width="180" />
            <el-table-column prop="gmtModified" label="更新时间" align="center" width="180" />
            <el-table-column fixed="right" align="center" label="操作" width="320">
                <template #default="scope">
                    <el-button circle :icon="Edit" @click="handleEdit(scope.row)" v-permission="'sys:notice:update'"></el-button>
                    <el-button circle :icon="Delete" @click="handleDelete(scope.row.id)" v-permission="'sys:notice:remove'"></el-button>
                </template>
            </el-table-column>
        </el-table>
        <div class="pagination-container" v-show="!addOrUpdate">
            <el-pagination v-model:current-page="pageDTO.current" v-model:page-size="pageDTO.size"
                :page-sizes="[10, 30, 50, 100]" :small=false :disabled=false :background=true
                layout="total, sizes, prev, pager, next, jumper" :total="pageTableData.total"
                @size-change="handleSizeChange" @current-change="handleCurrentChange" />
        </div>
        <div v-show="addOrUpdate">
            <el-tabs type="border-card">
                <el-tab-pane label="基本信息">
                    <el-form ref="addOrUpdateRef" :model="addOrUpdateDTO" :rules="formRules" label-width="100px">
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="公告标题" prop="title" size="large">
                                    <el-input v-model="addOrUpdateDTO.title" placeholder="请输入公告标题" clearable />
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="内容" prop="content" size="large">
                                    <el-input v-model="addOrUpdateDTO.content" maxlength="500" placeholder="请输入描述"
                                        show-word-limit type="textarea" />
                                </el-form-item>
                            </el-col>
                        </el-row>
    

                    </el-form>
                </el-tab-pane>
         
            </el-tabs>
        </div>
    </el-card>


</template>

<script setup lang="ts">

import { onMounted, reactive, ref } from 'vue';
import { Search, Refresh, Edit, Delete, Plus } from '@element-plus/icons-vue'
import { ElMessage, ElNotification,  type FormInstance, type FormRules } from 'element-plus';
import type {  RoleVO } from '@/api/systems/role/types';
import { useDeleteRoleApi } from '@/api/systems/role';
import Swal from 'sweetalert2';
import type { NoticeDTO, NoticeVO, PageNoticeDTO } from '@/api/systems/notice/types';
import { useAddNoticeApi, useDetailNoticeApi, usePageNoticeApi, useUpdateNoticeApi } from '@/api/systems/notice';

/**
 * 组件名称
 */
defineOptions({
    name: "公告管理"
})


/**
 * 分页查询表单引用
 */
const pageFormRef = ref<FormInstance>()
/**
 * 分页请求DTO
 */
const pageDTO: PageNoticeDTO = reactive({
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
const handleSelectionChange = (row: RoleVO[]) => {
    selectIds.value = row.map(item => {
        return item.id
    })
}
/**
 * 分页列表响应数据
 */
const pageTableData: Page<NoticeVO> = reactive({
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
    await usePageNoticeApi(pageDTO).then(res => {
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
 * 
 * @param id 新增事件
 */
const addNotice = async () => {
    addOrUpdate.value = true


}

/**
 * 页面挂载后执行
 */
onMounted(() => {
    loadData()
})

/**
 * 
 * @param row 详情按钮事件
 */
const handleEdit = async (row: RoleVO) => {

    await useDetailNoticeApi(row.id).then(res => {
        addOrUpdate.value = true
        Object.assign(addOrUpdateDTO, res.data)
    }).catch(_err => {
        addOrUpdate.value = false
    })
}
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
            await useDeleteRoleApi(selectIds.value).then(res => {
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
            await useDeleteRoleApi([id]).then(res => {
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
 * 新增/编辑表单引用
 */
const addOrUpdateRef = ref<FormInstance>()
/**
 * 新增/编辑表单校验
 */
const formRules: FormRules = reactive({
    title: [{ required: true, message: "标题不能为空", trigger: 'blur' }],
    content: [{ required: true, message: "内容不能为空", trigger: 'blur' }]
})
/**
 * 新增/编辑请求DTO
 */
const addOrUpdateDTO: NoticeDTO = reactive({
    title: '',
    content: ''
})
const backTable = () => {
    addOrUpdate.value = false
    resetForm()
}

const submitForm = async (formEl: FormInstance | undefined) => {
    if (!formEl) return
    await formEl.validate(async (valid, fields) => {
        if (valid) {
            if (addOrUpdateDTO.id) {
                //做更新操作
                await useUpdateNoticeApi(addOrUpdateDTO).then(res => {
                    ElNotification({
                        title: 'Success',
                        message: res.message,
                        type: 'success',
                    })
                    addOrUpdate.value = false
                    resetForm()
                    loadData()
                }).catch(_err => {

                })
            } else {
                //做新增操作
                await useAddNoticeApi(addOrUpdateDTO).then(res => {
                    ElNotification({
                        title: 'Success',
                        message: res.message,
                        type: 'success',
                    })
                    addOrUpdate.value = false
                    resetForm()
                    loadData()
                }).catch(_err => { })
            }

        } else {
            console.log('error submit!', fields)
        }
    })
}
const resetForm = () => {
    addOrUpdateRef.value?.resetFields()
    Object.assign(addOrUpdateDTO, {
        name: '',
        status: 'ENABLE',
        sort: 0,
        parentId: undefined,
        id: undefined,
        menuIds: []
    })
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
