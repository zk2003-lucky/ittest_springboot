import instance from "@/utils/Request"
import type { BizDataVO } from "./types"

export const useBizDataApi=()=>{
    return instance.get<any,IResponse<BizDataVO>>('/admin/workspace/biz/get')
}