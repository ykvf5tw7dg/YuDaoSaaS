package com.jyc.module.labor.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.labor.controller.admin.dto.request.EmployeePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.EmployeeSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.EmployeeResponse;
import com.jyc.module.labor.dal.dataobject.EmployeeDO;
import com.jyc.module.labor.dal.mysql.EmployeeMapper;
import com.jyc.module.labor.service.EmployeeService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.alibaba.excel.EasyExcel;
import com.jyc.module.labor.controller.admin.dto.excel.EmployeeImportDTO;
import org.springframework.web.multipart.MultipartFile;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, EmployeeDO> implements EmployeeService {

    @Resource
    private EmployeeMapper employeeMapper;

    @Override
    public Long createEmployee(EmployeeSaveRequest request) {
        EmployeeDO employee = new EmployeeDO();
        employee.setUsername(request.getUsername());
        employee.setDispatchCompany(request.getDispatchCompany());
        employee.setClientCompany(request.getClientCompany());
        employee.setDispatchPosition(request.getDispatchPosition());
        employee.setIdNumber(request.getIdNumber());
        employee.setDispatchDate(request.getDispatchDate());
        employee.setProbationMonths(request.getProbationMonths());
        employee.setEducationBackground(request.getEducationBackground());
        employee.setMajor(request.getMajor());
        employee.setYearOfGraduation(request.getYearOfGraduation());
        employee.setPreviousEmployer(request.getPreviousEmployer());
        employee.setMobile(request.getMobile());
        employee.setEmergencyContact(request.getEmergencyContact());
        employee.setBankCardNumber(request.getBankCardNumber());
        
        employeeMapper.insert(employee);
        return employee.getId();
    }

    @Override
    public PageResult<EmployeeResponse> getEmployeePage(EmployeePageRequest request) {
        QueryWrapper<EmployeeDO> queryWrapper = new QueryWrapper<>();
        if (request.getUsername() != null) {
            queryWrapper.like("username", request.getUsername());
        }
        if (request.getDispatchCompany() != null) {
            queryWrapper.like("dispatch_company", request.getDispatchCompany());
        }
        if (request.getClientCompany() != null) {
            queryWrapper.like("client_company", request.getClientCompany());
        }
        if (request.getDispatchPosition() != null) {
            queryWrapper.like("dispatch_position", request.getDispatchPosition());
        }
        if (request.getIdNumber() != null) {
            queryWrapper.like("id_number", request.getIdNumber());
        }
        
        IPage<EmployeeDO> page = new Page<>(request.getPageNo(), request.getPageSize());
        page = employeeMapper.selectPage(page, queryWrapper);
        
        List<EmployeeResponse> responseList = page.getRecords().stream().map(employee -> {
            EmployeeResponse response = new EmployeeResponse();
            response.setId(employee.getId());
            response.setUsername(employee.getUsername());
            response.setDispatchCompany(employee.getDispatchCompany());
            response.setClientCompany(employee.getClientCompany());
            response.setDispatchPosition(employee.getDispatchPosition());
            response.setIdNumber(employee.getIdNumber());
            response.setDispatchDate(employee.getDispatchDate());
            response.setProbationMonths(employee.getProbationMonths());
            response.setEducationBackground(employee.getEducationBackground());
            response.setMajor(employee.getMajor());
            response.setYearOfGraduation(employee.getYearOfGraduation());
            response.setPreviousEmployer(employee.getPreviousEmployer());
            response.setMobile(employee.getMobile());
            response.setEmergencyContact(employee.getEmergencyContact());
            response.setBankCardNumber(employee.getBankCardNumber());
            return response;
        }).collect(Collectors.toList());
        
        return new PageResult<>(responseList, page.getTotal());
    }

    @Override
    public void updateEmployee(EmployeeSaveRequest request) {
        EmployeeDO employee = new EmployeeDO();
        employee.setId(request.getId());
        employee.setUsername(request.getUsername());
        employee.setDispatchCompany(request.getDispatchCompany());
        employee.setClientCompany(request.getClientCompany());
        employee.setDispatchPosition(request.getDispatchPosition());
        employee.setIdNumber(request.getIdNumber());
        employee.setDispatchDate(request.getDispatchDate());
        employee.setProbationMonths(request.getProbationMonths());
        employee.setEducationBackground(request.getEducationBackground());
        employee.setMajor(request.getMajor());
        employee.setYearOfGraduation(request.getYearOfGraduation());
        employee.setPreviousEmployer(request.getPreviousEmployer());
        employee.setMobile(request.getMobile());
        employee.setEmergencyContact(request.getEmergencyContact());
        employee.setBankCardNumber(request.getBankCardNumber());
        
        employeeMapper.updateById(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeMapper.deleteById(id);
    }

    @Override
    public void importTemplate(HttpServletResponse response) throws IOException {
        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("员工导入模板", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        // 写入空数据
        EasyExcel.write(response.getOutputStream(), EmployeeImportDTO.class)
                .sheet("员工数据")
                .doWrite(new ArrayList<>());
    }

    @Override
    public void importEmployees(MultipartFile file) throws IOException {
        // 读取Excel数据
        List<EmployeeImportDTO> list = EasyExcel.read(file.getInputStream())
                .head(EmployeeImportDTO.class)
                .sheet()
                .doReadSync();

        // 校验并转换数据
        List<EmployeeDO> employees = new ArrayList<>();
        for (EmployeeImportDTO dto : list) {
            // 基本校验
            if (dto.getUsername() == null || dto.getUsername().isEmpty()) {
                throw new IllegalArgumentException("员工姓名不能为空");
            }
            if (dto.getIdNumber() == null || dto.getIdNumber().isEmpty()) {
                throw new IllegalArgumentException("身份证号码不能为空");
            }
            if (dto.getMobile() == null || dto.getMobile().isEmpty()) {
                throw new IllegalArgumentException("联系电话不能为空");
            }

            // 转换为EmployeeDO
            EmployeeDO employee = new EmployeeDO();
            employee.setUsername(dto.getUsername());
            employee.setIdNumber(dto.getIdNumber());
            employee.setMobile(dto.getMobile());
            employee.setDispatchCompany(dto.getDispatchCompany());
            employee.setClientCompany(dto.getClientCompany());
            employee.setDispatchPosition(dto.getDispatchPosition());
            employee.setEducationBackground(dto.getEducationBackground());
            employee.setMajor(dto.getMajor());
            employee.setYearOfGraduation(dto.getYearOfGraduation());
            employee.setPreviousEmployer(dto.getPreviousEmployer());
            employee.setEmergencyContact(dto.getEmergencyContact());
            employee.setBankCardNumber(dto.getBankCardNumber());
            
            employees.add(employee);
        }

        // 批量插入
        if (!employees.isEmpty()) {
            saveBatch(employees);
        }
    }
}
