<template>
  <el-card>
    <template #header>
      <el-form :inline="true" :model="pageDTO" ref="pageFormRef" v-show="!addOrUpdate" v-permission="'perf:project:query'">
        <el-form-item prop="name" label="绩效项目名称">
          <el-input v-model="pageDTO.name" placeholder="请输入绩效项目名称" clearable>
          </el-input>
        </el-form-item>

        <el-form-item>
          <el-button type="success" :icon="Search" @click="handleQuery" plain>搜索</el-button>
          <el-button type="info" :icon="Refresh" @click="handleRest(pageFormRef)" plain>重置</el-button>
        </el-form-item>
      </el-form>
      <div>
        <el-row v-show="!addOrUpdate">
          <el-button type="primary" :icon="Plus" @click="addPerfProject()" plain v-permission="'perf:project:add'">新增</el-button>

          <el-button type="danger" plain :icon="Delete" @click="handleMultipleDelete" v-permission="'perf:project:remove'">
            删除 {{ projectIds.length > 0 ? projectIds.length + ' 项' : '' }}
          </el-button>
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
      <el-table-column prop="name" label="绩效项目名称" align="center" min-width="220" />
      <el-table-column prop="deptName" label="部门名称" align="center" width="150" />
      <el-table-column prop="postName" label="岗位名称" align="center" width="150" />
      <el-table-column prop="remark" label="备注" align="center" :show-overflow-tooltip="true" min-width="220" />
      <el-table-column prop="gmtCreate" label="创建时间" align="center" width="180" />
      <el-table-column prop="gmtModified" label="更新时间" align="center" width="180" />
      <el-table-column fixed="right" align="center" label="操作" width="220">
        <template #default="scope">
          <el-button circle :icon="Edit" @click="handleEdit(scope.row)" v-permission="'perf:project:update'">
          </el-button>
          <el-button circle :icon="List" @click="handlelist(scope.row)" v-permission="'perf:project:update'">
          </el-button>
          <el-button circle :icon="Delete" @click="handleDelete(scope.row.id)" v-permission="'perf:project:remove'">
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
        <el-form ref="addOrUpdateFormRef" :model="addOrUpdateDTO" :rules="userRules">
          <el-row>
            <el-col :span="10">
              <el-form-item label="绩效项目名称" prop="name" size="large">
                <el-input v-model="addOrUpdateDTO.name" placeholder="请输入绩效项目名称" clearable />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="10">
              <el-form-item label="部门" prop="deptId" size="large">
                <el-tree-select v-model="addOrUpdateDTO.deptId" :check-strictly=true placeholder="选择部门"
                  :render-after-expand=true style="width: 100%;" node-key="id" :data="deptOptions"
                  :props="defaultProps" />
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>

            <el-col :span="10">
              <el-form-item label="岗位" prop="postId" size="large">
                <el-select v-model="addOrUpdateDTO.postId" placeholder="请选择" clearable style="width: 100%;">
                  <el-option v-for="item in postOptions" :key="item.id" :label="item.postName" :value="item.id" />
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="10">
              <el-form-item label="备注" prop="remark" size="large">
                <el-input v-model="addOrUpdateDTO.remark" maxlength="128" placeholder="请输入备注信息" show-word-limit
                  type="textarea" clearable />
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
      </el-tab-pane>
    </el-tabs>
    <metric-list :project-id="projectId" :project-name="projectName" :visible="ditcDataVisable" @close="closeDictDataList"></metric-list>
  </el-card>

</template>

<script setup lang="ts">

import { onMounted, reactive, ref } from 'vue';
import { Search, Refresh, Edit, Delete, Plus, List } from '@element-plus/icons-vue'
import { ElMessage, ElNotification, type FormInstance, type FormRules } from 'element-plus';
import MetricList from './components/metric-list.vue'
const dictStore = useDictStore()
import Swal from 'sweetalert2';
import { useDictStore } from '@/store/dict-store';
import type { PagePerfProjectDTO, PerfProjectDTO, PerfProjectVO } from '@/api/perf/project/types';
import { useAddPerfProjectApi, useDeletedPerfProjectsApi, useDetailPerfProjectApi, usePagePerfProjectListApi, usePostOptionsApi, useUpdatePerfProjectApi } from '@/api/perf/project';
import type { DeptOptionVO } from '@/api/systems/dept/types';
import { useDeptTreeOptionsApi } from '@/api/systems/dept';
import type { PostVO } from '@/api/systems/post/types';
//自定义组件名称用于组件keep-alive缓存和菜单名称对应
defineOptions({
  name: "绩效项目管理"
})

/**
 * 数据字典分页查询查询表单引用
 */
const pageFormRef = ref<FormInstance>()
/**
 * 分页请求DTO
 */
const pageDTO: PagePerfProjectDTO = reactive({
  size: 10,
  current: 1
})
/**
 * 列表选中数据数据编码集合
 */
const projectIds = ref<number[]>([])
const handleSelectionChange = (row: PerfProjectVO[]) => {
  projectIds.value = row.map(PerfProject => {
    return PerfProject.id
  })
}
/**
 * 分页列表响应数据
 */
const pageTableData: Page<PerfProjectVO> = reactive({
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

  await usePagePerfProjectListApi(pageDTO).then(res => {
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
}
/**
 * 批量删除
 */
const handleMultipleDelete = () => {
  if (projectIds.value.length === 0) {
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
      openDeleteDialog(projectIds.value)

    }
  })

}


/**
 * 
 * @param projectId 工具栏删除
 */
const handleDelete = (projectId: number) => {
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
      openDeleteDialog([projectId])

    }
  })

}
const ditcDataVisable = ref<boolean>(false)
const projectId = ref(0)
const projectName=ref('')
/**
 * 
 * @param row 工具栏列表事件
 */
const handlelist = (row: PerfProjectVO) => {
  ditcDataVisable.value = true
  projectId.value = row.id
  projectName.value=row.name
}
/**
 * 关闭数据字典标签列表事件
 */
const closeDictDataList = () => {
  ditcDataVisable.value = false
  projectId.value = 0
}
/**
 * 
 * @param dictCodes 删除
 */
const openDeleteDialog = async (projectIds: number[]) => {
  await useDeletedPerfProjectsApi(projectIds).then(_res => {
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
const addPerfProject = async () => {
  await usePostOptionsApi().then(res => {
    addOrUpdate.value = true
    postOptions.value = res.data
  }).catch(_err => {
    addOrUpdate.value = false
  })
  await useDeptTreeOptionsApi(undefined, true).then(res => {
    addOrUpdate.value = true
    deptOptions.value = res.data
  }).catch(_err => {
    addOrUpdate.value = false
  })

}
const backTable = () => {
  addOrUpdate.value = false
  addOrUpdateFormRef.value?.resetFields()
}

//新增/编辑
const addOrUpdateDTO: PerfProjectDTO = reactive({
  name: '',
  status: 'ENABLE'
})
const userRules: FormRules = reactive({
  name: [{ required: true, message: "绩效项目名称不能为空", trigger: 'blur' }],
  deptId: [{ required: true, message: "请选择部门", trigger: 'blur' }],
  postId: [{ required: true, message: "请选择岗位", trigger: 'blur' }],

})
/**
 * 
 * @param row 工具栏编辑
 */
const handleEdit = async (row: PerfProjectVO) => {
  await usePostOptionsApi().then(res => {
    addOrUpdate.value = true
    postOptions.value = res.data
  }).catch(_err => {
    addOrUpdate.value = false
  })
  await useDeptTreeOptionsApi(undefined, true).then(res => {
    deptOptions.value = res.data
  }).catch(_err => {

  })
  await useDetailPerfProjectApi(row.id).then(res => {
    Object.assign(addOrUpdateDTO, res.data);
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
      if (addOrUpdateDTO.id) {
        await useUpdatePerfProjectApi(addOrUpdateDTO).then(res => {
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
        await useAddPerfProjectApi(addOrUpdateDTO).then(res => {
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
  Object.assign(addOrUpdateDTO, {
    name: '',
    postId: 0,
    deptId: 0,
    status: 'ENABLE'
  })
}
const postOptions = ref<PostVO[]>([]);
const deptOptions = ref<DeptOptionVO[]>([]);
const defaultProps = {
  children: 'children',
  label: 'name',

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
