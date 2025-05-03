package com.jyc.module.pelegant.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.excel.util.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.jyc.module.pelegant.controller.admin.dto.request.JobDescriptionPageRequest;
import com.jyc.module.pelegant.controller.admin.dto.request.JobSearchRequest;
import com.jyc.module.pelegant.controller.admin.dto.response.JobSearchResponse;
import com.jyc.module.pelegant.dal.dataobject.JobDescriptionDO;
import com.jyc.module.pelegant.dal.dataobject.JobDescriptionMapper;
import com.jyc.module.pelegant.dal.dataobject.PelegantCompanyMapper;
import com.jyc.module.pelegant.service.JobDescriptionService;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * 岗位要求 Service 实现类
 */
@Service
@Validated
public class JobDescriptionServiceImpl implements JobDescriptionService {

    @Resource
    private JobDescriptionMapper jobDescriptionMapper;
    @Resource
    private PelegantCompanyMapper companyMapper;

    @Override
    public int createJobDescription(JobDescriptionDO jobDescription) {
        return jobDescriptionMapper.insert(jobDescription);
    }

    @Override
    public List<JobDescriptionDO> getJobDescriptionsByPositionId(Long positionId) {
        return jobDescriptionMapper.selectByPositionId(positionId);
    }

    @Override
    public int deleteJobDescriptionsByPositionId(Long positionId) {
        return jobDescriptionMapper.deleteByPositionId(positionId);
    }

    @Override
    public PageResult<JobDescriptionDO> list(JobDescriptionPageRequest request) {
        List<Long> companyIds = Collections.emptyList();
        if (StringUtils.isNotBlank(request.getCompanyName())) {
            companyIds = companyMapper.selectLikeName(request.getCompanyName());
            if (CollectionUtils.isEmpty(companyIds)) {
                return new PageResult<>();
            }
        }

        return jobDescriptionMapper.selectPageList(request, companyIds);
    }

    @Override
    public JobDescriptionDO getJobDescription(Integer id) {
        return jobDescriptionMapper.selectById(id);
    }

    @Override
    public int updateJobDescription(JobDescriptionDO jobDescription) {
        if (jobDescription.getId() == null) {
            throw new IllegalArgumentException("ID不能为空");
        }
        return jobDescriptionMapper.updateById(jobDescription);
    }

    @Override
    public PageResult<JobSearchResponse> search(JobSearchRequest request) {
        List<Long> companyIds = Collections.emptyList();
        if (StringUtils.isNotBlank(request.getKeyword())) {
            companyIds = companyMapper.selectLikeName(request.getKeyword());
        }
        return jobDescriptionMapper.search(request, companyIds);
    }
}
