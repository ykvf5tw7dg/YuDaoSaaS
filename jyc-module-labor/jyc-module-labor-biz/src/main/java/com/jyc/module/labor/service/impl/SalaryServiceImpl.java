package com.jyc.module.labor.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.labor.controller.admin.dto.excel.AttendanceImportDTO;
import com.jyc.module.labor.controller.admin.dto.excel.SalaryImportDTO;
import com.jyc.module.labor.dal.dataobject.AttendanceDO;
import com.jyc.module.labor.dal.dataobject.SalaryDO;
import com.jyc.module.labor.dal.mysql.SalaryMapper;
import com.jyc.module.labor.controller.admin.dto.request.SalaryPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.SalarySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.SalaryResponse;
import com.jyc.module.labor.service.SalaryService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SalaryServiceImpl extends ServiceImpl<SalaryMapper, SalaryDO> implements SalaryService {

    @Resource
    private SalaryMapper salaryMapper;

    @Override
    public void importData(MultipartFile file) throws IOException {
        // 读取Excel数据
        List<SalaryImportDTO> list = EasyExcel.read(file.getInputStream())
                .head(SalaryImportDTO.class)
                .sheet()
                .doReadSync();

        // 校验并转换数据
        List<SalaryDO> salaries = new ArrayList<>();
        for (SalaryImportDTO dto : list) {
            // 基本校验

            // 转换为SalaryDO
            SalaryDO salary = new SalaryDO();

            salaries.add(salary);
        }

        // 批量插入
        if (!salaries.isEmpty()) {
            saveBatch(salaries);
        }
    }

    @Override
    public Long createSalary(SalarySaveRequest request) {
        SalaryDO salary = BeanUtils.toBean(request, SalaryDO.class);
        salaryMapper.insert(salary);
        return salary.getId();
    }

    @Override
    public void updateSalary(SalarySaveRequest request) {
        SalaryDO salary = BeanUtils.toBean(request, SalaryDO.class);
        salaryMapper.updateById(salary);
    }

    @Override
    public void deleteSalary(Long id) {
        salaryMapper.deleteById(id);
    }

    @Override
    public PageResult<SalaryResponse> getSalaryPage(SalaryPageRequest request) {
        Page<SalaryDO> page = new Page<>(request.getPageNo(), request.getPageSize());
        IPage<SalaryDO> pageResult = salaryMapper.selectPage(page, new LambdaQueryWrapper<SalaryDO>()
            .eq(request.getEmployeeId() != null, SalaryDO::getEmployeeId, request.getEmployeeId())
            .like(request.getCompany() != null, SalaryDO::getCompany, request.getCompany())
            .like(request.getName() != null, SalaryDO::getName, request.getName())
            .eq(request.getIdNumber() != null, SalaryDO::getIdNumber, request.getIdNumber())
            .ge(request.getEntryDateStart() != null, SalaryDO::getEntryDate, request.getEntryDateStart())
            .le(request.getEntryDateEnd() != null, SalaryDO::getEntryDate, request.getEntryDateEnd())
        );
        return new PageResult<>(
            pageResult.getRecords().stream()
                .map(salary -> BeanUtils.toBean(salary, SalaryResponse.class)).collect(Collectors.toList()),
            pageResult.getTotal());
    }
}
