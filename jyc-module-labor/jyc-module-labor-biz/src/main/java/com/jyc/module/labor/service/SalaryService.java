package com.jyc.module.labor.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.labor.controller.admin.dto.request.SalaryPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.SalarySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.SalaryResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface SalaryService {

    Long createSalary(SalarySaveRequest request);

    void updateSalary(SalarySaveRequest request);

    void deleteSalary(Long id);

    PageResult<SalaryResponse> getSalaryPage(SalaryPageRequest request);

    void importData(MultipartFile file) throws IOException;
}
