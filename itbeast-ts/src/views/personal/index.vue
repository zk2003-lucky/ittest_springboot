<template>
    <div class="personal-container">
        <div class="personal-container-left">
            <el-card shadow="never">
                <template #header>
                    <span>个人信息</span>
                </template>
                <div>
                    <div class="container">
                        <svg-icon name="user" size="25px"></svg-icon>
                        <span class="span-left">用户名</span>
                        <el-text type="primary" class="span-right">{{ profile.username }}</el-text>
                    </div>
                    <div class="container">
                        <svg-icon name="user" size="25px"></svg-icon>
                        <span class="span-left">用户姓名</span>
                        <el-text type="primary" class="span-right">{{ profile.realName }}</el-text>
                    </div>
                    <div class="container">
                        <svg-icon name="user" size="25px"></svg-icon>
                        <span class="span-left">用户昵称</span>
                        <el-text type="primary" class="span-right">{{ profile.nickName }}</el-text>
                    </div>
                    <div class="container">
                        <svg-icon name="phone" size="25px"></svg-icon>
                        <span class="span-left">手机号码</span>
                        <el-text type="primary" class="span-right">{{
                            ToolUtils.desensitizePhone(profile.phone ?? '') }}</el-text>
                    </div>
                    <div class="container">
                        <svg-icon name="email" size="25px"></svg-icon>
                        <span class="span-left">用户邮箱</span>
                        <el-text type="primary" class="span-right">{{
                            ToolUtils.desensitizeEmail(profile.email ?? '') }}</el-text>
                    </div>

                    <div class="container">
                        <svg-icon name="peoples" size="25px"></svg-icon>
                        <span class="span-left">所属角色</span>
                        <el-text type="primary" class="span-right">{{ profile.roleName }}</el-text>
                    </div>
                    <div class="container">
                        <svg-icon name="peoples" size="25px"></svg-icon>
                        <span class="span-left">所属部门</span>
                        <el-text type="primary" class="span-right">{{ profile.deptName }}</el-text>
                    </div>
                    <div class="container">
                        <svg-icon name="peoples" size="25px"></svg-icon>
                        <span class="span-left">所属部门</span>
                        <el-text type="primary" class="span-right">{{ profile.deptName }}</el-text>
                    </div>
                    <div class="container">
                        <svg-icon name="date" size="25px"></svg-icon>
                        <span class="span-left">创建日期</span>
                        <el-text type="primary" class="span-right">{{ profile.gmtCreate }}</el-text>
                    </div>
                    
                </div>
            </el-card>
        </div>
        <div class="personal-container-right">
            <el-card shadow="never">
                <template #header>
                    <span>基本资料</span>
                </template>
                <profile :profile="profile"></profile>
            </el-card>
            <el-card shadow="never" style="margin-top: 20px">
                <template #header>
                    <span>更改密码</span>
                </template>
                <update-pwd></update-pwd>
            </el-card>
        </div>
    </div>

</template>

<script setup lang="ts">


import type { ProfileVO } from '@/api/personal/types';
import Profile from './components/profile.vue'
import UpdatePwd from './components/pwd.vue'
import ToolUtils from '@/utils/ToolUtils';
import { onMounted, reactive } from 'vue';
import { useGetProfileApi } from '@/api/personal';
const profile = reactive<ProfileVO>({
    id: 0,
    username: '',
    nickName: '',
    avatar: '',
    phone: '',
    email: '',
    roleName: '',
    deptName: '',
    gender: '0',
    loginIp: '',
    loginLocation: '',
    loginLastTime: '',
    gmtCreate: '',
    realName:'',
})

const loadData = async () => {
    await useGetProfileApi().then(res => {
        Object.assign(profile, res.data)
    }).catch(_err => { })
}
onMounted(() => {
    loadData()
})
</script>

<style scoped lang="scss">
.personal-container {
    display: flex;
    background-color: $theme-main-bg-color !important;

    .personal-container-left {
        width: 600px;
        .container {
            display: flex;
            height: 60px;
            text-align: center;
            align-items: center;
            width: 100%;
            border-bottom: 1px solid var(--el-border-color);

            .el-icon:hover {
                color: $theme-hover-color;
            }

            .el-text:hover {
                color: #646864;
            }

            .span-left {
                text-align: left;
                line-height: 60px;
                padding-left: 20px;
        
                font-size: 14px;
                width: 10rem;

            }

            .span-right {
                padding-right: 10px;
                font-size: 14px;
                width: 0;
                text-align: right;
                flex: 1;
            }


        }
    }

    .personal-container-right {
        width: 0;
        flex: 1;
        margin-left: 10px;
      

        .personal-container-form-tabs-container {
            width: 60%;
            margin-top: 30px;

            .personal-container-form-tabs-label {
                display: flex;
                align-items: center;
                justify-content: center;
                font-size: 18px;

                span {
                    margin-left: 4px;
                }
            }

            :deep(.el-tabs__nav) {
                width: 100%;
            }

            :deep(.el-tabs__item) {
                flex: 1;
            }


        }

 
    }
}
</style>
