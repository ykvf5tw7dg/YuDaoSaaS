package com.jyc.module.labor.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.labor.controller.admin.dto.request.EmployeePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.EmployeeSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.EmployeeResponse;

public interface EmployeeService {
    /**
     * 创建员工
     */
    Long createEmployee(EmployeeSaveRequest request);

    /**
     * 获取员工分页
     */
    PageResult<EmployeeResponse> getEmployeePage(EmployeePageRequest request);

    /**
     * 更新员工信息
     * @param request 员工信息请求
     */
    void updateEmployee(EmployeeSaveRequest request);

    /**
     * 删除员工
     * @param id 员工ID
     */
    void deleteEmployee(Long id);
}
