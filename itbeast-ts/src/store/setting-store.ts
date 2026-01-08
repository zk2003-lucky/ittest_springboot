import { defineStore } from "pinia";
import { ref } from "vue";

export const useSettingStore = defineStore('settingStoreId', () => {

    const drawerSetting = ref<boolean>(false)
    const watermarkSetting=ref<boolean>(false)
    const flowerSetting=ref<boolean>(false)
    return {
        drawerSetting,
        watermarkSetting,
        flowerSetting
    }
},{
    persist:{
        pick: ['watermarkSetting']
    }
})