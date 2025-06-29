package com.jyc.module.labor.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.labor.dal.dataobject.SalaryDO;
import com.jyc.module.labor.dal.mysql.SalaryMapper;
import com.jyc.module.labor.controller.admin.dto.request.SalaryPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.SalarySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.SalaryResponse;
import com.jyc.module.labor.service.SalaryManageService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.stream.Collectors;

@Service
public class SalaryManageServiceImpl implements SalaryManageService {

    @Resource
    private SalaryMapper salaryMapper;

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
