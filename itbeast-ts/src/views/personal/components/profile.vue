<template>
    <el-form :model="profileDTO" ref="profileRef" :rules="profileRules" label-width="100px" label-position="top">
        <el-form-item label="头像" prop="avatar">
            <template #default>
                <!-- 头像 -->
                <Avatar @upload-success="uploadSuccess" :avatar="profileDTO.avatar ?? ''" @remove-image="removeAvatar">
                </Avatar>
            </template>
        </el-form-item>
        <el-row :gutter="40">
            <el-col :span="12">
                <el-form-item label="工号" prop="username" size="large" >
                    <el-input v-model="profileDTO.username" placeholder="请输入用户名" clearable disabled></el-input>
                </el-form-item>
            </el-col>
            <el-col :span="12">
                <el-form-item label="姓名" prop="realName" size="large">
                    <el-input v-model="profileDTO.realName" placeholder="请输入姓名" clearable></el-input>
                </el-form-item>
            </el-col>
        </el-row>

        <el-row :gutter="40">
            <el-col :span="12">
                <el-form-item label="手机号" prop="phone" size="large">
                    <el-input v-model="profileDTO.phone" placeholder="请输入手机号" clearable />
                </el-form-item>
            </el-col>
            <el-col :span="12">
                <el-form-item label="邮箱" prop="email" size="large">
                    <el-input v-model="profileDTO.email" placeholder="请输入邮箱" clearable />
                </el-form-item>
            </el-col>
        </el-row>
        <el-row :gutter="40">
            <el-col :span="12">
                <el-form-item label="性别" prop="gender" size="large">
                    <el-select v-model="profileDTO.gender" placeholder="请选择" clearable style="width: 100%;">
                        <el-option v-for="item in dictStore.getDictData(SystemEnums.DictCodeEnum.SYS_GENDER_TYPE)?.list"
                            :key="item.dictValue" :label="item.dictLabel" :value="item.dictValue" />
                    </el-select>
                </el-form-item>
            </el-col>
            <el-col :span="12">
                <el-form-item label="昵称" prop="nickName" size="large">
                    <el-input v-model="profileDTO.nickName" placeholder="请输入姓名" clearable></el-input>
                </el-form-item>
            </el-col>

        </el-row>
        <el-row>
            <el-col :span="3">
                <el-form-item size="large">
                    <el-button type="primary" @click="submit(profileRef)" style="width: 100%;">保存</el-button>
                </el-form-item>
            </el-col>
        </el-row>

    </el-form>
</template>

<script setup lang="ts">

import { ElNotification, type FormInstance, type FormRules } from 'element-plus';
import { reactive, ref, toRefs } from 'vue';
import type { ProfileDTO, ProfileVO } from '@/api/personal/types';
import { useUpdateProfileApi } from '@/api/personal';
import { useDictStore } from '@/store/dict-store';
import SystemEnums from '@/common/constants/SystemEnums';
import Avatar from '@/common/components/Avatar.vue';
import { useUserStore } from '@/store/user-store';
const dictStore = useDictStore()
const userStore=useUserStore()
const props = defineProps<{
    profile: ProfileVO
}>()
const profile = toRefs(props.profile)

const profileDTO: ProfileDTO = reactive({
    nickName: profile.nickName,
    gender: profile.gender,
    phone: profile.phone,
    email: profile.email,
    avatar: profile.avatar,
    username: profile.username,
    realName: profile.realName
})
/**
 * 表单引用
 */
const profileRef = ref<FormInstance>()
/**
 * 表单校验
 */
const profileRules: FormRules = reactive({
    username: [
        {
            required: true, message: "昵称称长度为1-20", min: 1, max: 20, trigger: 'blur'
        }],
    nickName: [
        {
            required: true, message: "昵称称长度为1-20", min: 1, max: 20, trigger: 'blur'
        }],

    gender: [{ required: true, message: "性别不能为空", trigger: 'blur' }]

})
/**
 * 
 * @param formEl 确认修改按钮事件
 */
const submit = (formEl: FormInstance | undefined) => {
    if (!formEl) {
        return false
    }
    formEl.validate(async (validate: boolean) => {
        if (validate) {

            await useUpdateProfileApi(profileDTO).then(res => {
                ElNotification({
                    title: 'Success',
                    message: res.message,
                    type: 'success',
                })
                userStore.loginVo.avatar = profileDTO.avatar??''
                userStore.loginVo.username=profileDTO.username??''
                userStore.loginVo.gender=profileDTO.gender??''
                userStore.loginVo.nickName=profileDTO.username??''
                userStore.loginVo.phone=profileDTO.phone??''
                userStore.loginVo.email=profileDTO.email??''

            }).catch(_err => { })


        }
    })
}
/**
 * 头像上传成功回调
 */
const uploadSuccess = (avatar: string) => {
    profileDTO.avatar = avatar

}
/**
 * 移除头像
 */
const removeAvatar = () => {
    profileDTO.avatar = ''
}
</script>

<style scoped lang="scss"></style>
