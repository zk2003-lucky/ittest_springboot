<template>
    <el-card>
        <el-row :gutter="10">
            <el-col :span="4" v-show="!addOrUpdate">
                <el-input style="width: 100%;margin-bottom: 10px;" placeholder="请输入部门名称" prefix-icon="search" clearable
                    v-model="deptName" />
                <el-tree style="max-width: 100%" default-expand-all node-key="id" :expand-on-click-node="false"
                    :data="deptOptions" :props="defaultProps" ref="treeRef" :filter-node-method="filterNode"
                    @node-click="nodeClick" />
            </el-col>
            <el-col :span="addOrUpdate ? 24 : 20">
                <el-card shadow="never">
                    <template #header>
                        <el-form :inline="true" :model="pageDTO" ref="pageFormRef" v-show="!addOrUpdate">
                            <el-form-item prop="username" label="账号">
                                <el-input v-model="pageDTO.username" placeholder="请输入账号" clearable>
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
                            <el-form-item v-permission="'sys:user:query'">
                                <el-button type="success" :icon="Search" @click="handleQuery" plain>搜索</el-button>
                                <el-button type="info" :icon="Refresh" @click="handleRest(pageFormRef)"
                                    plain>重置</el-button>

                            </el-form-item>
                        </el-form>
                        <div>
                            <el-row v-show="!addOrUpdate">
                                <el-button type="primary" :icon="Plus" plain @click="addUser()" v-permission="'sys:user:add'">新增</el-button>

                                <el-button type="danger" plain :icon="Delete" @click="handleMultipleDelete" v-permission="'sys:user:remove'">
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

                    <el-table :data="pageTableData.list" style="width: 100%;" @selection-change="handleSelectionChange"
                        v-show="!addOrUpdate">
                        <el-table-column type="selection" width="55" />
                        <el-table-column prop="id" label="ID序号" min-width="180" align="center" />
                        <el-table-column prop="username" label="用户名" min-width="220">
                            <template #default="scope">
                                <div class="user" style="display: flex; align-items: center">
                                    <el-image class="avatar" :src="`${avatarAddress}${scope.row.avatar}`"
                                        :zoom-rate="1.2" :max-scale="7" :min-scale="0.2"
                                        :preview-src-list="[`${avatarAddress}${scope.row.avatar}`]" :initial-index="1"
                                        :preview-teleported="true" fit="cover" />
                                    <div>
                                        <p class="user-name">{{ scope.row.username }}</p>
                                        <p class="user-name">{{ scope.row.realName }}</p>
                                    </div>
                                </div>
                            </template>
                        </el-table-column>
                        <el-table-column prop="email" label="邮箱" align="center" width="150" />
                        <el-table-column prop="phone" label="手机号" align="center" width="150" />
                        <el-table-column prop="deptName" label="所属部门" align="center" width="150" />
                        <el-table-column prop="postName" label="岗位" align="center" width="150" />
                        <el-table-column prop="status" label="状态" align="center" width="180">
                            <template #default="scope">
                                <el-tag
                                    :type="scope.row.status === SystemEnums.GeneralStatusEnum.ENABLE ? 'primary' : 'warning'">{{
                                        dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS,
                                            scope.row.status)
                                    }}</el-tag>
                            </template>
                        </el-table-column>
                        <el-table-column prop="gmtCreate" label="创建时间" align="center" :show-overflow-tooltip="true"
                            width="180" />
                        <el-table-column prop="gmtModified" label="更新时间" align="center" :show-overflow-tooltip="true"
                            width="180" />
                        <el-table-column fixed="right" align="center" label="操作" width="320">
                            <template #default="scope">
                                <el-tooltip class="box-item" effect="dark" content="编辑用户" placement="top-start">
                                    <el-button circle :icon="Edit" @click="handleEdit(scope.row)" v-permission="'sys:user:update'">
                                    </el-button>
                                </el-tooltip>
                                <el-tooltip class="box-item" effect="dark" content="重置密码" placement="top-start">
                                    <el-button circle :icon="Key"
                                        @click="resetPasswordDialog(scope.row.id)" v-permission="'sys:user:reset'"></el-button>
                                </el-tooltip>
                                <el-tooltip class="box-item" effect="dark" content="绩效考核" placement="top-start">
                                    <el-button circle :icon="Tickets"
                                        @click="handlePerfEvaluation(scope.row.id)"></el-button>
                                </el-tooltip>
                                <el-tooltip class="box-item" effect="dark" content="删除用户" placement="top-start">
                                    <el-button circle :icon="Delete" @click="handleDelete(scope.row.id)" v-permission="'sys:user:remove'"></el-button>
                                </el-tooltip>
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
                                <el-form ref="addOrUpdateRef" :model="addOrUpdateDTO" :rules="formRules"
                                    label-width="100px">
                                    <el-row>
                                        <el-col :span="8">
                                            <el-form-item label="工号" prop="username" size="large">
                                                <el-input v-model="addOrUpdateDTO.username" placeholder="请输工号" clearable
                                                    maxlength="20" show-word-limit />
                                            </el-form-item>
                                        </el-col>
                                    </el-row>
                                    <el-row>
                                        <el-col :span="8">
                                            <el-form-item label="姓名" prop="realname" size="large">
                                                <el-input v-model="addOrUpdateDTO.realName" placeholder="请输姓名" clearable
                                                    maxlength="20" show-word-limit />
                                            </el-form-item>
                                        </el-col>
                                    </el-row>
                                    <el-row>
                                        <el-col :span="8">
                                            <el-form-item label="用户头像" prop="avatar" size="large">
                                                <Avatar @remove-image="removeAvatar" @upload-success="uploadAvatar"
                                                    :avatar="addOrUpdateDTO.avatar ?? ''">
                                                </Avatar>
                                            </el-form-item>
                                        </el-col>
                                    </el-row>
                                    <el-row>
                                        <el-col :span="8">
                                            <el-form-item label="所属部门" prop="deptId" size="large">
                                                <el-tree-select v-model="addOrUpdateDTO.deptId" :check-strictly=true
                                                    placeholder="选择部门" :render-after-expand=true style="width: 100%;"
                                                    node-key="id" :data="deptOptions" :props="defaultProps" />
                                            </el-form-item>
                                        </el-col>

                                    </el-row>
                                    <el-row>
                                        <el-col :span="8">
                                            <el-form-item label="岗位" prop="postId" size="large">
                                                <el-select v-model="addOrUpdateDTO.postId" placeholder="请选择" clearable
                                                    style="width: 100%;">
                                                    <el-option v-for="item in postOptions" :key="item.id"
                                                        :label="item.postName" :value="item.id" />
                                                </el-select>
                                            </el-form-item>
                                        </el-col>
                                    </el-row>
                                    <el-row>

                                        <el-col :span="8">
                                            <el-form-item label="性别" prop="gender" size="large">
                                                <el-select v-model="addOrUpdateDTO.gender" placeholder="请选择" clearable
                                                    style="width: 100%;">
                                                    <el-option
                                                        v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_GENDER_TYPE)?.list"
                                                        :key="item.dictValue" :label="item.dictLabel"
                                                        :value="item.dictValue" />
                                                </el-select>
                                            </el-form-item>
                                        </el-col>
                                    </el-row>

                                    <el-row>
                                        <el-col :span="8">
                                            <el-form-item label="邮箱" prop="email" size="large">
                                                <el-input v-model="addOrUpdateDTO.email" placeholder="请输入邮箱"
                                                    clearable />
                                            </el-form-item>
                                        </el-col>

                                    </el-row>
                                    <el-row>

                                        <el-col :span="8">
                                            <el-form-item label="手机号" prop="phone" size="large">
                                                <el-input v-model="addOrUpdateDTO.phone" placeholder="请输入手机号"
                                                    clearable />
                                            </el-form-item>
                                        </el-col>
                                    </el-row>

                                    <el-row>
                                        <el-col :span="8">
                                            <el-form-item label="赋予角色" prop="roleIds" size="large">
                                                <el-select v-model="addOrUpdateDTO.roleIds" filterable remote
                                                    reserve-keyword remote-show-suffix multiple placeholder="请选择"
                                                    style="width: 100%;" :remote-method="remoteRoleOptionsMethod">
                                                    <el-option v-for="item in roleOptions" :key="item.id"
                                                        :label="item.name" :value="item.id" />
                                                </el-select>
                                            </el-form-item>
                                        </el-col>

                                    </el-row>
                                    <el-row>
                                        <el-col :span="8">
                                            <el-form-item label="状态" prop="status" size="large">
                                                <el-radio-group v-model="addOrUpdateDTO.status">
                                                    <el-radio-button
                                                        v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS)?.list"
                                                        :key="item.dictValue" :label="item.dictLabel"
                                                        :value="item.dictValue" />
                                                </el-radio-group>
                                            </el-form-item>
                                        </el-col>
                                    </el-row>
                                </el-form>
                            </el-tab-pane>
                        </el-tabs>
                    </div>
                </el-card>
            </el-col>
        </el-row>
        
    </el-card>
    <PerfEvaluation ref="addOrUpdatemodal"></PerfEvaluation>
</template>

<script setup lang="ts">

import { onMounted, reactive, ref, watch } from 'vue';
import { Search, Refresh, Edit, Delete, Plus, Key, Tickets } from '@element-plus/icons-vue'
import { ElMessage, ElNotification, ElTree, type FormInstance, type FormRules } from 'element-plus';
import { useDictStore } from '@/store/dict-store';
import SystemEnums from '@/common/constants/SystemEnums';
import type { PageUserDTO, UserDTO, UserVO } from '@/api/systems/user/types';
import { useAddUserApi, useDeleteUserApi, usePageUserApi, useResetPasswordApi, useUpdateUserApi, useUserDetailApi } from '@/api/systems/user';
import { useDeptTreeOptionsApi } from '@/api/systems/dept';
import type { DeptOptionVO } from '@/api/systems/dept/types';
import ToolUtils from '@/utils/ToolUtils';
import Avatar from '@/common/components/Avatar.vue';
import type { RoleOptionsVO } from '@/api/systems/role/types';
import { useRoleOptionsApi } from '@/api/systems/role';
const dictStore = useDictStore()
const avatarAddress = ref<string>(import.meta.env.VITE_IMAGE_ADDRESS)
import Swal from 'sweetalert2';
import type { PostVO } from '@/api/systems/post/types';
import { usePostOptionsApi } from '@/api/perf/project';
import PerfEvaluation from '@/common/components/PrefEvaluation.vue'
/**
 * 组件名称
 */
defineOptions({
    name: "员工管理"
})

/**
 * 分页查询表单引用
 */
const pageFormRef = ref<FormInstance>()
/**
 * 分页请求DTO
 */
const pageDTO: PageUserDTO = reactive({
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
const handleSelectionChange = (row: UserVO[]) => {
    selectIds.value = row.map(item => {
        return item.id
    })
}
/**
 * 分页列表响应数据
 */
const pageTableData: Page<UserVO> = reactive({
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
    pageDTO.deptId = undefined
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
    await usePageUserApi(pageDTO).then(res => {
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
    loadDeptTreeOptions()
})
/**
 * 新增/编辑表单引用
 */
const addOrUpdateRef = ref<FormInstance>()
/**
 * 新增/编辑请求DTO
 */
const addOrUpdateDTO: UserDTO = reactive({
    username: '',
    realName:'',
    status: 'ENABLE'
})

const addOrUpdate = ref<boolean>(false);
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
                await useUpdateUserApi(addOrUpdateDTO).then(res => {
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
                await useAddUserApi(addOrUpdateDTO).then(res => {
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
const addUser = async () => {
    await usePostOptionsApi().then(res => {
        addOrUpdate.value = true
        postOptions.value = res.data
    }).catch(_err => {
        addOrUpdate.value = false
    })
}
const resetForm = () => {
    addOrUpdateRef.value?.resetFields()
    Object.assign(addOrUpdateDTO, {
        username: '',
        status: 'ENABLE',
        id: undefined,
        avatar: ''
    })
}
/**
 * 
 * @param row 详情按钮事件
 */
const handleEdit = async (row: UserVO) => {
    await usePostOptionsApi().then(res => {
        addOrUpdate.value = true
        postOptions.value = res.data
    }).catch(_err => {
        addOrUpdate.value = false
    })
    await useUserDetailApi(row.id).then(res => {
        Object.assign(addOrUpdateDTO, res.data)
        roleOptions.value = res.data.roles
        addOrUpdate.value = true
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
            await useDeleteUserApi(selectIds.value).then(res => {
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
            await useDeleteUserApi([id]).then(res => {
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

const deptOptions = ref<DeptOptionVO[]>([]);
const defaultProps = {
    children: 'children',
    label: 'name',

}
const loadDeptTreeOptions = async () => {
    await useDeptTreeOptionsApi().then(res => {
        deptOptions.value = res.data
    }).catch(_err => { })
}
/**
 * 部门树组件引用变量
 */
const treeRef = ref<InstanceType<typeof ElTree>>()
/**
* 部门模糊查询部门名称绑定变量
*/
const deptName = ref('')
/**
 * 树组件模糊查询
 */
interface Tree {
    [key: string]: any
}
const filterNode = (value: string, data: Tree) => {
    if (!value) return true
    return data.name.includes(value)
}

const nodeClick = (node: DeptOptionVO) => {
    pageDTO.deptId = node.id
    loadData()
}
watch(deptName, (val) => {
    treeRef.value!.filter(val)
})
const removeAvatar = () => {
    addOrUpdateDTO.avatar = ''
}
const uploadAvatar = (url: string) => {
    addOrUpdateDTO.avatar = url
}
/**
 * 重置密码弹窗警告
 * @param ids 
 */
const resetPasswordDialog = (id: number) => {

    Swal.fire({
        title: '确定重置该用户密码吗?',
        text: "一旦确认用户密码将被重置为默认密码",
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#d33',
        cancelButtonText: '取消',
        confirmButtonText: '确定'
    }).then(async (result) => {
        if (result.value) {
            //调用重置密码接口接口API
            await useResetPasswordApi(id).then(res => {
                ElNotification({
                    title: 'Success',
                    message: res.message,
                    type: 'success',
                })
            }).catch(_err => { })

        }
    })

}

/**
 * 新增/编辑表单校验
 */
const formRules: FormRules = reactive({
    username: [
        {
            required: true, message: "账号长度为1-20", min: 1, max: 20, trigger: 'blur'
        }],
    email: [{
        required: false, validator(_rule, value, callback, _source, _options) {

            if (value && !ToolUtils.validateEmail(value)) {
                callback(new Error("邮箱格式不正确"))
            }
            callback()
        }, trigger: 'blur'
    }],
    phone: [{
        required: false, validator(_rule, value, callback, _source, _options) {
            if (value && !ToolUtils.validatePhoneNumber(value)) {
                callback(new Error("手机格式不正确"))
            }
            callback()
        }, trigger: 'blur'
    }],
    deptId: [{ required: true, message: "请选择所属部门", trigger: 'blur' }],
    postId: [{ required: true, message: "请选择所属岗位", trigger: 'blur' }],
    gender: [{ required: true, message: "请选择性别", trigger: 'blur' }],


})
/**
 * 角色下拉选择框
 */
const roleOptions = ref<RoleOptionsVO[]>([])
const remoteRoleOptionsMethod = async (query: string) => {
    await useRoleOptionsApi(query).then(res => {
        roleOptions.value = res.data
    }).catch(_err => { })
}
const postOptions = ref<PostVO[]>([]);
const getCurrentYearMonth = () => {
    const date = new Date();
    const year = date.getFullYear();
    const month = (date.getMonth() + 1).toString().padStart(2, '0');
    return `${year}-${month}`;
};
/**
 * 新增/编辑表单引用
 */
const addOrUpdatemodal = ref<InstanceType<typeof PerfEvaluation> | null>(null)
const handlePerfEvaluation = (id: number) => {
    addOrUpdatemodal.value?.createOpen(id, getCurrentYearMonth())
}


</script>

<style scoped lang="scss">
.pagination-container {
    padding: 10px 0px 0px;
}

.user {
    .avatar {
        width: 60px;
        height: 60px;
        border-radius: 6px;
        border: 1px solid #eeeeee;
    }

    div {
        margin-left: 10px;

        .user-name {
            font-weight: 500;
            color: var(--art-text-gray-800);
        }
    }
}
</style>
