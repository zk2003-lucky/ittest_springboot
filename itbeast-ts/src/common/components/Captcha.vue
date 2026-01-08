<template>
    <ElForm :model="captchaFom" ref="captchaRuleFormRef" :rules="captchaRules">
        <ElFormItem prop="captcha">
            <ElInput v-model="captchaFom.captcha" placeholder="请输入验证码" size="large">
                <template #suffix>
                    <img @click="getCaptcha" :src="captchaVO.captchaImageBase64" alt="加载图文验证码失败">
                </template>
            </ElInput>
        </ElFormItem>
    </ElForm>
</template>

<script setup lang="ts">

import { useGetCaptchaApi } from '@/api/common';
import type { CaptchaVO } from '@/api/common/types';
import type { FormInstance, FormRules } from 'element-plus';
import { onMounted, reactive, ref } from 'vue';

/**
 * 封装图文验证码表达引用类型声明
 */
type CaptchaFom = {
    captchaToken: string,
    captcha: string
}
/**
 * 图文验证码表单绑定变量
 */
const captchaFom: CaptchaFom = reactive({
    captcha: '',
    captchaToken: ''
})
/**
 * 从新加载图文图文验证码事件
 */
const getCaptcha = async () => {
    await useGetCaptchaApi(
        {
            width: 118,
            height: 40
        }
    ).then(res => {
        Object.assign(captchaVO,res.data)
        captchaFom.captchaToken=res.data.captchaToken
    }).catch(_err => { })
}
/**
 * 图文验证码表单引用
 */
const captchaRuleFormRef = ref<FormInstance>()
/**
 * 图文验证码校验规则
 */
const captchaRules = reactive<FormRules<typeof captchaFom>>({
    captcha: [{ required: true, trigger: 'blur', message: '验证码是5位数子字母组合', len: 5 }],

})
/**
 * 获取图文验证码响应VO变量声明
 */
const captchaVO: CaptchaVO = reactive({
    captchaImageBase64: '',
    captchaToken: ''
})
onMounted(() => {
    getCaptcha()
})
/**
 * 重置验证码表单
 * @param formEl 
 */
const resetCaptchaForm = () => {
    captchaFom.captcha=''
}
/**
 * 向外部的组件暴露
 */
defineExpose({
    captchaFom,
    getCaptcha,
    captchaRuleFormRef,
    resetCaptchaForm
})
</script>

<style scoped lang="scss"></style>
