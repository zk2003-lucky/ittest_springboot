package com.itbeast.service.impl;

import com.itbeast.dao.PerfEvaluationDao;
import com.itbeast.service.DashboardService;
import com.itbeast.web.admin.model.dto.UserPerfDTO;
import com.itbeast.web.admin.model.vo.PerformanceDataVO;
import com.itbeast.web.admin.model.vo.PerformanceResVO;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl implements DashboardService {
    @Resource
    private PerfEvaluationDao perfEvaluationDao;

    @Override
    public PerformanceResVO getUserRecentPerformance(Long userId) {
        // 1. 动态计算近12个月的月份范围（如 ["2024-03", "2024-02"...]）
        List<String> recentMonths = calculateRecent12Months();

        // 2. 查询数据库数据
        List<UserPerfDTO> dbData = perfEvaluationDao.selectUserPerformance(userId, recentMonths);

        // 3. 合并数据（处理可能缺失的月份）
        List<PerformanceDataVO> perfData = mergeWithDefault(recentMonths, dbData);

        // 4. 获取用户姓名（假设 perf_evaluation 表中有 real_name）
        String userName = dbData.stream()
                .findFirst()
                .map(UserPerfDTO::getUserName)
                .orElse("");

        return PerformanceResVO.builder()
                .userName(userName)
                .year(String.valueOf(Year.now().getValue())) // 当前年或根据数据动态获取
                .performanceData(perfData)
                .build();
    }

    // 动态生成近12个月的 YYYY-MM 格式列表（倒序）
    private List<String> calculateRecent12Months() {
        List<String> months = new ArrayList<>();
        LocalDate now = LocalDate.now();
        for (int i = 0; i < 12; i++) {
            LocalDate date = now.minusMonths(i);
            months.add(date.format(DateTimeFormatter.ofPattern("yyyy-MM")));
        }
        return months;
    }

    // 填充默认数据（确保始终返回12个月）
    private List<PerformanceDataVO> mergeWithDefault(
            List<String> expectedMonths, 
            List<UserPerfDTO> dbData) {
        
        Map<String, UserPerfDTO> dbMap = dbData.stream()
                .collect(Collectors.toMap(UserPerfDTO::getPerfMonth, dto -> dto));

        return expectedMonths.stream()
                .map(month -> {
                    UserPerfDTO dto = dbMap.get(month);
                    if (dto != null) {
                        // 存在记录
                        return PerformanceDataVO.builder()
                                .month(Integer.parseInt(month.substring(5)))
                                .monthLabel(month.substring(5) + "月")
                                .level(mapGradeToLevel(dto.getGrade()))
                                .levelLabel(mapGradeToLabel(dto.getGrade()))
                                .build();

                    } else {
                        // 无记录时填充默认值
                        return PerformanceDataVO.builder()
                                .month(Integer.parseInt(month.substring(5)))
                                .monthLabel(month.substring(5) + "月")
                                .level(0) // 或根据业务定义默认值
                                .levelLabel("暂无数据")
                                .build();
                    }
                })
                .collect(Collectors.toList());
    }

    // 绩效等级映射逻辑
    private int mapGradeToLevel(String grade) {
        switch (grade) {
            case "EXCELLENT":
                return 4;
            case "GOOD":
                return 3;
            case "AVERAGE":
                return 2;
            case "POOR":
                return 1;
            default:
                return 0;
        }
    }

    private String mapGradeToLabel(String grade) {
        switch (grade) {
            case "EXCELLENT":
                return "优秀";
            case "GOOD":
                return "良好";
            case "AVERAGE":
                return "一般";
            case "POOR":
                return "差";
            default:
                return "未知";
        }
    }

    public PerformanceResVO getUserYearPerformance(Long userId, String year) {
        // 1. 查询数据库数据
        List<UserPerfDTO> dbData = perfEvaluationDao.selectUserYearPerformance(userId, year);

        // 2. 转换数据格式
        List<PerformanceDataVO> perfData = dbData.stream()
                .sorted(Comparator.comparing(UserPerfDTO::getPerfMonth)) // 按月份正序排序
                .map(dto -> PerformanceDataVO.builder()
                        .month(Integer.parseInt(dto.getPerfMonth().substring(5)))
                        .monthLabel(getMonthLabel(dto.getPerfMonth()))
                        .level(mapGradeToLevel(dto.getGrade()))
                        .levelLabel(mapGradeToLabel(dto.getGrade()))
                        .build())
                .collect(Collectors.toList());

        // 3. 获取用户姓名
        String userName = dbData.stream()
                .findFirst()
                .map(UserPerfDTO::getUserName)
                .orElse("");

        return PerformanceResVO.builder()
                .userName(userName)
                .year(year) // 返回查询年份
                .performanceData(perfData)
                .build();
    }

    // 生成月份标签（"2024-01" → "1月"）
    private String getMonthLabel(String perfMonth) {
        int month = Integer.parseInt(perfMonth.substring(5));
        return month + "月";
    }
}