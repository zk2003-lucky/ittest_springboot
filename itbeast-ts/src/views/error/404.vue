<template>
    <el-result icon="warning" title="404" sub-title="肥肠抱歉，你访问的页面走丢了~">
      <template #extra>
        <el-button type="primary" @click="$router.push('/')">返回上一页</el-button>
      </template>
    </el-result>
  </template>
  
  <script setup lang="ts">
    import { ElResult } from 'element-plus';
  
  
  </script>
  
  <style scoped></style>