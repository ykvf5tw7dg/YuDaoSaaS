package com.jyc.module.labor.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.labor.controller.admin.dto.request.InsurancePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.InsuranceSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.InsuranceResponse;

public interface InsuranceManageService {

    Long createInsurance(InsuranceSaveRequest request);

    void updateInsurance(InsuranceSaveRequest request);

    void deleteInsurance(Long id);

    PageResult<InsuranceResponse> getInsurancePage(InsurancePageRequest request);
}
