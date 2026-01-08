<template>
    <div class="container">
        <el-card>
            <div class="content">
                <div class="header-container">
                    <div class="avatar-container">
                        <el-avatar :size="90" :src="avatar">
                            {{ userStore.loginVo.username }}
                        </el-avatar>
                        <div class="date-container">
                            <h2>{{ welcomeSentence }}</h2>
                            <p>{{ dayInfo }}</p>
                        </div>
                    </div>
                </div>


            </div>

        </el-card>
    </div>
</template>
<script setup lang="ts">
import { computed, onMounted, ref } from 'vue';
import { Solar, Lunar } from 'lunar-javascript';
import { useUserStore } from '@/store/user-store';
import { useTransition } from '@vueuse/core';
import { useBizDataApi } from '@/api/workspace';

const userStore = useUserStore();


// 欢迎语
const welcomeSentence = computed(() => {
    let sentence = '';
    let now = new Date().getHours();
    if (now > 0 && now <= 6) {
        sentence = '午夜好，';
    } else if (now > 6 && now <= 11) {
        sentence = '早上好，';
    } else if (now > 11 && now <= 14) {
        sentence = '中午好，';
    } else if (now > 14 && now <= 18) {
        sentence = '下午好，';
    } else {
        sentence = '晚上好，';
    }
    return sentence + userStore.loginVo.username;
});

//头像
const avatar = computed(() => {
    return userStore.loginVo.avatar ? `${import.meta.env.VITE_IMAGE_ADDRESS}${userStore.loginVo.avatar}` : userStore.loginVo.avatar
})

//日期、节日、节气
const dayInfo = computed(() => {
    //阳历
    let solar = Solar.fromDate(new Date());
    let day = solar.toString();
    let week = solar.getWeekInChinese();
    //阴历
    let lunar = Lunar.fromDate(new Date());
    let lunarMonth = lunar.getMonthInChinese();
    let lunarDay = lunar.getDayInChinese();


    return `${day} 星期${week}，农历${lunarMonth}月${lunarDay}`;
});
const orderCount = ref<number>(0)
const insuranceCount = ref<number>(0)
const expressCount = ref<number>(0)

const source = useTransition([orderCount, insuranceCount, expressCount], {
    duration: 1000
})

const loadBizData = async () => {
    await useBizDataApi().then(res => {
        orderCount.value = res.data.orderCount
        insuranceCount.value = res.data.insuranceCount
        expressCount.value = res.data.expressCount
    }).catch(_err => { })
}
onMounted(() => {
    loadBizData()
})
</script>
<style scoped lang="scss">
.container {
    border-radius: calc(var(--radius) + 4px);
    margin: 10px 10px;

    .content {
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 0 20px;

        .header-container {
            display: flex;
            justify-content: space-between;

            .avatar-container {
                display: flex;

                :deep(.el-avatar--circle) {
                    font-size: 11px;
                    border: 1px solid #909399;
                }
            }

            .date-container {
                display: flex;
                flex-direction: column;
                justify-content: center;
                margin-left: 20px;

                span {
                    width: 150px;
                    /* 设置盒子为行内块 */
                    display: inline-block;
                    /* 设置盒子内元素水平居中 */
                    text-align: left;
                    /* 设置盒子内容垂直居中 */
                    line-height: 35px;

                }
            }
        }
    }

    .left-content {
        align-items: center;
        width: 300px;
    }

    .body-container {
        display: flex;
        width: 100%;
        height: 100%;

        .body-container-left {
            flex: 3;
        }

        .body-container-right {
            flex: 1;
        }
    }
}
</style>