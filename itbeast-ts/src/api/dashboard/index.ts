import instance from "@/utils/Request"
import type { PerformanceResponse } from "./types"


export const useGetUserPerformanceAPI=(userId:number,year:number)=>{
    return instance.get<any,IResponse<PerformanceResponse>>(`/admin/dashboard/user/${userId}?year=${year}`)
}