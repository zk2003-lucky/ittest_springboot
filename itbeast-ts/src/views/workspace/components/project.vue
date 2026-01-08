<template>
    <el-card>
        <template #header>
            <span>项目</span>
        </template>
        <el-row style="margin: 10px;" :gutter="20">
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="https://spring.io/projects/spring-boot" target="_blank">Springboot</el-link>
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="http://projects.spring.io/spring-framework/" target="_blank">Spring Framework</el-link>
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="https://baomidou.com/" target="_blank">MyBatis-Plus</el-link>
                </el-card>
            </el-col>
        </el-row>
        <el-row style="margin: 10px;" :gutter="20">
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="https://redis.io/" target="_blank">Redis</el-link>
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="https://projectlombok.org/" target="_blank">Lombok</el-link>
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="https://www.mysql.com/cn/" target="_blank">Mysql</el-link>
                </el-card>
            </el-col>
        </el-row>
        <el-row style="margin: 10px;" :gutter="20">
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="https://cn.vuejs.org/" target="_blank">Vue</el-link>
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="https://pinia.vuejs.org/zh/" target="_blank">Pinia</el-link>
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="https://element-plus.org/zh-CN/" target="_blank">Element Plus</el-link>
                </el-card>
            </el-col>
        </el-row>
        <el-row style="margin: 10px;" :gutter="20">
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="https://router.vuejs.org/zh/" target="_blank">Vue Router</el-link>
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="https://axios-http.com/zh/" target="_blank">Axios</el-link>
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="hover">
                    <el-link type="primary" :underline="false" href="https://cn.vitejs.dev/" target="_blank">Vite</el-link>
                </el-card>
            </el-col>
        </el-row>
        
    </el-card>
</template>

<script setup lang="ts">

</script>

<style scoped lang="scss"></style>
