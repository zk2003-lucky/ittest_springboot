<template>

    <el-dialog :title="dialog.title" v-model="dialog.visible" @close="closeDialog" destroy-on-close appendToBody
        :close-on-click-modal=false width="50%" class="custom-dialog">
        <el-form ref="dialogFormRef" :model="addOrUpdateDTO" label-position="top" class="indicator-form"
            :rules="formRules">
            <el-row>
                <el-col :span="24">
                    <el-form-item label="工号" prop="username" size="large">
                        <el-input v-model="addOrUpdateDTO.username" disabled></el-input>
                    </el-form-item>
                </el-col>
            </el-row>
            <el-row>
                <el-col :span="24">
                    <el-form-item label="姓名" prop="realName" size="large">
                        <el-input v-model="addOrUpdateDTO.realName" disabled></el-input>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row>
                <el-col :span="24">
                    <el-form-item label="部门" prop="deptId" size="large">
                        <el-tree-select v-model="addOrUpdateDTO.deptId" :check-strictly=true placeholder="选择部门"
                            :render-after-expand=true style="width: 100%;" node-key="id" :data="deptOptions"
                            :props="defaultProps" disabled />
                    </el-form-item>
                </el-col>
            </el-row>
            <el-row>

                <el-col :span="24">
                    <el-form-item label="岗位" prop="postId" size="large">
                        <el-select v-model="addOrUpdateDTO.postId" placeholder="请选择" clearable style="width: 100%;"
                            disabled>
                            <el-option v-for="item in postOptions" :key="item.id" :label="item.postName"
                                :value="item.id" />
                        </el-select>
                    </el-form-item>
                </el-col>
            </el-row>
            <el-row :gutter="20">
                <el-col :span="12">
                    <el-form-item prop="perfMonth" label="绩效月份" size="large">
                        <el-date-picker v-model="addOrUpdateDTO.perfMonth" type="month" placeholder="请选择"
                            value-format="YYYY-MM" style="width: 100%;" :disabled="perfMonthTag" @change="handleSelectChange">
                            <template #default="cell">
                                <div class="el-date-table-cell" :class="{ current: cell.isCurrent }">
                                    <span class="el-date-table-cell__text">{{ cell.text + 1 }}月</span>
                                </div>
                            </template>
                        </el-date-picker>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="绩效等级" prop="grade" size="large">
                        <el-select v-model="addOrUpdateDTO.grade" placeholder="请选择" clearable style="width: 100%;"
                            :disabled="!editTag">
                            <el-option
                                v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_EVALUATION_GARDE)?.list"
                                :key="item.dictValue" :label="item.dictLabel" :value="item.dictValue" />
                        </el-select>
                    </el-form-item>
                </el-col>
            </el-row>
            <!-- 指标展示区域 -->
            <el-row :gutter="20">
                <el-col v-for="(indicator, index) in perfEvaluationData?.evaluationVOList" :key="index" :span="12"
                    class="indicator-item">
                    <el-form-item :label="indicator.metricName" size="large">
                        <el-select v-model="formData[indicator.metricId]" placeholder="请选择分值"
                            class="full-width" :disabled="!editTag">
                            <el-option v-for="value in getOptions(indicator.targetValue)" :key="value"
                                :label="`${value} 分`" :value="value" />
                        </el-select>
                    </el-form-item>
                </el-col>
            </el-row>

            <!-- 总分展示 -->
            <el-form-item class="total-score">
                <div class="score-display">
                    当前总分：{{ totalScore }}/{{ maxTotalScore }}
                </div>
            </el-form-item>

            <!-- 提交按钮 -->
            <el-form-item size="large">
                <el-button type="primary" @click="handleSubmit(dialogFormRef)" :disabled="!editTag">
                    提交
                </el-button>
                <el-button type="primary" @click="closeDialog">
                    取消
                </el-button>
            </el-form-item>
        </el-form>
    </el-dialog>

</template>

<script setup lang="ts">
import { usePerfMetricCreateOrUpdateApi, usePerfMetricDetailApi, usePerfMetricDetailByIdApi } from '@/api/perf/evaluation';
import type { PerfEvaluationDetailVO, PerfEvaluationDTO } from '@/api/perf/evaluation/types';
import { usePostOptionsApi } from '@/api/perf/project';
import { useDeptTreeOptionsApi } from '@/api/systems/dept';
import type { DeptOptionVO } from '@/api/systems/dept/types';
import type { PostVO } from '@/api/systems/post/types';
import { useDictStore } from '@/store/dict-store';
import { ElNotification, type FormInstance, type FormRules } from 'element-plus';
import { computed, reactive, ref } from 'vue';
import SystemEnums from '@/common/constants/SystemEnums';
const dictStore = useDictStore()

const addOrUpdateDTO: PerfEvaluationDTO = reactive({
    userId: 0,
    deptId: 0,
    postId: 0,
    score: 0,
    perfMonth: '',
    metricList: []

})

/**
 * 新增/编辑成功后回调事件
 */
const emit = defineEmits(['success'])
/**
 * 新增/编辑form表单 dialog配置
 */
const dialog: DialogInfo = reactive({
    visible: false,
    title: "绩效考核"
})
/**
 * 新增/编辑form表单引用
 */
const dialogFormRef = ref<FormInstance>()
/**
 * 关闭新增/编辑dialog
 */
const closeDialog = () => {
    dialog.visible = false
    resetForm()
}
const perfEvaluationData = ref<PerfEvaluationDetailVO>()
const editTag = ref<boolean>(false)
const perfMonthTag=ref<boolean>(false)
const createOpen = async (userId: number, perfMonth: string) => {
    editTag.value=true
    perfMonthTag.value=false
    await usePostOptionsApi().then(res => {
        postOptions.value = res.data
    }).catch(_err => {

    })
    await useDeptTreeOptionsApi(undefined, true).then(res => {
        deptOptions.value = res.data
    }).catch(_err => {

    })

    dialog.visible = true
    await usePerfMetricDetailApi({
        userId: userId,
        perfMonth: perfMonth
    }).then(res => {
        perfEvaluationData.value = res.data
        Object.assign(addOrUpdateDTO, res.data)
        initFormData()
    }).catch(_err => { })
}
const updateOpen = async (evaluationId: number, isEdit: boolean) => {
    editTag.value = isEdit
    perfMonthTag.value=true
    await usePostOptionsApi().then(res => {
        postOptions.value = res.data
    }).catch(_err => {

    })
    await useDeptTreeOptionsApi(undefined, true).then(res => {
        deptOptions.value = res.data
    }).catch(_err => {

    })

    dialog.visible = true
    await usePerfMetricDetailByIdApi(evaluationId).then(res => {
        perfEvaluationData.value = res.data
        Object.assign(addOrUpdateDTO, res.data)
        initFormData()
    }).catch(_err => { })
}
/**
 * 新增/编辑表单校验
 */
const formRules: FormRules = reactive({
    perfMonth: [{ required: true, message: "请选择绩效月份", trigger: 'blur' }],
    garde: [{ required: true, message: "请选择绩效等级", trigger: 'blur' }],
})
let formData = ref<Record<number, number>>({})
const initFormData = () => {
    formData.value = perfEvaluationData.value?.evaluationVOList.reduce((acc, metric) => {
        acc[metric.metricId] = metric.score;
        return acc;
    }, {} as Record<number, number>) ?? {};
}
// 生成选项数组
const getOptions = (targetValue: number) => {
    return Array.from({ length: targetValue }, (_, i) => i + 1)
}
// 计算总分
const totalScore = computed(() => {
    return Object.values(formData.value).length === 0 ? 0 : Object.values(formData.value).reduce((sum, value) => sum + (value || 0), 0)
})

// 计算最大可能总分
const maxTotalScore = computed(() => {
    return perfEvaluationData.value?.evaluationVOList.reduce((sum, i) => sum + i.targetValue, 0)
})
// 提交处理
const handleSubmit = async (formEl: FormInstance | undefined) => {

    if (!formEl) return
    await formEl.validate(async (valid, fields) => {
        if (valid) {

            // 将 formData 整合到 addOrUpdateDTO
            addOrUpdateDTO.metricList = perfEvaluationData.value?.evaluationVOList.map(item => ({
                metricId: item.metricId,
                score: formData.value[item.metricId]
            })) ?? [];
            addOrUpdateDTO.score = totalScore.value
            await usePerfMetricCreateOrUpdateApi(addOrUpdateDTO).then(res => {
                ElNotification({
                    title: 'Success',
                    message: res.message,
                    type: 'success',
                })
                closeDialog()
                emit('success')
            }).catch(_err => { })

        } else {
            console.log('error submit!', fields)
        }
    })
}

// 选择变更处理
const handleSelectChange =async (perfMonth:string) => {
    await usePerfMetricDetailApi({
        userId: addOrUpdateDTO.userId,
        perfMonth: perfMonth
    }).then(res => {
        perfEvaluationData.value = res.data
        Object.assign(addOrUpdateDTO, res.data)
        initFormData()
    }).catch(_err => { })
}
const postOptions = ref<PostVO[]>([]);
const deptOptions = ref<DeptOptionVO[]>([]);
const defaultProps = {
    children: 'children',
    label: 'name',

}

const resetForm = () => {
    dialogFormRef.value?.resetFields()
    formData.value = {}
}
defineExpose({
    closeDialog,
    createOpen,
    updateOpen
})
</script>

<style lang="scss">
.custom-dialog {
    .el-dialog__body {
        max-height: 70vh;
        overflow: auto;
    }
}

.indicator-form {
    padding: 20px;
}

.indicator-item {
    margin-bottom: 20px;
}

.full-width {
    width: 100%;
}

.score-display {
    font-size: 18px;
    font-weight: bold;
    color: #409eff;
    text-align: center;
    padding: 20px;
    background: #f5f7fa;
    border-radius: 4px;
}



:deep(.el-form-item__label) {
    font-weight: 500;
    color: #606266;
    padding-bottom: 8px;
}
</style>
