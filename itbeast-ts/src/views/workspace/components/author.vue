<template>
    <el-card>
        <template #header>
            <span>联系我们</span>
        </template>
        <el-row style="margin: 10px;" :gutter="20">
            <el-col :span="12">
                <el-card shadow="hover">
                    <svg-icon name="Bzhan" size="30px" />
                    <el-link type="primary" :underline="false"
                        href="https://space.bilibili.com/486686697/pugv" target="_blank">B站视频</el-link>
                </el-card>
            </el-col>
            <el-col :span="12">
                <el-card shadow="hover">
                    <svg-icon name="yuque" size="30px" />
                    <el-link type="primary" :underline="false"
                        href="https://www.yuque.com/imhaoli" target="_blank">语雀文档</el-link>
                </el-card>
            </el-col>

        </el-row>
        <el-row style="margin: 10px;" :gutter="20">
            <el-col :span="12">
                <el-card shadow="hover">
                    <svg-icon name="weixin" size="30px" />
                    <el-link type="primary" :underline="false" href="https://spring.io/projects/spring-boot">
                          imhaoli168</el-link>
                </el-card>
            </el-col>
            <el-col :span="12">
                <el-card shadow="hover">
                    <svg-icon name="QQ" size="30px" />
                    <el-link type="primary" :underline="false"
                        href="http://projects.spring.io/spring-framework/">2639990486</el-link>
                </el-card>
            </el-col>

        </el-row>


    </el-card>


</template>

<script setup lang="ts">

</script>

<style scoped lang="scss"></style>
