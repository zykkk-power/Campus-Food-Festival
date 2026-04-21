package com.sky.service;

import com.sky.vo.TurnoverReportVO;

import javax.servlet.http.HttpServletResponse;
import java.time.LocalDate;

public interface ReportService {
    /**
     * 统计指定时间区间内的数据
     * @param begin
     * @param end
     * @return
     */
    TurnoverReportVO getTurnoverStatistics(LocalDate begin, LocalDate end);

    /**
     * 导出运行数据报表
     * @param response
     */
    void exportBusinessData(HttpServletResponse response);
}
