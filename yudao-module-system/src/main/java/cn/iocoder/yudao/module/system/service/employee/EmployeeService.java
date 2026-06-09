package cn.iocoder.yudao.module.system.service.employee;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeeListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeePageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeeSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.employee.EmployeeDO;

import java.util.Collection;
import java.util.List;

public interface EmployeeService {

    Long createEmployee(EmployeeSaveReqVO createReqVO);

    void updateEmployee(EmployeeSaveReqVO updateReqVO);

    void deleteEmployee(Long id);

    void deleteEmployeeList(List<Long> ids);

    EmployeeDO getEmployee(Long id);

    List<EmployeeDO> getEmployeeList(Collection<Long> ids);

    List<EmployeeDO> getEmployeeList(EmployeeListReqVO reqVO);

    PageResult<EmployeeDO> getEmployeePage(EmployeePageReqVO reqVO);
}
