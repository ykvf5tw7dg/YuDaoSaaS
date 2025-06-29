package com.jyc.module.labor.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.labor.dal.dataobject.InsuranceDO;
import com.jyc.module.labor.dal.mysql.InsuranceMapper;
import com.jyc.module.labor.controller.admin.dto.request.InsurancePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.InsuranceSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.InsuranceResponse;
import com.jyc.module.labor.service.InsuranceManageService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.stream.Collectors;

@Service
public class InsuranceManageServiceImpl implements InsuranceManageService {

    @Resource
    private InsuranceMapper insuranceMapper;

    @Override
    public Long createInsurance(InsuranceSaveRequest request) {
        InsuranceDO insurance = BeanUtils.toBean(request, InsuranceDO.class);
        insuranceMapper.insert(insurance);
        return insurance.getId();
    }

    @Override
    public void updateInsurance(InsuranceSaveRequest request) {
        InsuranceDO insurance = BeanUtils.toBean(request, InsuranceDO.class);
        insuranceMapper.updateById(insurance);
    }

    @Override
    public void deleteInsurance(Long id) {
        insuranceMapper.deleteById(id);
    }

    @Override
    public PageResult<InsuranceResponse> getInsurancePage(InsurancePageRequest request) {
        Page<InsuranceDO> page = new Page<>(request.getPageNo(), request.getPageSize());
        IPage<InsuranceDO> pageResult = insuranceMapper.selectPage(page, new LambdaQueryWrapper<InsuranceDO>()
            .eq(request.getEmployeeId() != null, InsuranceDO::getEmployeeId, request.getEmployeeId())
            .like(request.getCompany() != null, InsuranceDO::getCompany, request.getCompany())
            .like(request.getName() != null, InsuranceDO::getName, request.getName())
            .eq(request.getIdNumber() != null, InsuranceDO::getIdNumber, request.getIdNumber())
        );
        return new PageResult<>(
            pageResult.getRecords().stream()
                .map(insurance -> BeanUtils.toBean(insurance, InsuranceResponse.class))
                .collect(Collectors.toList()),
            pageResult.getTotal());
    }
}
