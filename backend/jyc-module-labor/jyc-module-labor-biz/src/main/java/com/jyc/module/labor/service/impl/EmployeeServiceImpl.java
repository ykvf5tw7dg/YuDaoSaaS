package com.jyc.module.labor.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.labor.controller.admin.dto.excel.EmployeeImportDTO;
import com.jyc.module.labor.controller.admin.dto.request.EmployeePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.EmployeeSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.EmployeeResponse;
import com.jyc.module.labor.dal.dataobject.ClientCompanyDO;
import com.jyc.module.labor.dal.dataobject.EmployeeCompanyDTO;
import com.jyc.module.labor.dal.dataobject.EmployeeDO;
import com.jyc.module.labor.dal.mysql.ClientCompanyMapper;
import com.jyc.module.labor.dal.mysql.EmployeeMapper;
import com.jyc.module.labor.service.EmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, EmployeeDO> implements EmployeeService {

    @Resource
    private EmployeeMapper employeeMapper;

    @Resource
    private ClientCompanyMapper companyMapper;

    /**
     * 批量获取公司名称对应的ID
     * @param companyNames 公司名称列表
     * @return 公司名称到ID的映射
     */
    private Map<String, Long> getCompanyIdMap(List<String> companyNames) {
        if (companyNames == null || companyNames.isEmpty()) {
            return Collections.emptyMap();
        }
        List<ClientCompanyDO> companies = companyMapper.selectList(new QueryWrapper<ClientCompanyDO>()
                .in("name", companyNames));
        return companies.stream()
                .collect(Collectors.toMap(ClientCompanyDO::getName, ClientCompanyDO::getId));
    }

    @Override
    public Long createEmployee(EmployeeSaveRequest request) {
        // 校验用工单位ID
        Long clientCompanyId = request.getClientCompanyId();

        // 校验用工单位是否存在
        if (clientCompanyId == null || companyMapper.selectById(clientCompanyId) == null) {
            throw new IllegalArgumentException("用工单位不存在: " + clientCompanyId);
        }

        EmployeeDO employee = BeanUtils.toBean(request, EmployeeDO.class);
        employee.setClientCompanyId(clientCompanyId);
        employeeMapper.insert(employee);
        companyMapper.refreshEmployeeCount(employee.getClientCompanyId());
        return employee.getId();
    }

    @Override
    public PageResult<EmployeeResponse> getEmployeePage(EmployeePageRequest request) {
        IPage<EmployeeCompanyDTO> page = new Page<>(request.getPageNo(), request.getPageSize());
        page = employeeMapper.selectEmployeeWithCompany(page, request);
        
        List<EmployeeResponse> responseList = page.getRecords().stream()
                .map(dto -> BeanUtils.toBean(dto, EmployeeResponse.class))
                .collect(Collectors.toList());
        return new PageResult<>(responseList, page.getTotal());
    }

    @Override
    public void updateEmployee(EmployeeSaveRequest request) {
        EmployeeDO employee = BeanUtils.toBean(request, EmployeeDO.class);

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
    public Long getEmployeeIdByWechatUserId(String wechatUserId) {
        if (wechatUserId == null || wechatUserId.isEmpty()) {
            return null;
        }
        return employeeMapper.selectByWechatUserId(wechatUserId);
    }

    @Override
    public void importEmployees(MultipartFile file) throws IOException {
        // 读取Excel数据
        List<EmployeeImportDTO> list = EasyExcel.read(file.getInputStream())
                .head(EmployeeImportDTO.class)
                .sheet()
                .doReadSync();

        // 收集所有公司名称并去重
        List<String> companyNames = list.stream()
                .map(EmployeeImportDTO::getClientCompany)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());

        // 批量查询公司ID
        Map<String, Long> companyIdMap = getCompanyIdMap(companyNames);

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
            if (dto.getClientCompany() == null || dto.getClientCompany().isEmpty()) {
                throw new IllegalArgumentException("用工单位不能为空");
            }
            if (!companyIdMap.containsKey(dto.getClientCompany())) {
                throw new IllegalArgumentException("用工单位不存在: " + dto.getClientCompany());
            }

            // 转换为EmployeeDO
            EmployeeDO employee = BeanUtils.toBean(dto, EmployeeDO.class);
            employee.setClientCompanyId(companyIdMap.get(dto.getClientCompany()));

            employees.add(employee);
        }

        // 批量插入
        if (!employees.isEmpty()) {
            saveBatch(employees);
        }
    }
}
