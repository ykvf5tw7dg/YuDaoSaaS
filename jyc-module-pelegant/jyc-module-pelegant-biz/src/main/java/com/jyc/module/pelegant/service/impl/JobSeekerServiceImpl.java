package com.jyc.module.pelegant.service.impl;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.jyc.module.pelegant.dal.dataobject.*;
import com.jyc.module.pelegant.service.JobSeekerService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class JobSeekerServiceImpl implements JobSeekerService {

    @Resource
    private JobSeekerMapper jobSeekerMapper;
    @Resource
    private JobDescriptionMapper jobDescriptionMapper;

    @Override
    public List<JobDescriptionDO> recommendJobs(Long jobSeekerId) {
        // 1. 获取求职者技能
        return Collections.emptyList();
    }

    @Override
    public List<JobDescriptionDO> getSavedJobs(Long jobSeekerId) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectById(jobSeekerId);
        if (CollectionUtils.isNotEmpty(jobSeeker.getSavedJobs())) {
            return jobDescriptionMapper.selectBatchIds(jobSeeker.getSavedJobs());
        }
        return Collections.emptyList();
    }

    @Override
    public void saveJob(Long jobSeekerId, Long jobId) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectById(jobSeekerId);
        if (jobSeeker == null) {
            jobSeeker = new JobSeekerDO();
            jobSeeker.setUserId(jobSeekerId);
            jobSeeker.setSavedJobs(Collections.singletonList(jobId));
            jobSeekerMapper.insert(jobSeeker);
            return;
        }

        List<Long> jobs = jobSeeker.getSavedJobs();
        if (jobs == null) {
            jobs = new ArrayList<>();
        }
        jobs.add(jobId);
        jobSeeker.setSavedJobs(jobs);

        jobSeekerMapper.updateById(jobSeeker);
    }

    @Override
    public void applyJob(Long jobSeekerId, Long jobId) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectById(jobSeekerId);
        if (jobSeeker == null) {
            jobSeeker = new JobSeekerDO();
            jobSeeker.setUserId(jobSeekerId);
            jobSeeker.setAppliedJobs(Collections.singletonList(jobId));
            jobSeekerMapper.insert(jobSeeker);
            return;
        }

        List<Long> jobs = jobSeeker.getAppliedJobs();
        if(jobs == null){
            jobs = new ArrayList<>();
        }
        jobs.add(jobId);
        jobSeeker.setAppliedJobs(jobs);

        jobSeekerMapper.updateById(jobSeeker);
    }

    @Override
    public void uploadResume(ResumeDO resume) {
    }

    @Override
    public List<JobDescriptionDO> getAppliedJobs(Long jobSeekerId) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectById(jobSeekerId);
        if (CollectionUtils.isNotEmpty(jobSeeker.getAppliedJobs())) {
            return jobDescriptionMapper.selectBatchIds(jobSeeker.getAppliedJobs());
        }
        return Collections.emptyList();
    }
}
