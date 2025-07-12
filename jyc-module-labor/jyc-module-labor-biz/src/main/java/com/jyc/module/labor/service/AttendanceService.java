package com.jyc.module.labor.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.labor.controller.admin.dto.request.AttendancePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.AttendanceSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.AttendanceResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface AttendanceService {
    /**
     * 批量导入考勤数据
     */
    void importData(MultipartFile file) throws IOException;

    /**
     * 创建考勤记录
     */
    Long createAttendance(AttendanceSaveRequest request);

    /**
     * 更新考勤记录
     */
    void updateAttendance(AttendanceSaveRequest request);

    /**
     * 删除考勤记录
     */
    void deleteAttendance(Long id);

    /**
     * 获取考勤分页
     */
    PageResult<AttendanceResponse> getAttendancePage(AttendancePageRequest request);
}
