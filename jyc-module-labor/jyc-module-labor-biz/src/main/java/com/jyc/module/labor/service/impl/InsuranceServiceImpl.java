package com.jyc.module.labor.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.labor.controller.admin.dto.excel.InsuranceImportDTO;
import com.jyc.module.labor.controller.admin.dto.request.InsurancePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.InsuranceSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.InsuranceResponse;
import com.jyc.module.labor.dal.dataobject.InsuranceDO;
import com.jyc.module.labor.dal.mysql.InsuranceMapper;
import com.jyc.module.labor.service.InsuranceService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InsuranceServiceImpl extends ServiceImpl<InsuranceMapper, InsuranceDO> implements InsuranceService {

    @Resource
    private InsuranceMapper insuranceMapper;
    @Override
    public void importData(MultipartFile file) throws IOException {
        // 读取Excel数据
        List<InsuranceImportDTO> list = EasyExcel.read(file.getInputStream())
                .head(InsuranceImportDTO.class)
                .sheet()
                .doReadSync();

        // 校验并转换数据
        List<InsuranceDO> insurances = new ArrayList<>();
        for (InsuranceImportDTO dto : list) {
            // 基本校验

            // 转换为InsuranceDO
            InsuranceDO insurance = new InsuranceDO();

            insurances.add(insurance);
        }

        // 批量插入
        if (!insurances.isEmpty()) {
            saveBatch(insurances);
        }
    }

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
