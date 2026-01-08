<template>
    <el-drawer v-model="settingStore.drawerSetting" :with-header="false" size="15%">
        <h1>系统设置</h1>
        <el-form>
            <el-form-item label="主题设置">
                <el-switch ref="switchRef" v-model="isDark" :active-action-icon="Moon" :inactive-action-icon="Sunny"
                    @change="toggleDark(isDark)" style="--el-switch-off-color: #C2C2C2;--el-switch-on-color: #909399;"
                    :before-change="handleBeforeChange" />
            </el-form-item>
            <el-form-item label="水印开关">
                <el-switch v-model="settingStore.watermarkSetting" inline-prompt active-text="开" inactive-text="关" />
            </el-form-item>
            <el-form-item label="幸运红包">
                <el-switch v-model="settingStore.flowerSetting" inline-prompt active-text="开" inactive-text="关" />
            </el-form-item>
        </el-form>
    </el-drawer>
</template>

<script setup lang="ts">
import { useSettingStore } from '@/store/setting-store';
import { useDark, useToggle } from '@vueuse/core';
import { ref } from 'vue';
import { Sunny, Moon } from '@element-plus/icons-vue';

const settingStore = useSettingStore()
const isDark = useDark({
    selector: 'html',
    attribute: "class",
    valueDark: 'dark',
    valueLight: 'light'
})

const toggleDark = useToggle(isDark);

const switchRef = ref()

const handleBeforeChange = () => {
    // 浏览器不支持 View Transitions 时的回退方案：
    if (!document.startViewTransition) {
        return true
    }

    return new Promise<boolean>(resolve => {
        const switchEl = switchRef.value.$el as HTMLElement
        const rect = switchEl.getBoundingClientRect()
        const x = rect.left + rect.width / 2
        const y = rect.top + rect.height / 2
        const radius = Math.hypot(
            Math.max(x, innerWidth - x),
            Math.max(y, innerHeight - y)
        )
        const transition = document.startViewTransition(() => {
            resolve(true)
        })
        transition.ready.then(() => {
            const clipPath = [
                `circle(0px at ${x}px ${y}px)`,
                `circle(${radius}px at ${x}px ${y}px)`
            ]
            document.documentElement.animate(
                {
                    clipPath: isDark.value ? [...clipPath].reverse() : clipPath,
                },
                {
                    duration: 400,
                    easing: 'ease-in',
                    pseudoElement: isDark.value
                        ? "::view-transition-old(root)"
                        : "::view-transition-new(root)",
                }
            )
        })
    })
}
</script>

<style scoped lang="scss"></style>
