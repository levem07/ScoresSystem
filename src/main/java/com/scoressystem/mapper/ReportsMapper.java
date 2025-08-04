package com.scoressystem.mapper;

import com.scoressystem.pojo.Reports;

public interface ReportsMapper {

    /**
     * 根据学生学号查询体检信息（包括：这个学生的基本信息）
     */
    Reports getReportsByStudentId(Integer studentNo);

}
