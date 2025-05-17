package com.jyc.module.pelegant.service;

import com.jyc.module.pelegant.controller.admin.dto.response.JobSearchResponse;
import com.jyc.module.pelegant.dal.dataobject.JobDescriptionDO;
import com.jyc.module.pelegant.dal.dataobject.JobSeekerDO;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.pelegant.controller.admin.vo.JobSeekerPageReqVO;

public interface JobSeekerService {

    /**
     * 创建求职者
     * @param jobSeeker 求职者信息
     */
    void createJobSeeker(JobSeekerDO jobSeeker);

    /**
     * 重置密码
     * @param id 用户ID
     * @param password 新密码
     */
    void resetPassword(Long id, String password);
    List<JobSearchResponse> recommendJobs(Long jobSeekerId);

    List<JobSearchResponse> getSavedJobs(Long jobSeekerId);

    void saveJob(Long jobSeekerId, Long jobId);

    void applyJob(Long jobSeekerId, Long jobId);

    String uploadResume(Long jobSeekerId, MultipartFile file, String modelType);

    List<JobSearchResponse> getAppliedJobs(Long jobSeekerId);

    JobSeekerDO getJobSeeker(Long id);

    void updateJobSeeker(JobSeekerDO jobSeeker);

    /**
     * 获得求职者分页
     * @param pageReqVO 分页查询条件
     * @return 求职者分页结果
     */
    PageResult<JobSeekerDO> getJobSeekerPage(JobSeekerPageReqVO pageReqVO);

    /**
     * 获取简历文件路径
     * @param jobSeekerId 求职者ID
     * @return 简历文件路径
     */
    String getResumePath(Long jobSeekerId);
}
