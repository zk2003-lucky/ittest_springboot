<template>
    <div class="personal-container">
        <ElAvatar :src="avatar">
            {{ userStore.loginVo.username }}
        </ElAvatar>
        <ElText style="margin-left: 10px; width: auto;">{{ userStore.loginVo.username }}</ElText>

        <el-dropdown placement="bottom-end">
            <el-icon>
                <ArrowDown />
            </el-icon>
            <template #dropdown>
                <el-dropdown-menu>
                    <el-dropdown-item @click="$router.push('/personal/profile')">个人中心</el-dropdown-item>
                    <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
                </el-dropdown-menu>
            </template>
        </el-dropdown>
    </div>
</template>

<script setup lang="ts">
import { useLogoutApi } from '@/api/auth';
import { useUserStore } from '@/store/user-store';
import { computed } from 'vue';
import Swal from 'sweetalert2';
const userStore = useUserStore()
const avatar = computed(() => {
    return userStore.loginVo.avatar?`${import.meta.env.VITE_IMAGE_ADDRESS}${userStore.loginVo.avatar}`:userStore.loginVo.avatar
})
/**
 * 登出
 */
const logout = () => {
    Swal.fire({
        title: '确定要退出系统吗？',
        text: "确认后将退出系统",
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#d33',
        cancelButtonText: '取消',
        confirmButtonText: '确定'
    }).then(async (result) => {
        if (result.value) {
            //确认后调用接口删除菜单
        //调用后端接口
        await useLogoutApi({
                'refreshToken': userStore.loginVo.refreshToken
            }).then(_res => {
                //清空登录状态，跳转到登录页
                userStore.logout()
                window.location.reload()
            }).catch(_error => {
                //清空登录状态，跳转到登录页
                userStore.logout()
                window.location.reload()
            })

        }
    })

}
</script>

<style scoped lang="scss">
.personal-container {
    height: 100%;
    display: flex;
    align-items: center;
    padding: 0 15px 0 10px;

    :deep(.el-tooltip__trigger) {
        outline: unset;
    }
    :deep(.el-avatar--circle){
        font-size: 11px;
        border: 1px solid #909399;
    }
    
}
</style>
