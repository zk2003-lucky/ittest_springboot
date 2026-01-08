
import router from "@/router"
import { useUserStore } from "@/store/user-store"
import axios, { type AxiosResponse, type InternalAxiosRequestConfig } from "axios"
import { ElMessage, ElNotification } from "element-plus"
import { useRefreshTokenApi } from '@/api/auth/index'
import { signatureGenerate } from "./Signature"


const instance = axios.create({
    timeout: 60000,
    headers: { "Content-Type": "application/json" },
    baseURL: import.meta.env.VITE_API_URL
})
/**
 * 
 * @returns 生成随机字符串nonce
 */
const generateNonce = () => {
    return Math.random().toString(36).substring(2, 15) +
        Math.random().toString(36).substring(2, 15);
}

/**
 * 请求拦截器
 */
instance.interceptors.request.use((request: InternalAxiosRequestConfig) => {
    const userStore = useUserStore()
    const timestamp = Date.now();
    const nonce = generateNonce();
    // 获取请求头参数
    const signature = signatureGenerate(request.data,request.params, request.url,timestamp,nonce, userStore.loginVo.accessToken??"123456")
    // 分别将签名、随机字符串、时间戳 至请求头 
    request.headers.Timestamp= timestamp;
    request.headers.Nonce= nonce;
    request.headers.Signature=signature;

    request.headers.Authorization = `${import.meta.env.VITE_TOKEN_PREFIX}${userStore.loginVo.accessToken}`
    return request
}, (error) => {
    ElNotification({
        title: 'Error',
        message: error.message || "系统异常请稍后再试试",
        type: 'error',
    })
    return Promise.reject(error.message);
})
let isRefreshing = false
let requests: ((accessToken: string) => void)[] = []
/**
 * 响应拦截器
 */
instance.interceptors.response.use((response: AxiosResponse) => {
    const userStore = useUserStore()
    if (response.status === 200) {
        if (response.data instanceof Blob) {
            if (response.data.type === 'application/json') {
                /**
                 * 由于fileReader.onload不是Promise函数，所以需要在外层构建一个Promise返回
                 * 这样当分片下载出现token过期时，去刷新token后重试
                 */
                return new Promise((resolve, inject) => {
                    const fileReader = new FileReader()
                    fileReader.readAsText(response.data, 'utf-8')
                    fileReader.onload = function () {
                        let result = JSON.parse(fileReader.result as string);
                        if (result.code === 402) {
                            const config = response.config
                            if (!isRefreshing) {
                                isRefreshing = true
                                //token 过期需要刷新token
                                return useRefreshTokenApi(userStore.loginVo.refreshToken).then(res => {
                                    userStore.loginVo.accessToken = res.data
                                    config.headers.Authorization = `${import.meta.env.VITE_TOKEN_PREFIX}${res.data}`
                                    requests.forEach(cb => cb(res.data))
                                    requests = []
                                    resolve(instance(config))
                                }).catch(_err => {
                                    userStore.logout()
                                    router.push('/login')
                                }).finally(() => {
                                    isRefreshing = false
                                })
                            } else {
                                requests.push((accessToken: string) => {
                                    config.headers.Authorization = `${import.meta.env.VITE_TOKEN_PREFIX}${accessToken}`
                                    resolve(instance(config))
                                })
                            }
                        } else {
                            inject(result.message)
                        }
                    }
                })

            } else {
                return response
            }
        } else {
            if (response.data.code === 200) {
                return response.data
            } else if (response.data.code === 402) {
                return handleError(response)
            } else if (response.data.code === 401) {
                userStore.logout()
                router.push('/login')
            } else {
                ElNotification({
                    title: 'Error',
                    message: response.data.message || "系统异常请稍后再试试",
                    type: 'error',
                })
            }
        }


    }
    return Promise.reject("系统异常请稍后再试试");
}, (error) => {
    if (axios.isCancel(error)) {
        return Promise.reject("cancel");
    }
    ElMessage.error(error.response?.data?.message || "系统异常请稍后再试试")
    return Promise.reject(error.message);
})
const handleError = async (response: AxiosResponse) => {
    const userStore = useUserStore()
    const config = response.config
    if (!isRefreshing) {
        isRefreshing = true
        //token 过期需要刷新token
        try {
            const res = await useRefreshTokenApi(userStore.loginVo.refreshToken)
            userStore.loginVo.accessToken = res.data
            config.headers.Authorization = `${import.meta.env.VITE_TOKEN_PREFIX}${res.data}`
            requests.forEach(cb => cb(res.data))
            requests = []
            try {
                return await instance(config)
            } catch (_err) {
                return Promise.reject(_err);
            }
        } catch (_err) {
            userStore.logout()
            router.push('/login')
        } finally {
            isRefreshing = false
        }
    } else {
        return new Promise((resolve) => {
            requests.push((accessToken: string) => {
                config.headers.Authorization = `${import.meta.env.VITE_TOKEN_PREFIX}${accessToken}`
                resolve(instance(config))
            })
        })
    }


}
export default instance