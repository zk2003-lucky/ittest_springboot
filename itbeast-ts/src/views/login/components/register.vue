<template>
    <el-form class="register-form-container" :class="{ 'sign-up-form': props.signUp }" ref="registerRef"
        :model="accountRegisterDto" :rules="registerRules">
        <h1 class="register-title">注册</h1>
        <el-form-item prop="username">
            <ElInput placeholder="请输入工号" :prefix-icon="User" v-model="accountRegisterDto.username" size="large"
                clearable>
            </ElInput>
        </el-form-item>
        <el-form-item prop="realName">
            <ElInput placeholder="请输入姓名" :prefix-icon="User" v-model="accountRegisterDto.realName" size="large"
                clearable>
            </ElInput>
        </el-form-item>
        <el-form-item prop="password">
            <ElInput placeholder="请输入密码" show-password :prefix-icon="Lock" v-model="accountRegisterDto.password"
                size="large" clearable>
            </ElInput>
        </el-form-item>
        <el-form-item class="captcha" prop="captcha">
            <div class="captcha-input">
                <captcha ref="captchaModal"></captcha>
            </div>
        </el-form-item>
        <el-form-item>
            <ElButton type="primary" class="register-btn" size="large" @click="submit(registerRef)">
                注册</ElButton>
        </el-form-item>
    </el-form>
</template>

<script setup lang="ts">
import { useAccountRegisterApi } from '@/api/auth';
import type { AccountRegisterDTO } from '@/api/auth/types';
import { User, Lock } from '@element-plus/icons-vue';
import {  type FormInstance, type FormRules } from 'element-plus';
import Captcha from '@/common/components/Captcha.vue'
import { reactive, ref } from 'vue';
import Swal from 'sweetalert2';
import JSEncrypt from 'jsencrypt';
const entry = new JSEncrypt()
entry.setPublicKey(import.meta.env.VITE_PUBLIC_KEY)
const props = defineProps<{
    signUp: boolean
}>()
const emit = defineEmits(['success'])
const accountRegisterDto = reactive<AccountRegisterDTO>({
    username: '',
    realName:'',
    password: '',
    captcha: '',
    captchaToken: ''
})
/**
* 获取图文验证码组件引用
*/
const captchaModal = ref<InstanceType<typeof Captcha> | null>(null)
/**
* 校验图文验证码
* @param rule 
* @param value 
* @param callback 
*/
const validateCaptcha = (_rule: any, _value: any, callback: any) => {
    captchaModal.value?.captchaRuleFormRef?.validate((valid) => {
        if (valid) {
            accountRegisterDto.captcha = captchaModal.value?.captchaFom.captcha ?? ''
            accountRegisterDto.captchaToken = captchaModal.value?.captchaFom.captchaToken ?? ''
            callback()
        }
        callback(new Error(''))
    })
}
const registerRef = ref<FormInstance>()
const registerRules: FormRules = reactive({
    username: [{ required: true, message: "账号不能为空", trigger: 'blur' }],
    realName: [{ required: true, message: "姓名不能为空", trigger: 'blur' }],
    password: [{ required: true, message: "密码不能为空", trigger: 'blur' }
        , { required: true, message: "密码是6~20位", min: 6, max: 20, trigger: 'blur' }],
    captcha: [{
        validator: validateCaptcha

        , trigger: 'blur'
    }]
})
const submit = (formEl: FormInstance | undefined) => {
    if (!formEl) {
        return false
    }
    formEl.validate(async (validate: boolean) => {
        if (validate) {
            accountRegisterDto.password=entry.encrypt(accountRegisterDto.password) as string
            await useAccountRegisterApi(accountRegisterDto).then(_res => {
                Swal.fire({
                    title: '注册成功',
                    text: '自动跳转到登录页.....',
                    icon: 'success',
                    showConfirmButton: false,
                    timer: 1500
                }).then(() => {
                    registerRef.value?.resetFields()
                    captchaModal.value?.resetCaptchaForm()
                    emit('success')
                })
    
            }).catch(_error => {
                accountRegisterDto.password=''
                captchaModal.value?.getCaptcha()
                captchaModal.value?.resetCaptchaForm()
            })

        }
    })
}
</script>

<style scoped lang="scss">
.register-form-container {
    grid-row: 1;
    grid-column: 1;
    opacity: 0;
    transition: 1s ease-in-out;
    /* 上下 | 左右 */
    padding: 1% 25%;
    z-index: 0;

    .register-title {
        text-align: center;
        color: #444;
    }

    .register-btn {
        width: 100%;
        font-size: 14px;
    }

    .captcha {
        .captcha-img {
            width: 0;
            flex: 1;
            margin-left: 10px;
        }

        .captcha-input {
            width: 0;
            flex: 2;
        }
    }
}

.sign-up-form {
    opacity: 1;
    transition: 1s ease-in-out;
    transition-delay: 0.5s;
    z-index: 1;
}
</style>
