<template>

    <div style=" width: 100%; ">
        <Header></Header>
        <div class="workspace-container">
            <el-row :gutter="20">
                <el-col :span="14">
    
                     <PerformanceBarChart></PerformanceBarChart>
                    <project style="margin-top: 10px;"></project>
                </el-col>
                <el-col :span="10">
                    <Notice></Notice>
                </el-col>
            </el-row>
        </div>
    </div>
    
    </template>
    
    <script setup lang="ts">
    import Header from './components/header.vue';
    import Project from './components/project.vue';
    import Notice from './components/notice.vue';
 
    import PerformanceBarChart from './components/BarChart.vue'
    </script>
    
    <style scoped lang="scss">
    .workspace-container {
        border-radius: calc(var(--radius) + 4px);
        margin: 10px 10px;
    
    }
    </style>
    