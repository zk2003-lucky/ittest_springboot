<template>
  <el-card>
    <template #header>
      <el-form :inline="true" :model="pageDTO" ref="pageFormRef" v-show="!addOrUpdate" v-permission="'sys:dict:query'">
        <el-form-item prop="dictName" label="字典名称">
          <el-input v-model="pageDTO.dictName" placeholder="请输入字典名称" clearable>
          </el-input>
        </el-form-item>
        <el-form-item prop="dictCode" label="字典编码">
          <el-input v-model="pageDTO.dictCode" placeholder="请输入字典类型编码" clearable>
          </el-input>
        </el-form-item>
        <el-form-item label="字典状态" prop="status">
          <el-select v-model="pageDTO.status" placeholder="请选择状态" clearable style="width: 120px;">
            <el-option label="启用" value="ENABLE"></el-option>
            <el-option label="禁用" value="DISABLE"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="创建时间" prop="timeRange">
          <el-date-picker v-model="pageDTO.timeRange" type="datetimerange" range-separator="To" start-placeholder="开始时间"
            end-placeholder="结束时间" format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DDTHH:mm:ss.000Z" />
        </el-form-item>
        <el-form-item>
          <el-button type="success" :icon="Search" @click="handleQuery" plain>搜索</el-button>
          <el-button type="info" :icon="Refresh" @click="handleRest(pageFormRef)" plain>重置</el-button>
        </el-form-item>
      </el-form>
      <div>
        <el-row v-show="!addOrUpdate">
          <el-button type="primary" :icon="Plus" @click="addDictType()" plain v-permission="'sys:dict:add'">新增</el-button>

          <el-button type="danger" plain :icon="Delete" @click="handleMultipleDelete" v-permission="'sys:dict:remove'">
            删除 {{ dictCodes.length > 0 ? dictCodes.length + ' 项' : '' }}
          </el-button>

          <el-button type="danger" :icon="Refresh" @click="handleRefreshCache" plain>刷新缓存</el-button>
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
      <el-table-column prop="id" label="ID序号" min-width="120" align="center" />
      <el-table-column prop="dictName" label="字典名称" align="center" min-width="220" />
      <el-table-column prop="dictCode" label="字典类型编码" align="center" width="150" />
      <el-table-column prop="status" label="状态" width="150" align="center">
        <template #default="scope">
          <el-tag :type="scope.row.status === SystemEnums.GeneralStatusEnum.ENABLE ? 'primary' : 'warning'">{{
            dictStore.getDictDataLabel(SystemEnums.DictCodeEnum.SYS_GENERAL_STATUS, scope.row.status)
          }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="remark" label="备注" align="center" :show-overflow-tooltip="true" min-width="220" />
      <el-table-column prop="gmtCreate" label="创建时间" align="center" width="180" />
      <el-table-column prop="gmtModified" label="更新时间" align="center" width="180" />
      <el-table-column fixed="right" align="center" label="操作" width="220">
        <template #default="scope">
          <el-button circle :icon="Edit" @click="handleEdit(scope.row)" v-permission="'sys:dict:update'">
          </el-button>
          <el-button circle :icon="List" @click="handlelist(scope.row)" v-permission="'sys:dict:update'">
          </el-button>
          <el-button circle :icon="Delete" @click="handleDelete(scope.row.dictCode)" v-permission="'sys:dict:remove'">
          </el-button>
        </template>
      </el-table-column>
    </el-table>
    <div class="pagination-container" v-show="!addOrUpdate">
      <el-pagination v-model:current-page="pageDTO.current" v-model:page-size="pageDTO.size"
        :page-sizes="[10, 20, 30, 100]" :small=false :disabled=false :background=true
        layout="total, sizes, prev, pager, next, jumper" :total="pageTableData.total" @size-change="handleSizeChange"
        @current-change="handleCurrentChange" />
    </div>
    <el-tabs type="border-card" v-show="addOrUpdate">
      <el-tab-pane label="基本信息">
        <el-form ref="addOrUpdateFormRef" :model="dictFormData" :rules="userRules">
          <el-row>
            <el-col :span="10">
              <el-form-item label="字典名称" prop="dictName" size="large">
                <el-input v-model="dictFormData.dictName" placeholder="请输入字典名称" clearable />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="10">
              <el-form-item prop="dictCode" size="large">
                <el-input v-model="dictFormData.dictCode" placeholder="请输入字典类型编码" clearable />
                <template #label>
                  <el-tooltip content="数据存储中的Key值，如：`sys_menu_status`" placement="top" style="line-height: 100%;">
                    <el-icon>
                      <QuestionFilled />
                    </el-icon>
                  </el-tooltip>
                  字典编码
                </template>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="10">
              <el-form-item label="状态" prop="status" size="large">
                <el-radio-group v-model="dictFormData.status">
                  <el-radio-button label="启用" value="ENABLE" />
                  <el-radio-button label="禁用" value="DISABLE" />
                </el-radio-group>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="10">
              <el-form-item label="备注" prop="remark" size="large">
                <el-input v-model="dictFormData.remark" maxlength="128" placeholder="请输入备注信息" show-word-limit
                  type="textarea" clearable />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
      </el-tab-pane>
    </el-tabs>
    <dict-data-list :dict-code="dictCode" :visible="ditcDataVisable" @close="closeDictDataList"></dict-data-list>
  </el-card>

</template>

<script setup lang="ts">

import { onMounted, reactive, ref } from 'vue';
import { Search, Refresh, Edit, Delete, Plus, List } from '@element-plus/icons-vue'
import { ElMessage, ElNotification, type FormInstance, type FormRules } from 'element-plus';
import type { DictTypeDTO, PageDictTypeDTO, PageDictTypeVO } from '@/api/systems/dict/type/types';
import { useAddDictTypeApi, useDeletedDictTypesApi, useDetailDictTypeApi, usePageDictTypeListApi, useRefreshCacheApi, useUpdateDictTypeApi } from '@/api/systems/dict/type';
import DictDataList from './components/dict-data-list.vue'
import SystemEnums from '@/common/constants/SystemEnums';
const dictStore = useDictStore()
import Swal from 'sweetalert2';
import { useDictStore } from '@/store/dict-store';
//自定义组件名称用于组件keep-alive缓存和菜单名称对应
defineOptions({
  name: "字典管理"
})

/**
 * 数据字典分页查询查询表单引用
 */
const pageFormRef = ref<FormInstance>()
/**
 * 分页请求DTO
 */
const pageDTO: PageDictTypeDTO = reactive({
  size: 10,
  current: 1
})
/**
 * 列表选中数据数据编码集合
 */
const dictCodes = ref<string[]>([])
const handleSelectionChange = (row: PageDictTypeVO[]) => {
  dictCodes.value = row.map(dictType => {
    return dictType.dictCode
  })
}
/**
 * 分页列表响应数据
 */
const pageTableData: Page<PageDictTypeVO> = reactive({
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
  await usePageDictTypeListApi(pageDTO).then(res => {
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
 * @param formEl 重置分页查询form表单
 */
const handleRest = (formEl: FormInstance | undefined) => {
  if (!formEl) return
  formEl.resetFields()
  pageDTO.endTime = undefined
  pageDTO.startTime = undefined
}
/**
 * 批量删除
 */
const handleMultipleDelete = () => {
  if (dictCodes.value.length === 0) {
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
  }).then((result) => {
    if (result.value) {
      openDeleteDialog(dictCodes.value)

    }
  })

}


/**
 * 
 * @param dictCode 工具栏删除
 */
const handleDelete = (dictCode: string) => {
  Swal.fire({
    title: '确认要删除选中的数据吗?',
    text: "确认后数据将被永久删除",
    icon: 'warning',
    showCancelButton: true,
    confirmButtonColor: '#d33',
    cancelButtonText: '取消',
    confirmButtonText: '确定'
  }).then((result) => {
    if (result.value) {
      openDeleteDialog([dictCode])

    }
  })

}
const ditcDataVisable = ref<boolean>(false)
const dictCode = ref('')
/**
 * 
 * @param row 工具栏列表事件
 */
const handlelist = (row: PageDictTypeVO) => {
  ditcDataVisable.value = true
  dictCode.value = row.dictCode
}
/**
 * 关闭数据字典标签列表事件
 */
const closeDictDataList = () => {
  ditcDataVisable.value = false
  dictCode.value = ''
}
/**
 * 
 * @param dictCodes 删除
 */
const openDeleteDialog = async (dictCodes: string[]) => {
  await useDeletedDictTypesApi(dictCodes).then(_res => {
    Swal.fire({
      icon: 'success',
      title: '删除成功',
      showConfirmButton: false,
      timer: 1500
    }).then(() => {
      loadData()
    })
  })
}
const addOrUpdate = ref<boolean>(false);
const addOrUpdateFormRef = ref<FormInstance>()
/**
 * 
 * @param id 新增数据编码
 */
const addDictType = () => {
  addOrUpdate.value = true
}
const backTable = () => {
  addOrUpdate.value = false
  addOrUpdateFormRef.value?.resetFields()
}

//新增/编辑
const dictFormData: DictTypeDTO = reactive({
  dictName: '',
  dictCode: '',
  status: 'ENABLE'
})
const userRules: FormRules = reactive({
  dictName: [{ required: true, message: "字典名称不能为空", trigger: 'blur' }],
  dictCode: [{ required: true, message: "字典类型编码不能为空", trigger: 'blur' }],

})
/**
 * 
 * @param row 工具栏编辑
 */
const handleEdit = async (row: PageDictTypeVO) => {
  await useDetailDictTypeApi(row.id).then(res => {
    Object.assign(dictFormData, res.data);
    addOrUpdate.value = true
  }).catch(_err => {
    addOrUpdate.value = false
  })

}
const submitForm = (formEl: FormInstance | undefined) => {
  if (!formEl) {
    return false
  }
  formEl.validate(async (validate: boolean) => {
    if (validate) {
      if (dictFormData.id) {
        await useUpdateDictTypeApi(dictFormData).then(res => {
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
        await useAddDictTypeApi(dictFormData).then(res => {
          ElNotification({
            title: 'Success',
            message: res.message,
            type: 'success',
          })
          resetForm()
          addOrUpdate.value = false
          loadData()
          //新增后刷新
          dictStore.getDictAllDatasAction()

        }).catch(_err => { })
      }

    }
  })

}
const resetForm = () => {
  addOrUpdateFormRef.value?.resetFields()
  Object.assign(dictFormData, {
    dictName: '',
    dictCode: '',
    status: 'ENABLE',
    id: undefined
  })
}
const handleRefreshCache = async () => {
  await useRefreshCacheApi().then(res => {
    ElNotification({
      title: 'Success',
      message: res.message,
      type: 'success',
    })
    dictStore.getDictAllDatasAction()
  }).catch(_err => { })
}
onMounted(() => {
  loadData()
})
</script>

<style scoped lang="scss">
.pagination-container {
  padding: 10px 0px 0px;
}

:deep(.el-form-item__label) {
  width: 110px !important;
  justify-content: center;
  align-items: center;
}
</style>
