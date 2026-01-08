
import type { LoginVO } from "@/api/auth/types"
import { defineStore } from "pinia"
import { ref } from "vue"

export const useUserStore = defineStore("userStoreId", () => {
    const loginVo = ref<LoginVO>({
        username: '',
        avatar: '',
        accessToken: '',
        refreshToken: '',
        id: NaN,
        nickName: "",
        phone: "",
        email: "",
        gender: "",
        realName:""
    })
    /**
     * 保存登录信息方法
     */
    const saveLoginVo = (value: LoginVO) => {
        loginVo.value = value
    }
    /**
    * 退出登录
    */
    const logout = () => {
        loginVo.value = {
            username: '',
            avatar: '',
            accessToken: '',
            refreshToken: '',
            id: NaN,
            nickName: "",
            phone: "",
            email: "",
            gender: "",
            realName:""
        }
    }
    const currentMenuId=ref<number>()
    return {
        loginVo,
        saveLoginVo,
        logout,
        currentMenuId
    }
}, {
    //开启持久化功能
    persist: {
        pick: ['loginVo']
    }
}
)