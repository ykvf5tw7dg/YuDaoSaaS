package com.jyc.module.pelegant.service.impl;

import com.jyc.module.pelegant.dal.dataobject.PelegantCompanyMapper;
import com.jyc.module.pelegant.dal.dataobject.CompanyDO;
import com.jyc.module.pelegant.service.CompanyService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

@Service
public class CompanyServiceImpl implements CompanyService {

    @Resource
    private PelegantCompanyMapper companyMapper;

    @Override
    public Long createCompany(CompanyDO companyDO) {
        companyMapper.insert(companyDO);
        return companyDO.getId();
    }

    @Override
    public void updateCompany(CompanyDO companyDO) {
        companyMapper.updateById(companyDO);
    }

    @Override
    public void deleteCompany(Long id) {
        companyMapper.deleteById(id);
    }

    @Override
    public CompanyDO getCompany(Long id) {
        return companyMapper.selectById(id);
    }

    @Override
    public List<CompanyDO> getCompanyList() {
        return companyMapper.selectList(null);
    }

    @Override
    public List<CompanyDO> getCompanyPage(Integer pageNum, Integer pageSize) {
        Page<CompanyDO> page = new Page<>(pageNum, pageSize);
        return companyMapper.selectPage(page, null).getRecords();
    }

    @Override
    public long getCompanyCount() {
        return companyMapper.selectCount(null);
    }
}
