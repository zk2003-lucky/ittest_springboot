<template>

    <el-card>
        <template #header>
            <el-form :inline="true" ref="deptFormRef" :model="deptsForm" v-show="!addOrUpdate" v-permission="'sys:dept:query'">
                <el-form-item prop="name" label="部门名称">
                    <el-input v-model="deptsForm.name" placeholder="请输入" clearable></el-input>
                </el-form-item>
                <el-form-item label="状态" prop="status">
                    <el-select v-model="deptsForm.status" placeholder="请选择状态" clearable style="width: 120px;">
                        <el-option
                            v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS)?.list"
                            :key="item.dictValue" :label="item.dictLabel" :value="item.dictValue" />
                    </el-select>
                </el-form-item>
                <el-form-item>
                    <el-button type="success" :icon="Search" @click="handleQuery" plain>搜索</el-button>
                    <el-button type="info" :icon="Refresh" @click="handleRest(deptFormRef)" plain>重置</el-button>

                </el-form-item>
            </el-form>
            <div>
                <el-row v-show="!addOrUpdate">
                    <el-button type="primary" :icon="Plus" @click="addDept()" plain v-permission="'sys:dept:add'">新增</el-button>
                    <el-button type="info" :icon="Sort" @click="handleToggle" plain>展开/择叠</el-button>
                </el-row>

                <el-row v-show="addOrUpdate">
                    <el-button type="primary" plain icon="Back" @click="backTable">返回
                    </el-button>
                    <el-button type="success" plain icon="Check" @click="submitForm(addOrUpdateRef)">保存
                    </el-button>
                </el-row>
            </div>
        </template>
        <el-table :data="depts" row-key="id" :default-expand-all="isExpandAll" :key="tableKey" v-show="!addOrUpdate">

            <el-table-column prop="name" label="部门名称" min-width="200"></el-table-column>
            <el-table-column prop="sort" label="排序" width="180"></el-table-column>
            <el-table-column prop="status" label="状态" align="center" width="180">
                <template #default="scope">
                    <el-tag :type="scope.row.status === SystemEnums.GeneralStatusEnum.ENABLE ? 'primary' : 'warning'">{{
                        dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS, scope.row.status)
                        }}</el-tag>
                </template>
            </el-table-column>
            <el-table-column label="创建时间" align="center" prop="gmtCreate" width="220">
            </el-table-column>
            <el-table-column label="更新时间" align="center" prop="gmtModified" width="220">
            </el-table-column>
            <el-table-column fixed="right" align="center" label="操作" width="220">
                <template #default="scope">
                    <el-button  circle :icon="Plus" @click="toolAddDept(scope.row.id)" v-permission="'sys:dept:add'">
                        
                    </el-button>
                    <el-button circle :icon="Edit" @click="handleEdit(scope.row)" v-permission="'sys:dept:update'">
                       
                    </el-button>

                    <el-button  circle :icon="Delete" @click="handleDelete(scope.row.id)" v-permission="'sys:dept:remove'">
                       
                    </el-button>

                </template>
            </el-table-column>
        </el-table>

        <div v-show="addOrUpdate">
            <el-tabs type="border-card">
                <el-tab-pane label="基本信息">
                    <el-form ref="addOrUpdateRef" :model="addOrUpdateDTO" :rules="formRules" label-width="100px">
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="上级部门" prop="parentId" size="large">
                                    <el-tree-select v-model="addOrUpdateDTO.parentId" :check-strictly=true
                                        placeholder="选择上级部门" :render-after-expand=true style="width: 100%;"
                                        node-key="id" :data="deptOptions" :props="defaultProps" :disabled="parentTag" />
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="部门名称" prop="name" size="large">
                                    <el-input v-model="addOrUpdateDTO.name" placeholder="请输入部门名称" clearable />
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="状态" prop="status" size="large">
                                    <el-radio-group v-model="addOrUpdateDTO.status">
                                        <el-radio-button
                                            v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS)?.list"
                                            :key="item.dictValue" :label="item.dictLabel" :value="item.dictValue" />
                                    </el-radio-group>
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="排序" prop="sort" size="large">
                                    <el-input-number v-model="addOrUpdateDTO.sort" style="width: 100px"
                                        controls-position="right" :min="0" />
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
import { Plus, Search, Delete, Refresh, Edit, Sort } from '@element-plus/icons-vue';
import {  ElNotification, type FormInstance, type FormRules } from 'element-plus';
import { onMounted, reactive, ref } from 'vue';
import SystemEnums from '@/common/constants/SystemEnums';
import { useDictStore } from '@/store/dict-store';
import type { DeptDTO, DeptOptionVO, DeptsDTO, DeptVO } from '@/api/systems/dept/types';
import { useAddDeptApi, useDeleteDeptApi, useDeptDetailApi, useDeptListApi, useDeptTreeOptionsApi, useUpdateDeptApi } from '@/api/systems/dept';
import Swal from 'sweetalert2';
const dictStore = useDictStore()
//自定义组件名称用于组件keep-alive缓存和菜单名称对应
defineOptions({
    name: "部门管理"
})

/**
 * 部门管理列表查询表单引用
 */
const deptFormRef = ref<FormInstance>()
const loading = ref<boolean>(true)
/**
 * 部门列表查询双向绑定变量
 */
const deptsForm: DeptsDTO = reactive({
})
/**
 * 搜索按钮事件
 */
const handleQuery = () => {
    loadData()
}
/**
 * 重置查询form表单按钮事件
 */
const handleRest = (formEl: FormInstance | undefined) => {
    if (!formEl) return
    formEl.resetFields()
}
/**
 * 调用后端接口api
 * 动态获取菜单列表数据
 */
let depts = ref<DeptVO[]>([])
/**
 * 加载部门管理列表接口方法
 */
const loadData = async () => {
    loading.value = true
    await useDeptListApi(deptsForm).then(res => {
        depts.value = res.data
    }).catch(_err => {

    })
    loading.value = false
}
onMounted(() => {
    loadData()
})


/**
 * 新增/编辑请求DTO
 */
const addOrUpdateDTO: DeptDTO = reactive({
    name: '',
    status: 'ENABLE',
    sort: 0
})
const parentTag = ref<boolean>(false)
const addOrUpdate = ref<boolean>(false);
/**
 * 新增/编辑表单引用
 */
const addOrUpdateRef = ref<FormInstance>()
/**
 * 新增/编辑表单校验
 */
const formRules: FormRules = reactive({
    parentId: [{ required: true, message: "请选择上级部门", trigger: 'blur' }],
    name: [{ required: true, message: "部门名称不能为空", trigger: 'blur' }]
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
                await useUpdateDeptApi(addOrUpdateDTO).then(res => {
                    ElNotification({
                        title: 'Success',
                        message: res.message,
                        type: 'success',
                    })
                    addOrUpdate.value = false
                    resetForm()
                    loadData()

                }).catch(_err => { })
            } else {
                //做新增操作
                await useAddDeptApi(addOrUpdateDTO).then(res => {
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

const deptOptions = ref<DeptOptionVO[]>([]);
const defaultProps = {
    children: 'children',
    label: 'name',

}
const resetForm = () => {
    parentTag.value = false
    addOrUpdateRef.value?.resetFields()
    Object.assign(addOrUpdateDTO, {
        name: '',
        status: 'ENABLE',
        sort: 0,
        parentId: undefined,
        id: undefined
    })
}
/**
 * 新增菜单按钮事件
 */
const addDept = async () => {

    await useDeptTreeOptionsApi(undefined, true).then(res => {
        addOrUpdate.value = true
        deptOptions.value = res.data
    }).catch(_err => {
        addOrUpdate.value = false
    })
}
/**
 * 列表工具栏新增按钮事件
 */
const toolAddDept = async (id: number) => {
    addOrUpdateDTO.parentId = id
    parentTag.value = true
    await useDeptTreeOptionsApi(id, true).then(res => {
        addOrUpdate.value = true
        deptOptions.value = res.data
    }).catch(_err => {
        addOrUpdate.value = false
    })
}
/**
 * 
 * @param row 工具栏编辑
 */
const handleEdit = async (row: DeptVO) => {
    await useDeptTreeOptionsApi(undefined, true).then(res => {
        deptOptions.value = res.data
    }).catch(_err => {

    })
    await useDeptDetailApi(row.id).then(res => {
        addOrUpdate.value = true
        Object.assign(addOrUpdateDTO, res.data)
    }).catch(_err => {
        addOrUpdate.value = false
    })
}
/**
 * 
 * @param id 工具栏删除
 */
const handleDelete = async (id: number) => {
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
            await useDeleteDeptApi(id).then(res => {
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
 * 部门列表展开/择叠事件
 */
const isExpandAll = ref<boolean>(false)
const handleToggle = () => {
    isExpandAll.value = !isExpandAll.value
    tableKey.value = new Date().getMilliseconds()
}

/**
 * table key
 */
const tableKey = ref<number>()


</script>

<style scoped lang="scss"></style>
