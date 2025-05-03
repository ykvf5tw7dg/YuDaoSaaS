package com.jyc.module.pelegant.service;

import com.jyc.module.pelegant.dal.dataobject.CompanyDO;

import java.util.List;

public interface CompanyService {
    Long createCompany(CompanyDO companyDO);

    void updateCompany(CompanyDO companyDO);

    void deleteCompany(Long id);

    CompanyDO getCompany(Long id);

    List<CompanyDO> getCompanyList();

    List<CompanyDO> getCompanyPage(Integer pageNum, Integer pageSize);

    long getCompanyCount();
}
