package com.jyc.module.labor.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import com.jyc.module.labor.controller.admin.dto.request.CompanyPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.CompanySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.CompanyResponse;
import com.jyc.module.labor.dal.dataobject.CompanyDO;
import com.jyc.module.labor.dal.dataobject.CompanyMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

@Service
public class CompanyManageServiceImpl implements CompanyManageService {
    @Resource
    private CompanyMapper companyMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = "LABOR_COMPANY", subType = "CREATE", bizNo = "{{#company.id}}",
            success = "创建单位成功")
    public Long createCompany(CompanySaveRequest request) {
        CompanyDO company = BeanUtils.toBean(request, CompanyDO.class);
        companyMapper.insert(company);
        LogRecordContext.putVariable("company", company);
        return company.getId();
    }

    @Override
    public PageResult<CompanyResponse> getCompanyPage(CompanyPageRequest request) {
        PageResult<CompanyDO> pageResult = companyMapper.selectPage(request);
        return new PageResult<>(CompanyResponse.convertList(pageResult.getList()), pageResult.getTotal());
    }
}
