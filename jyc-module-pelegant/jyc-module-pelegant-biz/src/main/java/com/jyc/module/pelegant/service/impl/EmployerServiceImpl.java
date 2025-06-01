package com.jyc.module.pelegant.service.impl;

import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.jyc.module.pelegant.dal.mysql.EmployerMapper;
import com.jyc.module.pelegant.dal.dataobject.EmployerDO;
import com.jyc.module.pelegant.service.EmployerService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

@Service
public class EmployerServiceImpl implements EmployerService {

    @Resource
    private EmployerMapper employerMapper;

    @Override
    public Long createCompany(EmployerDO employerDO) {
        employerMapper.insert(employerDO);
        return employerDO.getId();
    }

    @Override
    public void updateCompany(EmployerDO employerDO) {
        employerMapper.updateById(employerDO);
    }

    @Override
    public void deleteCompany(Long id) {
        employerMapper.deleteById(id);
    }

    @Override
    public EmployerDO getCompany(Long id) {
        return employerMapper.selectById(id);
    }

    @Override
    @TenantIgnore
    public List<EmployerDO> getCompanyList() {
        return employerMapper.selectList(null);
    }

    @Override
    @TenantIgnore
    public List<EmployerDO> getCompanyPage(Integer pageNum, Integer pageSize) {
        Page<EmployerDO> page = new Page<>(pageNum, pageSize);
        return employerMapper.selectPage(page, null).getRecords();
    }

    @Override
    @TenantIgnore
    public long getCompanyCount() {
        return employerMapper.selectCount(null);
    }
}
