<template>
    <el-drawer :with-header="false" :model-value="props.visible" size="50%" @close="closeDictDatalist">
        <el-card shadow="never">
            <template #header>
                <el-form :inline="true" :model="pageDTO" v-show="!addOrUpdate">
                    <el-form-item prop="dictCode" label="字典名称">
                        <el-select v-model="pageDTO.dictCode" placeholder="请选择" style="width: 240px" clearable
                            @change="dictCodeChange">
                            <el-option v-for="item in dictStore.getAllDictCode()" :key="item.dictCode"
                                :label="item.dictName" :value="item.dictCode" />
                        </el-select>
                    </el-form-item>
                    <el-form-item label="状态" prop="status">
                        <el-select v-model="pageDTO.status" placeholder="请选择状态" clearable style="width: 120px;">
                            <el-option label="启用" value="ENABLE"></el-option>
                            <el-option label="禁用" value="DISABLE"></el-option>
                        </el-select>
                    </el-form-item>

                    <el-form-item>
                        <el-button type="success" :icon="Search" @click="handleQuery" plain>搜索</el-button>

                    </el-form-item>
                </el-form>

                <div>
                    <el-row v-show="!addOrUpdate">
                        <el-button type="primary" :icon="Plus" @click="addDictData()" plain>新增</el-button>
                        <el-popconfirm title="删除后不可恢复，是否删除？" @confirm="handleMultipleDelete" cancel-button-text="取消"
                            cancel-button-type="default" confirm-button-text="确定" confirm-button-type="primary">
                            <template #reference>
                                <el-button type="danger" plain :icon="Delete">
                                    删除 {{ ids.length > 0 ? ids.length + ' 项' : '' }}
                                </el-button>
                            </template>
                        </el-popconfirm>
                    </el-row>
                    <el-row v-show="addOrUpdate">
                        <el-button type="primary" plain icon="Back" @click="backTable">返回
                        </el-button>
                        <el-button type="success" plain icon="Check" @click="submitForm(addOrUpdateFormRef)">保存
                        </el-button>
                    </el-row>
                </div>
            </template>

            <el-table :data="pageTableData.list" style="width: 100%" @selection-change="handleSelectionChange"
                v-show="!addOrUpdate">
                <el-table-column type="selection" width="55" />
                <el-table-column prop="dictCode" label="字典编码" align="center" width="180" />
                <el-table-column prop="dictLabel" label="字典标签" align="center" />
                <el-table-column prop="dictValue" label="标签值" align="center" />
                <el-table-column prop="status" label="状态" width="180" align="center">
                    <template #default="scope">
                        <el-tag
                            :type="scope.row.status === SystemEnums.GeneralStatusEnum.ENABLE ? 'primary' : 'warning'">{{
                                dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS, scope.row.status)
                            }}</el-tag>
                    </template>
                </el-table-column>
                <el-table-column fixed="right" align="center" label="操作" width="180">
                    <template #default="scope">
                        <el-button circle :icon="Edit" @click="handleEdit(scope.row)">

                        </el-button>
                        <el-popconfirm title="删除后不可恢复，是否删除？" @confirm="handleDelete(scope.row.id)"
                            cancel-button-text="取消" cancel-button-type="default" confirm-button-text="确定"
                            confirm-button-type="primary">
                            <template #reference>
                                <el-button circle :icon="Delete">

                                </el-button>
                            </template>
                        </el-popconfirm>
                    </template>
                </el-table-column>
            </el-table>
            <div class="pagination-container" v-show="!addOrUpdate">
                <el-pagination v-model:current-page="pageDTO.current" v-model:page-size="pageDTO.size"
                    :page-sizes="[10, 20, 30, 100]" :small=false :disabled=false :background=true
                    layout="total, sizes, prev, pager, next, jumper" :total="pageTableData.total"
                    @size-change="handleSizeChange" @current-change="handleCurrentChange" />
            </div>
            <el-tabs type="border-card" v-show="addOrUpdate">
                <el-tab-pane label="基本信息">
                    <el-form ref="addOrUpdateFormRef" :model="dictFormData" :rules="userRules" label-width="100px"
                        v-show="addOrUpdate">
                        <el-form-item prop="dictCode" label="字典名称" size="large">
                            <el-select disabled v-model="dictFormData.dictCode" class="m-2" placeholder="Select"
                                style="width: 100%;">
                                <el-option v-for="item in dictStore.getAllDictCode()" :key="item.dictCode"
                                    :label="item.dictName" :value="item.dictCode" />
                            </el-select>
                        </el-form-item>
                        <el-form-item label="字典标签" prop="dictLabel" size="large">
                            <el-input v-model="dictFormData.dictLabel" placeholder="请输入字典标签键名称" clearable />
                        </el-form-item>
                        <el-form-item prop="dictValue" label="标签值" size="large">
                            <el-input v-model="dictFormData.dictValue" placeholder="请输入字典标签键值" clearable />
                        </el-form-item>
                        <el-form-item label="状态" prop="status" size="large">
                            <el-radio-group v-model="dictFormData.status">
                                <el-radio-button label="启用" value="ENABLE" />
                                <el-radio-button label="禁用" value="DISABLE" />
                            </el-radio-group>
                        </el-form-item>
                        <el-form-item label="备注" prop="remark" size="large">
                            <el-input v-model="dictFormData.remark" maxlength="128" placeholder="请输入备注信息"
                                show-word-limit type="textarea" clearable />
                        </el-form-item>

                    </el-form>
                </el-tab-pane>
            </el-tabs>

        </el-card>

    </el-drawer>
</template>

<script setup lang="ts">
import { reactive, ref, toRef, watch } from 'vue';
import { Search, Edit, Delete, Plus } from '@element-plus/icons-vue'
import { ElMessage, ElNotification, type FormInstance, type FormRules } from 'element-plus';
import type { DictDataDTO, DictDataVO, PageDictDataDTO } from '@/api/systems/dict/data/types';
import { useAddDictDataApi, useDeletedDictDatasApi, useDetailDictDataApi, usePageDictDataListApi, useUpdateDictDataApi } from '@/api/systems/dict/data';
import { useDictStore } from '@/store/dict-store';
import SystemEnums from '@/common/constants/SystemEnums';

const dictStore = useDictStore()
/**
 * 触发自定义事件
 * 与父组件交互
 */
const emit = defineEmits(['close'])
/**
 * 透传属性
 */
const props = defineProps<{
    visible: boolean;
    dictCode: string
}>()

/**
 * 分页请求DTO
 */
const pageDTO: PageDictDataDTO = reactive({
    size: 10,
    current: 1,
    dictCode: props.dictCode,

})
/**
 * 列表选中数据id集合
 */
const ids = ref<number[]>([])
/**
 * 列表选中数据事件
 */
const handleSelectionChange = (row: DictDataVO[]) => {
    ids.value = row.map(dict => {
        return dict.id
    })
}
/**
 * 分页列表响应数据
 */
const pageTableData: Page<DictDataVO> = reactive({
    list: [],
    total: 0
})
const addOrUpdate = ref<boolean>(false);
const addOrUpdateFormRef = ref<FormInstance>()
/**
 * 
 * @param id 新增数据字典标签值
 */
const addDictData = () => {
    addOrUpdate.value = true
}
const backTable = () => {
    addOrUpdate.value = false
    resetForm()

}
/**
 * 查询事件
 */
const handleQuery = () => {
    loadData()
}
/**
 * 批量删除事件
 */
const handleMultipleDelete = () => {
    if (ids.value.length === 0) {
        ElMessage('请勾选数据')
        return
    }
    openDeleteDialog(ids.value)
}
/**
 * 调用后端api查询数据展示
 */
const loadData = async () => {
    await usePageDictDataListApi(pageDTO).then(res => {
        pageTableData.list = res.data.list
        pageTableData.total = res.data.total
    }).catch(_error => { })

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
 * 
 * @param row 工具栏编辑
 */
const handleEdit = async (row: DictDataVO) => {
    await useDetailDictDataApi(row.id).then(res => {
        Object.assign(dictFormData, res.data);
        addOrUpdate.value = true

    }).catch(_err => {
        addOrUpdate.value = false
    })

}
/**
 * 
 * @param id 工具栏删除
 */
const handleDelete = (id: number) => {
    openDeleteDialog([id])
}
/**
 * 
 * @param ids 删除二次确认
 */
const openDeleteDialog = async (ids: number[]) => {
    await useDeletedDictDatasApi(ids).then(res => {
        ElNotification({
            title: 'Success',
            message: res.message,
            type: 'success',
        })
        loadData()
    })
}
//新增/编辑
const dictFormData: DictDataDTO = reactive({
    dictLabel: '',
    dictValue: '',
    dictCode: toRef(pageDTO, 'dictCode'),
    status: 'ENABLE'
})
const userRules: FormRules = reactive({
    dictCode: [{ required: true, message: "字典编码不能为空", trigger: 'blur' }],
    dictLabel: [{ required: true, message: "字典标签名称不能为空", trigger: 'blur' }],
    dictValue: [{ required: true, message: "标签值不能为空", trigger: 'blur' }],

})
const submitForm = (formEl: FormInstance | undefined) => {
    if (!formEl) {
        return false
    }
    formEl.validate(async (validate: boolean) => {
        if (validate) {
            if (dictFormData.id) {
                await useUpdateDictDataApi(dictFormData).then(res => {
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
                await useAddDictDataApi(dictFormData).then(res => {
                    ElNotification({
                        title: 'Success',
                        message: res.message,
                        type: 'success',
                    })
                    resetForm()
                    addOrUpdate.value = false
                    loadData()
                }).catch(_err => { })
            }

        }
    })

}

/**
 * 关闭标签值列表事件
 */
const closeDictDatalist = () => {
    addOrUpdate.value = false
    emit('close')

}
/**
 * 切换字典类型事件
 */
const dictCodeChange = (value: any) => {
    pageDTO.dictCode = value
    loadData()
}
watch(() => props.dictCode, () => {
    pageDTO.dictCode = props.dictCode
    loadData()
})
const resetForm = () => {
    // addOrUpdateFormRef.value?.resetFields()
    Object.assign(dictFormData, {
        dictLabel: '',
        dictValue: '',
        status: 'ENABLE',
        id: undefined,
        remark:''
    })
}
</script>

<style scoped lang="scss">
.pagination-container {
    padding: 10px 0px 0px;
}
</style>
