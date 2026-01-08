<template>
    <div class="auth-container" :class="{ 'sign-up-container': signUp }">
        <div class="inner-left-container">

            <div>
                <h1 style="color: white;">企业员工评估系统</h1>
                <button class="login-btn" @click="toRegister">去注册</button>
            </div>
            <img src="@/assets/icons/login.svg" class="image">
        </div>
        <div class="inner-right-container">

            <div>
                <h1 style="color: white;"></h1>
                <button class="login-btn" @click="toLogin">去登录</button>
            </div>
            <img src="@/assets/icons/register.svg" class="image">
        </div>
        <div class="inner-sign-up-container">
            <login @success="success" :sign-up="signUp"></login>
            <register @success="registerSuccess" :sign-up="signUp"></register>
        </div>
    </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';
import Login from './components/login.vue';
import Register from './components/register.vue';
import { useRouter } from 'vue-router';
const router = useRouter()

const signUp = ref<boolean>(false)
const toRegister = () => {
    signUp.value = true
}
const toLogin = () => {
    signUp.value = false
}
const success = () => {
    router.push('/')
}
const registerSuccess = () => {
    toLogin()
}
</script>

<style scoped lang="scss">
.auth-container {
    width: 100vw;
    height: 100vh;
    background-color: white;
    overflow: hidden;
    position: relative;
    display: flex;
    flex-direction: row;


    &::before {
        content: "";
        width: 2000px;
        height: 2000px;
        background-color: #67C23A;
        position: absolute;
        border-radius: 50%;
        transform: translateY(-50%);
        right: 48%;
        top: -10%;
        transition: 1.8s ease-in-out;
        z-index: 2;
    }

    .inner-left-container {
        width: 0;
        flex: 1;
        z-index: 2;
        display: flex;
        flex-direction: column;
        justify-content: space-around;
        align-items: flex-end;
        /* 上边|右边|下边|左边 */
        padding: 3rem 10% 2rem 10%;
        pointer-events: all;
        transform: translateX(0px);
        transition: 1s ease-in-out;
        transition-delay: 0.5s;

    }

    .inner-right-container {
        width: 0;
        flex: 1;
        z-index: 2;
        display: flex;
        flex-direction: column;
        justify-content: space-around;
        align-items: flex-start;
        /* 上边|右边|下边|左边 */
        padding: 3rem 10% 2rem 10%;
        pointer-events: none;
        transform: translateX(1200px);
        transition: 1s ease-in-out;
        transition-delay: 0.5s;

    }

    .image {
        width: 100%;
    }

    .inner-sign-up-container {
        width: 50%;
        height: 50%;
        position: absolute;
        right: 0;
        top: 20%;
        transition: 1s ease-in-out;
        transition-delay: 0.5s;
        display: grid;
        grid-template-columns: 1fr;
    }

}

.sign-up-container {
    &::before {
        transform: translate(100%, -50%);
        right: 52%;
        transition: 1.8s ease-in-out;
    }

    .inner-left-container {
        transform: translateX(-1200px);
        transition: 1s ease-in-out;
        transition-delay: 0.5s;
        pointer-events: none;
    }

    .inner-right-container {
        transform: translateX(0px);
        transition: 1s ease-in-out;
        transition-delay: 0.5s;
        pointer-events: all;
    }

    .inner-sign-up-container {
        width: 50%;
        height: 50%;
        top: 20%;
        right: 50%;
        transition: 1s ease-in-out;
        transition-delay: 0.5s;
    }
}

.login-btn {
    width: 160px;
    height: 46px;
    background: transparent;
    border: 2px solid #fff;
    color: #fff;
    box-shadow: none;
    border-radius: 10px;
}
</style>
