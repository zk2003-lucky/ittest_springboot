<template>
  <el-result icon="warning" title="403" sub-title="抱歉，你无权访问该页面">
    <template #extra>
      <el-button type="primary" @click="$router.push('/')">返回上一页</el-button>
    </template>
  </el-result>
</template>

<script setup lang="ts">
  import { ElResult } from 'element-plus';


</script>

<style scoped></style>