<template>
    <ElInput placeholder="点击选择图标" @click="visible = !visible" v-model="inputValue" readonly size="large">
        <template #prepend v-if="inputValue !== '' && inputValue!== undefined ">
            <ElIcon>
                <component :is="inputValue"></component>
            </ElIcon>
    
        </template>
        <template #append v-if="inputValue !== '' && inputValue!== undefined ">
            <el-button :icon="Icons.CircleCloseFilled" @click="cleanSelectIcon" />
        </template>
    </ElInput>
    <el-dialog title="选择图标" width="40%" v-model="visible" align-center>
        <el-scrollbar height="400px">
            <ul>
                <li v-for="(name, index) in icons" :key="index" :index="index" @click="selectSvg(name)">
                    <el-tooltip :content="name" placement="bottom" >
                        <ElIcon>
                            <component :is="name"></component>
                        </ElIcon>
                    </el-tooltip>
                </li>
            </ul>
        </el-scrollbar>

        <template #footer>
            <span class="dialog-footer">
                <el-button @click="visible = false">取 消</el-button>
                <el-button type="primary" @click="visible = false">确 定</el-button>
            </span>
        </template>
    </el-dialog>

</template>

<script setup lang="ts">

import { ref, watch } from 'vue';
import * as Icons from '@element-plus/icons-vue'
const props = defineProps<{
    iconName?: string
}>()
/**
 * elememt plus 自带svg集合
 */
const sources: string[] = Object.keys(Icons)
const icons = ref<string[]>(sources)
const visible = ref<boolean>(false)
const inputValue = ref<string>()

/**
 * 选择svg事件
 */
const selectSvg = (name: string) => {
    inputValue.value = name
    visible.value = false
    emit('selectIcon', name)
}

/**
 * 清空已选svg
 */
const cleanSelectIcon = () => {
    inputValue.value = ''
    emit('cleanSelectIcon')
}
const emit = defineEmits(['selectIcon', 'cleanSelectIcon'])
defineExpose({
    cleanSelectIcon
})
watch(() => props.iconName, () => {
    inputValue.value = props.iconName
})
</script>

<style scoped lang="scss">
ul {
    display: grid;
    grid-template-columns: repeat(10, 1fr);
    border-top: 1px solid #eaebf1;
    border-left: 1px solid #eaebf1;
    padding-inline-start: 0px !important;

    li {
        box-sizing: border-box;
        display: flex;
        flex-direction: column;
        justify-content: center;
        aspect-ratio: 1 / 1;
        text-align: center;
        border-right: 1px solid #eaebf1;
        border-bottom: 1px solid #eaebf1;
        align-items: center;
    
        i {
            font-size: 23px;
            
        }
    }
}
</style>
