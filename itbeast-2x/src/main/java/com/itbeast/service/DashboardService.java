package com.itbeast.service;

import com.itbeast.web.admin.model.vo.PerformanceResVO;

public interface DashboardService {
    PerformanceResVO getUserRecentPerformance(Long userId);

    PerformanceResVO getUserYearPerformance(Long userId, String year);
}
