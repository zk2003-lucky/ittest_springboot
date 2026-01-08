<template>
    <svg aria-hidden="true" :style="`width:${props.size};height:${props.size}`" class="svg-icon">
        <use :href="symbolId" :fill="props.color"/>
    </svg>
</template>

<script setup lang="ts">
import { computed } from 'vue';


interface SvgInfo {
    prefix?: string,
    name: string,
    color?: string,
    hover?: string,
    size?: string
}

const props = withDefaults(defineProps<SvgInfo>(), {
    prefix: 'icon',
    size: '14px',
    color: '#646864'
})

const symbolId = computed(() => `#${props.prefix}-${props.name}`)


</script>
<style lang="scss">
.svg-icon {
    font-size: 18px;
    margin-right: 5px;
    text-align: center;
    vertical-align: middle;
}
</style>