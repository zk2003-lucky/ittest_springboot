<template>
    <el-card>
        <template #header>
            <el-form :inline="true" :model="pageDTO" ref="pageFormRef" v-show="!addOrUpdate" v-permission="'sys:role:query'">
                <el-form-item prop="name" label="角色名称">
                    <el-input v-model="pageDTO.name" placeholder="请输入角色名称" clearable>
                    </el-input>
                </el-form-item>
                <el-form-item label="状态" prop="status">
                    <el-select v-model="pageDTO.status" placeholder="请选择状态" clearable style="width: 120px;">
                        <el-option
                            v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS)?.list"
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
                <el-row v-show="!addOrUpdate">
                    <el-button type="primary" :icon="Plus" plain @click="addRole()" v-permission="'sys:role:add'">新增</el-button>
                    <el-button type="danger" plain :icon="Delete" @click="handleMultipleDelete" v-permission="'sys:role:remove'">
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
            v-show="!addOrUpdate">
            <el-table-column type="selection" width="55" />
            <el-table-column prop="name" label="角色名称" align="center" min-width="220" />
            <el-table-column prop="remark" label="描述" align="center" width="280" />
            <el-table-column prop="status" label="状态" align="center" width="180">
                <template #default="scope">
                    <el-tag :type="scope.row.status === SystemEnums.GeneralStatusEnum.ENABLE ? 'primary' : 'warning'">{{
                        dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS, scope.row.status)
                    }}</el-tag>
                </template>
            </el-table-column>
            <el-table-column prop="gmtCreate" label="创建时间" align="center" width="180" />
            <el-table-column prop="gmtModified" label="更新时间" align="center" width="180" />
            <el-table-column fixed="right" align="center" label="操作" width="320">
                <template #default="scope">
                    <el-button circle :icon="Edit" @click="handleEdit(scope.row)" v-permission="'sys:role:update'"></el-button>
                    <el-button circle :icon="Delete" @click="handleDelete(scope.row.id)" v-permission="'sys:role:remove'"></el-button>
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
                                <el-form-item label="角色名称" prop="name" size="large">
                                    <el-input v-model="addOrUpdateDTO.name" placeholder="请输入角色名称" clearable />
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="备注" prop="remark" size="large">
                                    <el-input v-model="addOrUpdateDTO.remark" maxlength="100" placeholder="请输入描述"
                                        show-word-limit type="textarea" />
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
                                <el-form-item label="是否默认">
                                    <el-radio-group v-model="addOrUpdateDTO.isDefault">
                                        <el-radio border value="Y">是</el-radio>
                                        <el-radio border value="N">否</el-radio>
                                    </el-radio-group>
                                </el-form-item>
                            </el-col>
                        </el-row>

                    </el-form>
                </el-tab-pane>
                <el-tab-pane label="授权菜单">
                    <el-tree :data="menuOptions" show-checkbox node-key="id" default-expand-all
                        :default-checked-keys="addOrUpdateDTO.menuIds" :props="defaultProps" ref="treeRef" />
                </el-tab-pane>
            </el-tabs>
        </div>
    </el-card>


</template>

<script setup lang="ts">

import { onMounted, reactive, ref } from 'vue';
import { Search, Refresh, Edit, Delete, Plus } from '@element-plus/icons-vue'
import { ElMessage, ElNotification, ElTree, type FormInstance, type FormRules } from 'element-plus';
import SystemEnums from '@/common/constants/SystemEnums'
import { useDictStore } from '@/store/dict-store';
import type { PageRoleDTO, RoleDTO, RoleVO } from '@/api/systems/role/types';
import { useAddRoleApi, useDeleteRoleApi, useDetailRoleApi, usePageRoleApi, useUpdateRoleApi } from '@/api/systems/role';
import type { MenuOptionsVO } from '@/api/systems/menu/types';
import { useMenuTreeOptionsApi } from '@/api/systems/menu';
import Swal from 'sweetalert2';
const dictStore = useDictStore()
/**
 * 组件名称
 */
defineOptions({
    name: "角色管理"
})


/**
 * 分页查询表单引用
 */
const pageFormRef = ref<FormInstance>()
/**
 * 分页请求DTO
 */
const pageDTO: PageRoleDTO = reactive({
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
const pageTableData: Page<RoleVO> = reactive({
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
    await usePageRoleApi(pageDTO).then(res => {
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
const addRole = async () => {

    await useMenuTreeOptionsApi(false, false, undefined).then(res => {
        addOrUpdate.value = true
        menuOptions.value = res.data
    }).catch(_err => {
        addOrUpdate.value = false
    })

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
    await useMenuTreeOptionsApi(false, false, undefined).then(res => {
        menuOptions.value = res.data
    }).catch(_err => {

    })
    await useDetailRoleApi(row.id).then(res => {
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
    name: [{ required: true, message: "角色名称不能为空", trigger: 'blur' }]
})
/**
 * 新增/编辑请求DTO
 */
const addOrUpdateDTO: RoleDTO = reactive({
    name: '',
    status: 'ENABLE',
    isDefault:'N'
})
const backTable = () => {
    addOrUpdate.value = false
    resetForm()
}
/**
 * 菜单选项树数据变量
 */
const menuOptions = ref<MenuOptionsVO[]>([]);
/**
* 菜单选项树属性映射结构
*/
const defaultProps = {
    children: 'children',
    label: 'name',

}
/**
 * 树组件引用
 */
const treeRef = ref<InstanceType<typeof ElTree>>()
const submitForm = async (formEl: FormInstance | undefined) => {
    if (!formEl) return
    //获取已经勾选的id集合数据
    addOrUpdateDTO.menuIds = treeRef.value?.getCheckedKeys(false).concat(treeRef.value.getHalfCheckedKeys()) as number[]
    await formEl.validate(async (valid, fields) => {
        if (valid) {
            if (addOrUpdateDTO.id) {
                //做更新操作
                await useUpdateRoleApi(addOrUpdateDTO).then(res => {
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
                await useAddRoleApi(addOrUpdateDTO).then(res => {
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
        menuIds: [],
        isDefault:'N'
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
