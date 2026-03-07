package com.jyc.module.labor.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import com.jyc.module.labor.controller.admin.dto.request.ClientCompanyPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.ClientCompanySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.ClientCompanyResponse;
import com.jyc.module.labor.dal.dataobject.ClientCompanyDO;
import com.jyc.module.labor.dal.mysql.ClientCompanyMapper;
import com.jyc.module.labor.service.ClientCompanyService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

@Service
public class ClientCompanyServiceImpl implements ClientCompanyService {
    @Resource
    private ClientCompanyMapper clientCompanyMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = "LABOR_COMPANY", subType = "CREATE", bizNo = "{{#company.id}}",
            success = "创建单位成功")
    public Long create(ClientCompanySaveRequest request) {
        ClientCompanyDO company = BeanUtils.toBean(request, ClientCompanyDO.class);
        clientCompanyMapper.insert(company);
        LogRecordContext.putVariable("company", company);
        return company.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = "LABOR_COMPANY", subType = "UPDATE", bizNo = "{{#company.id}}",
            success = "修改单位成功")
    public int update(ClientCompanySaveRequest request) {
        ClientCompanyDO company = BeanUtils.toBean(request, ClientCompanyDO.class);
        return clientCompanyMapper.updateById(company);
    }

    @Override
    public PageResult<ClientCompanyResponse> getPage(ClientCompanyPageRequest request) {
        PageResult<ClientCompanyDO> pageResult = clientCompanyMapper.selectPage(request);
        return new PageResult<>(ClientCompanyResponse.convertList(pageResult.getList()), pageResult.getTotal());
    }

    @Override
    public void delete(Long id) {
        clientCompanyMapper.deleteById(id);
    }
}
