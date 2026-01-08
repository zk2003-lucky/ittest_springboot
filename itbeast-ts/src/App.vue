<template>
    <router-view v-show="!settingStore.watermarkSetting"></router-view>
    <el-watermark :font="font" :content="content" v-show="settingStore.watermarkSetting" :gap="[10,10]">
      <router-view></router-view>
    </el-watermark>
  </template>
  
  <script setup lang="ts">
  import { computed, reactive, watch } from 'vue'
  import { useUserStore } from './store/user-store';
  import { useDark } from '@vueuse/core'
import { useSettingStore } from './store/setting-store';
  const settingStore=useSettingStore()
  
  const isDark = useDark()
  
  const userStore=useUserStore()
  const content=computed(()=>{
    return userStore.loginVo?[userStore.loginVo.username]:""
  })
  
  
  const font = reactive({
    fontSize: 16,
    color: 'rgba(0, 0, 0, .15)'
  })
  
  watch(
    isDark,
    () => {
      font.color = isDark.value
        ? 'rgba(255, 255, 255, .15)'
        : 'rgba(0, 0, 0, .15)'
    },
    {
      immediate: true,
    }
  )
  </script>
  
  <style scoped></style>