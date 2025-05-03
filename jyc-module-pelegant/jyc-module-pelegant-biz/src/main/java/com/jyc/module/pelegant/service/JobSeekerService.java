package com.jyc.module.pelegant.service;


import com.jyc.module.pelegant.dal.dataobject.JobDescriptionDO;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;

import java.util.List;

public interface JobSeekerService {
    List<JobDescriptionDO> recommendJobs(Long jobSeekerId);

    List<JobDescriptionDO> getSavedJobs(Long jobSeekerId);

    void saveJob(Long jobSeekerId, Long jobId);

    void applyJob(Long jobSeekerId, Long jobId);

    void uploadResume(ResumeDO resume);

    List<JobDescriptionDO> getAppliedJobs(Long jobSeekerId);
}
