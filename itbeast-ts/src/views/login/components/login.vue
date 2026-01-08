<template>

    <el-form class="login-form-container" :class="{ 'sign-up-form': props.signUp }" ref="loginRef" :model="loginDto"
        :rules="loginRules">

        <h1 class="login-title">登录</h1>
        <el-form-item prop="account">
            <el-input placeholder="请输入工号/手机号/邮箱" :prefix-icon="User" v-model="loginDto.account" size="large"
                clearable></el-input>
        </el-form-item>
        <el-form-item prop="password">
            <el-input show-password placeholder="请输入密码" :prefix-icon="Lock" v-model="loginDto.password" size="large"
                clearable></el-input>
        </el-form-item>
        <el-form-item class="captcha" prop="captcha">
            <div class="captcha-input">
                <captcha ref="captchaModal"></captcha>
            </div>
        </el-form-item>
        <el-form-item>
            <ElButton type="primary" class="login-btn" size="large" @click="submit(loginRef)">
                登录</ElButton>
        </el-form-item>


    </el-form>

</template>

<script setup lang="ts">
import { useAccountLoginApi } from '@/api/auth';
import type { AccountLoginDTO } from '@/api/auth/types';
import { useUserStore } from '@/store/user-store';
import { Lock, User } from '@element-plus/icons-vue';
import { type FormInstance, type FormRules } from 'element-plus';
import { reactive, ref } from 'vue';
import Captcha from '@/common/components/Captcha.vue'
import ToolUtils from '@/utils/ToolUtils';
import Swal from 'sweetalert2';
import JSEncrypt from 'jsencrypt';
const entry = new JSEncrypt()
entry.setPublicKey(import.meta.env.VITE_PUBLIC_KEY)

const props = defineProps<{
    signUp: boolean
}>()
const userStore = useUserStore()
const emit = defineEmits(['success'])
const loginDto = reactive<AccountLoginDTO>({
    account: '',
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
            loginDto.captcha = captchaModal.value?.captchaFom.captcha ?? ''
            loginDto.captchaToken = captchaModal.value?.captchaFom.captchaToken ?? ''
            callback()
        }
        callback(new Error(''))
    })
}
/**
 * 校验密码方法
 * @param rule 
 * @param value 
 * @param callback 
 */
const validatePasword = (_rule: any, value: any, callback: any) => {
    if (ToolUtils.validatePassword(value)) {
        callback()
    }
    callback(new Error("以字母开头，长度在6~18之间，只能包含字母、数字和下划线"))
}

const loginRef = ref<FormInstance>()
const loginRules: FormRules = reactive({
    account: [{ required: true, message: "账号不能为空", trigger: 'blur' }],
    password: [{ required: true, message: "密码不能为空", trigger: 'blur' }, { validator: validatePasword, trigger: 'blur' }],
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
            loginDto.password=entry.encrypt(loginDto.password) as string
            await useAccountLoginApi(loginDto).then((res) => {
                
                Swal.fire({
                    title: '登录成功',
                    text: "正在进入系统.....",
                    icon: 'success',
                    showConfirmButton: false,
                    timer: 1500
                }).then(() => {
                    userStore.saveLoginVo(res.data)
                    emit('success')
                })
           
            }).catch((_error) => {
                loginDto.password=''
                captchaModal.value?.getCaptcha()
                captchaModal.value?.resetCaptchaForm()
            })

        }
    })
}


</script>

<style scoped lang="scss">
.login-form-container {
    grid-column: 1;
    grid-row: 1;
    opacity: 1;
    transition: 1s ease-in-out;
    transition-delay: 0.5s;
    /* 上下 | 左右 */
    padding: 1% 25%;
    z-index: 1;

    .login-title {
        text-align: center;
        color: #444;
    }

    .login-btn {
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
    opacity: 0;
    transition: 1s ease-in-out;
    z-index: 0;
}
</style>
