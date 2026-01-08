<template>
    <!-- 头像和昵称部分 -->
    <div class="avatar-container">
        <el-image :src="imageUrl" :style="`width:${props.size};height:${props.size}`"/>
        <div class="action-buttons" v-show="imageUrl">
            <el-icon class="action-icon" @click="handlePreview">
                <ZoomIn />
            </el-icon>
            <el-icon class="action-icon" @click="handleDelete">
                <Delete />
            </el-icon>
        </div>
        <el-button type="info" class="camera-btn" circle :icon="Camera" size="small" @click="triggerFileUpload" />
        <input ref="fileInput" type="file" style="display: none" @change="handleFileChange" single
            accept="image/gif,image/png, image/jpeg" />
    </div>
    <el-dialog v-model="dialogVisible">
        <img style="width: 100%; height: 100%;" :src="imageUrl" alt="Preview Image" />
    </el-dialog>
</template>

<script lang="ts" setup>
import { ref, watch } from 'vue'
import {ElNotification} from 'element-plus'
import { Camera, Delete, ZoomIn } from '@element-plus/icons-vue'
import { useUploadImageApi } from '@/api/common';
const emit = defineEmits(['uploadSuccess', 'removeImage'])
const props = defineProps<{
    avatar: string;
    size: string;
}>()
const fileInput = ref<HTMLInputElement | null>(null);
const triggerFileUpload = () => {
    fileInput.value?.click();
};
const handleFileChange = async (event: Event) => {
    const target = event.target as HTMLInputElement;
    const file = target.files ? target.files[0] : null;
    if (file) {
        // 调用文件上传API
        const formData = new FormData();
        formData.append('file', file);
        await useUploadImageApi(formData).then(res => {
            ElNotification({
                title: 'Success',
                message: res.message,
                type: 'success',
            })
            imageUrl.value = `${import.meta.env.VITE_IMAGE_ADDRESS}${res.data}`
            emit('uploadSuccess', res.data)
            target.value = ''
        }).catch(_error => { 
            target.value = ''
        })

    }
}

const dialogVisible=ref<boolean>(false)


const handleDelete = () => {
    imageUrl.value = ''
    emit('removeImage')
}
const handlePreview = () => { 
    dialogVisible.value = true
}
const imageUrl = ref<string>('')
watch(() => props.avatar, () => {
    imageUrl.value = props.avatar ? `${import.meta.env.VITE_IMAGE_ADDRESS}${props.avatar}` : ''

})

</script>

<style scoped lang="scss">
.avatar-container {

    position: relative;
    display: flex;
    align-items: center;
    justify-content: center;

    &:hover .action-buttons {
        opacity: 1;
    }

    .camera-btn {
        position: absolute;
        bottom: 0px;
        right: 0px;

    }

    .action-buttons {
        position: absolute;
        top: 50%;
        left: 50%;
        transform: translate(-50%, -50%);
        display: flex;
        gap: 12px;
        opacity: 0;
        transition: opacity 0.3s;
        background: rgba(0, 0, 0, 0.5);
        padding: 8px;
        border-radius: 20px;
    }

    .action-icon {
        color: white;
        cursor: pointer;
        font-size: 24px;
        transition: color 0.2s;

        &:hover {
            color: var(--el-color-primary);
        }
    }
}
</style>