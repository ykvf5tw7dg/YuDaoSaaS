package com.jyc.module.pelegant.service;

import com.jyc.module.pelegant.dal.dataobject.EmployerDO;

import java.util.List;

public interface EmployerService {
    Long createCompany(EmployerDO employerDO);

    void updateCompany(EmployerDO employerDO);

    void deleteCompany(Long id);

    EmployerDO getCompany(Long id);

    List<EmployerDO> getCompanyList();

    List<EmployerDO> getCompanyPage(Integer pageNum, Integer pageSize);

    long getCompanyCount();
}
