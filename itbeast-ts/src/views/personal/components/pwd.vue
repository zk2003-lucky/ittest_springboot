<template>

    <ElForm ref="updatePwdRef" :rules="updatePwdRules" :model="updatePwdForm" label-width="100px" label-position="top">
        <ElFormItem prop="oldPwd" label="原密码" size="large">
            <ElInput placeholder="请输入原密码" v-model="updatePwdForm.oldPwd" show-password :prefix-icon="Lock" size="large" clearable>
            </ElInput>
        </ElFormItem>
        <ElFormItem prop="newPwd" label="新密码" size="large">
            <ElInput placeholder="请输入新密码" show-password :prefix-icon="Lock" v-model="updatePwdForm.newPwd" size="large" clearable>
            </ElInput>
        </ElFormItem>
        <ElFormItem prop="rePwd" label="确认密码" size="large">
            <ElInput placeholder="请输入确认密码" show-password :prefix-icon="Lock" v-model="updatePwdForm.rePwd" size="large" clearable>
            </ElInput>
        </ElFormItem>

        <el-row>
            <el-col :span="3">
                <el-form-item size="large">

                    <ElButton type="primary" style="width: 100%;" @click="submit(updatePwdRef)">确定</ElButton>
                </el-form-item>
            </el-col>
        </el-row>
    </ElForm>
</template>

<script setup lang="ts">

import ToolUtils from '@/utils/ToolUtils';
import { ElNotification, type FormInstance, type FormRules } from 'element-plus';
import { reactive, ref } from 'vue';
import { Lock } from '@element-plus/icons-vue';
import { useUserStore } from '@/store/user-store';
import type { UpdatePasswordDTO } from '@/api/personal/types';
import { useUpdatePasswordApi } from '@/api/personal';
import JSEncrypt from 'jsencrypt';
const userStore = useUserStore()
const entry = new JSEncrypt()
entry.setPublicKey(import.meta.env.VITE_PUBLIC_KEY)

/**
 * 更新密码请求DTO
 */
const updatePwdForm: UpdatePasswordDTO = reactive({
    oldPwd: "",
    newPwd: "",
    rePwd: ""
})
/**
 * 更新密码表单引用
 */
const updatePwdRef = ref<FormInstance>()
/**
* 根据账号更新重置密码表单校验
*/
const updatePwdRules: FormRules = reactive({
    oldPwd: [
        {
            required: true, validator(_rule, value, callback, _source, _options) {
                if (!ToolUtils.validatePassword(value)) {
                    callback(new Error("以字母开头，长度在6~18之间，只能包含字母、数字和下划线"))
                }
                callback()
            }, trigger: 'blur'
        }],
    newPwd: [
        {
            required: true, validator(_rule, value, callback, _source, _options) {
                if (!ToolUtils.validatePassword(value)) {
                    callback(new Error("以字母开头，长度在6~18之间，只能包含字母、数字和下划线"))
                }
                callback()
            }, trigger: 'blur'
        }],
    rePwd: [{
        required: true, message: "确认密码不能为空", trigger: 'blur'
    },
    {
        required: true, validator(_rule, value, callback, _source, _options) {
            if (value !== updatePwdForm.newPwd) {
                callback(new Error("密码输入密码不一致"))
            }
            callback()
        }, trigger: 'blur'
    }]
})

/**
* 
* @param formEl 确认按钮事件
*/
const submit = (formEl: FormInstance | undefined) => {
    if (!formEl) {
        return false
    }
    formEl.validate(async (validate: boolean) => {
        if (validate) {
            updatePwdForm.newPwd = entry.encrypt(updatePwdForm.newPwd) as string
            updatePwdForm.oldPwd = entry.encrypt(updatePwdForm.oldPwd) as string
            updatePwdForm.rePwd = entry.encrypt(updatePwdForm.rePwd) as string
            await useUpdatePasswordApi(updatePwdForm).then(res => {
                ElNotification({
                    title: 'Success',
                    message: res.message,
                    type: 'success',
                })
                updatePwdRef.value?.resetFields()
                userStore.logout()
                window.location.reload()
            }).catch(_error => {
                Object.assign(updatePwdForm, {
                    oldPwd: "",
                    newPwd: "",
                    rePwd: ""
                })
            })

        }
    })
}
</script>

<style scoped lang="scss"></style>
