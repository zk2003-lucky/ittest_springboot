<template>
    <el-card>
        <template #header>
            <el-form :inline="true" :model="menuForm" ref="menuFormRef" v-show="!addOrUpdate" v-permission="'sys:menu:query'">
                <el-form-item label="菜单名称" prop="name">
                    <el-input v-model="menuForm.name" placeholder="请输入菜单名称" clearable />
                </el-form-item>
                <el-form-item label="状态" prop="status">
                    <el-select v-model="menuForm.status" placeholder="请选择状态" clearable style="width: 120px;">
                        <el-option
                            v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS)?.list"
                            :key="item.dictValue" :label="item.dictLabel" :value="item.dictValue" />
                    </el-select>
                </el-form-item>

                <el-form-item>
                    <el-button type="success" @click="handleQuery" plain :icon="Search">搜索</el-button>
                    <el-button type="info" @click="handleRest(menuFormRef)" plain :icon="Refresh">重置</el-button>
                </el-form-item>
            </el-form>
            <div>
                <el-row v-show="!addOrUpdate">
                    <ElButton :icon="Plus" plain type='primary' @click="addMenu()" v-permission="'sys:menu:add'">新增</ElButton>
                    <ElButton :icon="Sort" plain type='info' @click="handleToggle">展开/择叠</ElButton>
                </el-row>
                <el-row v-show="addOrUpdate">
                    <el-button type="primary" plain icon="Back" @click="backTable">返回
                    </el-button>
                    <el-button type="success" plain icon="Check" @click="submitForm(addOrUpdateRef)">保存
                    </el-button>
                </el-row>
            </div>
        </template>

        <ElTable :data="menus" row-key="id" :default-expand-all="isExpandAll" :key="tableKey" v-show="!addOrUpdate">
            <el-table-column prop="name" label="菜单名称" align="center" min-width="180" />
            <el-table-column prop="icon" label="图标" align="center" width="120">
                <template #default="scope">
                    <el-icon v-if="scope.row.icon">
                        <component :is="scope.row.icon"></component>
                    </el-icon>

                </template>
            </el-table-column>
            <el-table-column prop="type" label="类型" align="center" width="120">
                <template #default="scope">
                    <ElTag v-if="scope.row.type === SystemEnums.MenuTypeEnum.directory" type="success">
                        {{ dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_MENU_STATUS, scope.row.type) }}
                    </ElTag>
                    <ElTag v-else-if="scope.row.type === SystemEnums.MenuTypeEnum.menu" type="primary">
                        {{ dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_MENU_STATUS, scope.row.type) }}
                    </ElTag>
                    <ElTag v-else type="warning">
                        {{ dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_MENU_STATUS, scope.row.type) }}
                    </ElTag>
                </template>
            </el-table-column>
            <el-table-column prop="path" label="路由地址" align="center" width="220" />
            <el-table-column prop="perm" label="可操作权限" align="center" width="180" />
            <el-table-column prop="sort" label="排序" align="center" width="80" />
            <el-table-column prop="status" label="状态" align="center" width="80">
                <template #default="scope">
                    <el-tag :type="scope.row.status === SystemEnums.GeneralStatusEnum.ENABLE ? 'primary' : 'warning'">{{
                        dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS, scope.row.status)
                        }}</el-tag>
                </template>
            </el-table-column>
            <el-table-column prop="gmtCreate" label="创建时间" align="center" width="220" />
            <el-table-column fixed="right" label="操作" align="center" min-width="220">
                <template #default="scope">
                    <el-button :icon="Plus" @click="toolAddMenu(scope.row.id)" circle
                        v-if="scope.row.type !== SystemEnums.MenuTypeEnum.btn" v-permission="'sys:menu:add'"></el-button>
                    <el-button circle :icon="Edit" @click="handleEditMenu(scope.row.id)" v-permission="'sys:menu:update'"></el-button>
                    <el-button circle :icon="Delete" @click="handleDeleteMenu(scope.row.id)" v-permission="'sys:menu:remove'"></el-button>

                </template>
            </el-table-column>
        </ElTable>
        <div v-show="addOrUpdate">
            <el-tabs type="border-card">
                <el-tab-pane label="基本信息">
                    <el-form :model="menuDto" class="menu-detail-container" ref="addOrUpdateRef" :rules="formRules">
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="菜单类型" prop="type" size="large">
                                    <el-radio-group v-model="menuDto.type">
                                        <el-radio-button
                                            v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_MENU_STATUS)?.list"
                                            :key="item.dictValue" :label="item.dictLabel" :value="item.dictValue" />
                                    </el-radio-group>
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="父级菜单" prop="parentId" size="large">
                                    <el-tree-select v-model="menuDto.parentId" :data="menuOptions" check-strictly
                                        :render-after-expand="false" style="width: 100%" node-key="id"
                                        :props="defaultProps" placeholder="请选择上级菜单" :disabled="parentTag" />
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="菜单名称" prop="name" size="large">
                                    <ElInput placeholder="请输入菜单名称" v-model="menuDto.name" clearable>
                                    </ElInput>
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="菜单图标" prop="icon" size="large"
                                    v-show="menuDto.type === SystemEnums.MenuTypeEnum.directory || menuDto.type === SystemEnums.MenuTypeEnum.menu">
                                    <icon-select ref="svgSelectModal" @select-icon="handleSvgSelect"
                                        @clean-select-icon="handleSvgClean" :icon-name="menuDto.icon">
                                    </icon-select>
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row v-show="menuDto.type === SystemEnums.MenuTypeEnum.menu">
                            <el-col :span="12">
                                <el-form-item prop="path" size="large">
                                    <template #label>
                                        <el-tooltip class="box-item" effect="dark"
                                            content="访问的路由地址，如：`/sys/user`，如外网地址需内链访问则以`http(s)://`开头" placement="top">
                                            <el-icon>
                                                <QuestionFilled />
                                            </el-icon>
                                        </el-tooltip>
                                        路由地址
                                    </template>
                                    <ElInput placeholder="请输入路由地址" v-model="menuDto.path" clearable>
                                    </ElInput>
                                </el-form-item>
                            </el-col>

                        </el-row>

                        <el-row v-show="menuDto.type === SystemEnums.MenuTypeEnum.menu">
                            <el-col :span="12" v-show="ToolUtils.isExternalLink(menuDto.path ?? '')">
                                <el-form-item prop="openWith" size="large">
                                    <template #label>
                                        <el-tooltip class="box-item" effect="dark"
                                            content="路由路径是外链的时候我们可以选择内部iframe打开或者直接跳转访问" placement="top">
                                            <el-icon>
                                                <QuestionFilled />
                                            </el-icon>
                                        </el-tooltip>
                                        打开方式
                                    </template>
                                    <el-radio-group v-model="menuDto.openWith">
                                        <el-radio-button value="inner">内部打开</el-radio-button>
                                        <el-radio-button value="outside">外部打开</el-radio-button>

                                    </el-radio-group>
                                </el-form-item>
                            </el-col>
                            <el-col :span="12" v-show="!ToolUtils.isExternalLink(menuDto.path ?? '')">

                                <el-form-item prop="component" size="large">
                                    <template #label>
                                        <el-tooltip class="box-item" effect="dark"
                                            content="访问的组件路径，如：`/systems/menu/index`，默认在`views`目录下`" placement="top">
                                            <el-icon>
                                                <QuestionFilled />
                                            </el-icon>
                                        </el-tooltip>
                                        组件路径
                                    </template>
                                    <ElInput placeholder="请输入组件路径" v-model="menuDto.component" clearable>
                                    </ElInput>
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row v-show="menuDto.type === SystemEnums.MenuTypeEnum.menu">
                            <el-col :span="4">
                                <el-form-item prop="alwaysAlive" size="large">
                                    <template #label>
                                        <el-tooltip class="box-item" effect="dark" content="用于设置vue keep alive 组件切换是否缓存"
                                            placement="top">
                                            <el-icon>
                                                <QuestionFilled />
                                            </el-icon>
                                        </el-tooltip>
                                        是否缓存
                                    </template>
                                    <el-radio-group v-model="menuDto.isCache">
                                        <el-radio-button value='Y'>是</el-radio-button>
                                        <el-radio-button value='N'>否</el-radio-button>
                                    </el-radio-group>
                                </el-form-item>
                            </el-col>
                            <el-col :span="4">

                                <el-form-item prop="fixed" size="large">
                                    <template #label>
                                        <el-tooltip class="box-item" effect="dark" content="首页tab栏目是否禁止关闭"
                                            placement="top">
                                            <el-icon>
                                                <QuestionFilled />
                                            </el-icon>
                                        </el-tooltip>
                                        是否固定
                                    </template>
                                    <el-radio-group v-model="menuDto.isFixed">
                                        <el-radio-button value='Y'>是</el-radio-button>
                                        <el-radio-button value='N'>否</el-radio-button>
                                    </el-radio-group>
                                </el-form-item>
                            </el-col>
                            <el-col :span="4">

                                <el-form-item label="状态" prop="status" size="large">
                                    <el-radio-group v-model="menuDto.status">
                                        <el-radio-button
                                            v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS)?.list"
                                            :key="item.dictValue" :label="item.dictLabel" :value="item.dictValue" />
                                    </el-radio-group>
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row v-show="menuDto.type === SystemEnums.MenuTypeEnum.btn">
                            <el-col :span="12">
                                <el-form-item prop="perm" size="large">
                                    <template #label>
                                        <el-tooltip class="box-item" effect="dark"
                                            content="前端用于控制按钮显示隐藏，后端用于控制接口访问如`sys:user:add`" placement="top">
                                            <el-icon>
                                                <QuestionFilled />
                                            </el-icon>
                                        </el-tooltip>
                                        权限标识
                                    </template>
                                    <ElInput placeholder="请输入权限标识" v-model="menuDto.perm" clearable>
                                    </ElInput>
                                </el-form-item>
                            </el-col>
                        </el-row>
                        <el-row>
                            <el-col :span="12">
                                <el-form-item label="排序" prop="sort" size="large">
                                    <el-input-number v-model="menuDto.sort" controls-position="right" :min="0"
                                        :max="100" />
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

import { Delete, Edit, Plus, Refresh, Search, Sort } from '@element-plus/icons-vue';
import { ElNotification, type FormInstance, type FormRules } from 'element-plus';
import { onMounted, reactive, ref } from 'vue';
import type { MenuDTO, MenuOptionsVO, MenusDTO, MenusVO } from '@/api/systems/menu/types';
import { useAddMenuApi, useDeleteMenuApi, useGetMenuDetailApi, useGetMenusApi, useMenuTreeOptionsApi, useUpdateMenuApi } from '@/api/systems/menu';
import IconSelect from '@/common/components/IconSelect.vue';
import SystemEnums from '@/common/constants/SystemEnums';
import ToolUtils from '@/utils/ToolUtils';
import { useDictStore } from '@/store/dict-store';
const dictStore = useDictStore()
import Swal from 'sweetalert2';
defineOptions({
    name: "菜单管理"
})
/**
 * 菜单管理列表查询表单引用
 */
const menuFormRef = ref<FormInstance>()
/**
 * 菜单列表查询双向绑定变量
 */
const menuForm: MenusDTO = reactive({})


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
const menus = ref<MenusVO[]>([])
/**
 * 加载菜单管理列表接口方法
 */
const loadData = async () => {
    await useGetMenusApi(menuForm).then(res => {
        menus.value = res.data
    }).catch(_err => { })
}
onMounted(() => {
    loadData()
})

/**
 * 菜单管理列表查询表单引用
 */
const addOrUpdateRef = ref<FormInstance>()
/**
 * 新增/编辑请求DTO
 */
const menuDto: MenuDTO = reactive({
    name: '',
    status: 'ENABLE',
    sort: 0,
    type: 'DIR',
    isFixed: 'Y',
    isCache: 'Y',
    openWith: SystemEnums.OpenWithEnum.INNER,
    parentId: undefined,
})
/**
 * 新增/编辑表单校验
 */
const formRules = reactive<FormRules<MenuDTO>>({
    parentId: [{
        required: true, message: "父级菜单不能为空", trigger: 'blur'
    }],
    name: [{
        required: true, message: "菜单名称不能为空", trigger: 'blur'
    }],
    type: [{
        required: true, message: "菜单类型不能为空", trigger: 'blur'
    }],
    sort: [{
        required: true, message: "排序不能为空", trigger: 'blur'
    }],
    component: [
        {
            validator(_rule, value, callback, _source, _options) {
                if (menuDto.type === SystemEnums.MenuTypeEnum.menu && !ToolUtils.isExternalLink(menuDto.path ?? '') && !value) {
                    callback(new Error("路由组件路径不能为空"))
                }
                callback()
            }, trigger: 'blur'
        }
    ],
    path: [{
        validator(_rule, value, callback, _source, _options) {
            if (menuDto.type === SystemEnums.MenuTypeEnum.menu && !value) {
                callback(new Error("路由地址不能为空"))
            }
            callback()
        }, trigger: 'blur'
    }],
    perm: [
        {
            validator(_rule, value, callback, _source, _options) {
                if (menuDto.type === SystemEnums.MenuTypeEnum.btn && !value) {
                    callback(new Error("权限标识不能为空"))
                }
                callback()
            }, trigger: 'blur'
        }
    ]
})
const parentTag = ref<boolean>(false)
/**
 * 菜单树双向绑定变量
 */
const menuOptions = ref<MenuOptionsVO[]>([])
/**
 * 树形结构字段映射
 */
const defaultProps = {
    children: 'children',
    label: 'name',
}
/**
 * 自定义svg图标选择器引用
 */
const svgSelectModal = ref<InstanceType<typeof IconSelect> | null>(null)
/**
 * svg 图标选择器选中事件监听
 */
const handleSvgSelect = (name: string) => {
    menuDto.icon = name
}
/**
 * svg 清空事件监听
 */
const handleSvgClean = () => {
    menuDto.icon = ''
}
const addOrUpdate = ref<boolean>(false);
/**
 * 新增菜单按钮事件
 */
const addMenu = async () => {
    parentTag.value = false
    await useMenuTreeOptionsApi(true, true).then(res => {
        menuOptions.value = res.data
        addOrUpdate.value = true
    }).catch(_err => {
        addOrUpdate.value = false
    })
}

/**
 * 列表工具栏新增按钮事件
 */
const toolAddMenu = async (id: number) => {
    menuDto.parentId = id
    parentTag.value = true
    await useMenuTreeOptionsApi(true, true, id).then(res => {
        menuOptions.value = res.data
        addOrUpdate.value = true
    }).catch(_err => {
        addOrUpdate.value = false
    })
}
/**
 * 编辑菜单按钮事件
 */
const handleEditMenu = async (menuId: number) => {
    await useMenuTreeOptionsApi(true, true, menuId).then(res => {
        menuOptions.value = res.data

    }).catch(_err => {
    
    })
    await useGetMenuDetailApi(menuId).then(res => {
        Object.assign(menuDto, res.data)
        addOrUpdate.value = true
    }).catch(_err => {
        addOrUpdate.value = false
    })
}
const backTable = () => {
    addOrUpdate.value = false
    resetForm()
}
const submitForm = async (formEl: FormInstance | undefined) => {

    if (!formEl) return
    await formEl.validate(async (valid, fields) => {
        if (valid) {
            if (menuDto.id) {
                await useUpdateMenuApi(menuDto).then(res => {
                    ElNotification({
                        title: 'Success',
                        message: res.message,
                        type: 'success',
                    })
                    resetForm()
                    addOrUpdate.value = false
                    loadData()
                }).catch(_err => { })
            } else {
                await useAddMenuApi(menuDto).then(res => {
                    ElNotification({
                        title: 'Success',
                        message: res.message,
                        type: 'success',
                    })
                    resetForm()
                    addOrUpdate.value = false
                    loadData()
                }).catch(_err => {

                })
            }

        } else {
            console.log('error submit!', fields)
        }
    })
}

/**
 * 删除菜单按钮事件
 */
const handleDeleteMenu = async (id: number) => {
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
            await useDeleteMenuApi(id).then(res => {
                ElNotification({
                    title: 'Success',
                    message: res.message,
                    type: 'success',
                })
                loadData()
            }).catch(_err => {

            })

        }
    })
}
/**
 * 菜单列表展开/择叠事件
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

/**
 * 重置表单
 */
const resetForm = () => {
    svgSelectModal.value?.cleanSelectIcon()
    addOrUpdateRef.value?.resetFields()
    Object.assign(menuDto, {
        name: '',
        status: 'ENABLE',
        sort: 0,
        type: 'DIR',
        isFixed: 'Y',
        isCache: 'Y',
        openWith: SystemEnums.OpenWithEnum.INNER,
        parentId: undefined,
        id: undefined,
        icon: ''
    })
}

</script>

<style scoped lang="scss">
.el-icon:hover {
    color: $theme-hover-color;
}

.menu-detail-container {
    :deep(.el-form-item__label) {
        width: 110px !important;
        justify-content: center;
        align-items: center;
    }
}
</style>
