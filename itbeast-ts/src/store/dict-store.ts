import { useGetAllDictTypeApi } from "@/api/basic";
import type { DictOptionVO } from "@/api/basic/types";
import { defineStore } from "pinia";
import { ref } from "vue";

export const useDictStore = defineStore("dictStoreId", () => {

    /**
    * 
    * @returns 数据字典状态
    */
    const dictAllDatas = ref<DictOptionVO[]>()
    /**
     * 
     * @returns 获取系统所有的字典数据
     */
    const getDictAllDatasAction = async () => {
        const { data } = await useGetAllDictTypeApi()
        dictAllDatas.value = data
        return data
    }
    /**
     * 
     * @param dictCode 根据数据字典编码获取对应字典常量值
     * @returns 
     */
    const getDictData = (dictCode: string) => {
        return dictAllDatas.value?.find(dict => {
            return dict.dictCode === dictCode
        })
    }
    /**
     * 获取所有字典编码
     * @returns 
     */
    const getAllDictCode = () => {
        return dictAllDatas.value?.filter(dict => {
            return dict.dictCode
        })
    }

    /**
     * 根据字典编码+字典值获取字典标签
     */
    const getDictDataLabel = (dictCode: string, dictDataValue: string) => {
        return getDictData(dictCode)?.list.find(dictData => {
            return dictData.dictValue === dictDataValue
        })?.dictLabel
    }

    return {
        dictAllDatas,
        getDictAllDatasAction,
        getDictData,
        getAllDictCode,
        getDictDataLabel
    }
});