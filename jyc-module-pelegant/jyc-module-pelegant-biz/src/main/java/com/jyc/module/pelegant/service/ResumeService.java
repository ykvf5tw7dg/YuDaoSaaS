package com.jyc.module.pelegant.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.pelegant.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ResumeService {

    Long createResume(ResumeDO resume);

    void updateResume(ResumeDO resume);

    void deleteResume(Long id);

    ResumeDO getResume(Long id);

    List<ResumeDO> getResumeList(Long userId);

    PageResult<ResumeDO> page(ResumePageRequest request);

    void importData(MultipartFile file) throws IOException;
}
