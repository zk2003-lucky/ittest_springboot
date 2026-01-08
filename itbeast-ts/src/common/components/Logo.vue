<template>
    <div v-if="props.showTitle" class="logo-view" :class="{'logo-view-direction-column':props.isCloumn}">
        <!-- <ElAvatar :size="props.size" :src="ToolUtils.getAssetsFile(props.image)"></ElAvatar> -->
        <svg-icon :name="props.image" :size="props.size" ></svg-icon>
        <span :class="{'title-view-direction-row':!props.isCloumn}">{{props.title}}</span>
    </div>
    <div v-else class="logo-view logo-title-hide">
        <!-- <ElAvatar :size="props.size" :src="ToolUtils.getAssetsFile(props.image)"></ElAvatar> -->
        <svg-icon :name="props.image" :size="props.size" ></svg-icon>
    </div>
</template>

<script setup lang="ts">


 interface LogoInfo {
    image?: string,
    title?: string,
    size?: string,
    showTitle?: boolean,
    isCloumn?: boolean
}

const props = withDefaults(defineProps<LogoInfo>(), {
    title: 'IT-BEAST',
    size: '40px',
    image: 'logo',
    showTitle: true,
    isCloumn: false
})
</script>

<style scoped lang="scss">
.logo-view {
    width: auto;
    height: 50px;
    line-height: 50px;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 14px;
}

.logo-title-hide {
    width: 100% !important;
}

.title-view-direction-row {
    margin-left: 12px;
}

.logo-view-direction-column {
    height: 100px !important;
    flex-direction: column;
}
</style>
