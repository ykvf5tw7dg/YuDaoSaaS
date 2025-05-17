package com.jyc.module.pelegant.service.impl;

import com.jyc.module.pelegant.controller.admin.dto.response.JobSearchResponse;
import com.jyc.module.pelegant.dal.mysql.JobDescriptionMapper;
import com.jyc.module.pelegant.dal.dataobject.JobSeekerDO;
import com.jyc.module.pelegant.dal.mysql.ResumeMapper;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;
import com.jyc.module.pelegant.service.ResumeParserService;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import com.jyc.module.pelegant.dal.mysql.JobSeekerMapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.QueryWrapperX;
import com.jyc.module.pelegant.controller.admin.vo.JobSeekerPageReqVO;
import com.jyc.module.pelegant.service.JobSeekerService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.stream.Collectors;
import com.jyc.module.pelegant.dal.dataobject.JobDescriptionDO;

@Service
public class JobSeekerServiceImpl implements JobSeekerService {

    @Resource
    private PasswordEncoder passwordEncoder;

    @Override
    public void createJobSeeker(JobSeekerDO jobSeeker) {
        // 检查手机号是否已存在
        if (jobSeekerMapper.selectByMobile(jobSeeker.getMobile()) != null) {
            throw new RuntimeException("手机号已存在");
        }
        // 检查邮箱是否已存在
        if (jobSeekerMapper.selectByEmail(jobSeeker.getEmail()) != null) {
            throw new RuntimeException("邮箱已存在");
        }
        // 加密密码
        jobSeeker.setPassword(passwordEncoder.encode(jobSeeker.getPassword()));
        // 插入数据库
        jobSeekerMapper.insert(jobSeeker);
    }

    @Override
    public void resetPassword(Long id, String password) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectById(id);
        if (jobSeeker == null) {
            throw new RuntimeException("用户不存在");
        }
        // 加密密码并更新
        jobSeeker.setPassword(passwordEncoder.encode(password));
        jobSeeker.setPasswordUpdateTime(LocalDateTime.now());
        jobSeekerMapper.updateById(jobSeeker);
    }

    @Resource
    private JobSeekerMapper jobSeekerMapper;
    @Resource
    private JobDescriptionMapper jobDescriptionMapper;
    @Resource
    private ResumeMapper resumeMapper;

    @Override
    public List<JobSearchResponse> recommendJobs(Long jobSeekerId) {
        // 1. 获取求职者简历
        ResumeDO resume = resumeMapper.selectByJobSeekerId(jobSeekerId);
        if (resume == null || resume.getEducation() == null || resume.getEducation().length == 0) {
            return Collections.emptyList();
        }

        // 2. 获取最高学历、专业和期望工作地点
        String highestDegree = "";
        String major = "";
        String desiredLocation = "";
        for (ResumeDO.Education edu : resume.getEducation()) {
            if (compareDegree(edu.getDegree(), highestDegree) > 0) {
                highestDegree = edu.getDegree();
                major = edu.getMajor();
            }
        }
        if (resume.getPersonalInfo() != null && resume.getPersonalInfo().getJobIntention() != null) {
            desiredLocation = resume.getPersonalInfo().getJobIntention().getLocation();
        }

        // 3. 查询匹配的职位描述
        List<JobDescriptionDO> matchedJobs = jobDescriptionMapper.selectRecommendedJobs(
            highestDegree, major, desiredLocation);

        // 4. 转换为响应对象
        return matchedJobs.stream()
            .map(job -> {
                JobSearchResponse response = new JobSearchResponse();
                response.setId(job.getId());
                response.setJobTitle(job.getJobTitle());
                response.setCompanyId(String.valueOf(job.getCompanyId()));
                response.setLocation(job.getLocation());
                return response;
            })
            .collect(Collectors.toList());
    }

    // 学历等级比较 (保留用于其他用途)
    private int compareDegree(String degree1, String degree2) {
        // 学历等级顺序：博士 > 硕士 > 本科 > 大专 > 高中
        Map<String, Integer> degreeRank = new HashMap<>();
        degreeRank.put("博士", 5);
        degreeRank.put("硕士", 4);
        degreeRank.put("本科", 3);
        degreeRank.put("大专", 2);
        degreeRank.put("高中", 1);
        
        return Integer.compare(
            degreeRank.getOrDefault(degree1, 0),
            degreeRank.getOrDefault(degree2, 0)
        );
    }

    @Override
    public List<JobSearchResponse> getSavedJobs(Long jobSeekerId) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectById(jobSeekerId);
        if (jobSeeker.getSavedJobs() != null && !jobSeeker.getSavedJobs().isEmpty()) {
            List<Long> jobIds = jobSeeker.getSavedJobs();
            return jobDescriptionMapper.queryByIds(jobIds);
        }
        return Collections.emptyList();
    }

    @Override
    public void saveJob(Long jobSeekerId, Long jobId) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectById(jobSeekerId);
        if (jobSeeker == null) {
            jobSeeker = new JobSeekerDO();
            jobSeeker.setId(jobSeekerId);
            jobSeeker.setSavedJobs(Collections.singletonList(jobId));
            jobSeekerMapper.insert(jobSeeker);
            return;
        }

        List<Long> jobs = jobSeeker.getSavedJobs();
        if (jobs == null || jobs.isEmpty()) {
            jobs = Collections.singletonList(jobId);
        } else {
            jobs.add(jobId);
        }
        jobSeeker.setSavedJobs(jobs);
        jobSeekerMapper.updateById(jobSeeker);
    }

    @Override
    public void applyJob(Long jobSeekerId, Long jobId) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectById(jobSeekerId);
        if (jobSeeker == null) {
            jobSeeker = new JobSeekerDO();
            jobSeeker.setId(jobSeekerId);
            jobSeeker.setAppliedJobs(Collections.singletonList(jobId));
            jobSeekerMapper.insert(jobSeeker);
            return;
        }

        List<Long> jobs = jobSeeker.getAppliedJobs();
        if (jobs == null || jobs.isEmpty()) {
            jobs = Collections.singletonList(jobId);
        } else {
            jobs.add(jobId);
        }
        jobSeeker.setAppliedJobs(jobs);
        jobSeekerMapper.updateById(jobSeeker);
    }

    @Resource
    private Map<String, ResumeParserService> resumeParserServices;
    @Resource
    private DeepSeekResumeParserServiceImpl defaultResumeParserService;
    
    @Value("${file.upload.path}")
    private String uploadPath;

    @Override
    public String uploadResume(Long jobSeekerId, MultipartFile file, String modelType) {
        try {
            // 1. 根据模型类型选择解析服务
            ResumeParserService parserService = resumeParserServices.getOrDefault(modelType + "ResumeParserServiceImpl", defaultResumeParserService);
            if (parserService == null) {
                throw new RuntimeException("不支持的模型类型: " + modelType);
            }
            ResumeDO resume = parserService.parseResume(file, modelType);
            
            // 2. 创建存储目录
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            
            // 3. 生成唯一文件名
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File dest = new File(uploadDir, fileName);
            
            // 4. 保存文件
            file.transferTo(dest);
            
            // 5. 更新简历文件路径并保存到数据库
            resume.setFilePath(dest.getAbsolutePath());
            resume.setJobSeekerId(jobSeekerId);
            // 保存resume到数据库
            resumeMapper.insert(resume);
            
            return dest.getAbsolutePath();
        } catch (Exception e) {
            throw new RuntimeException("简历上传失败", e);
        }
    }

    @Override
    public PageResult<JobSeekerDO> getJobSeekerPage(JobSeekerPageReqVO pageReqVO) {
        return jobSeekerMapper.selectPage(pageReqVO, new QueryWrapperX<JobSeekerDO>()
            .likeIfPresent("mobile", pageReqVO.getMobile())
            .likeIfPresent("email", pageReqVO.getEmail())
            .eqIfPresent("status", pageReqVO.getStatus()));
    }

    @Override
    public JobSeekerDO getJobSeeker(Long id) {
        return jobSeekerMapper.selectById(id);
    }

    @Override
    public void updateJobSeeker(JobSeekerDO jobSeeker) {
        jobSeekerMapper.updateById(jobSeeker);
    }

    @Override
    public List<JobSearchResponse> getAppliedJobs(Long jobSeekerId) {
        JobSeekerDO jobSeeker = jobSeekerMapper.selectById(jobSeekerId);
        if (jobSeeker.getAppliedJobs() != null && !jobSeeker.getAppliedJobs().isEmpty()) {
            List<Long> jobIds = jobSeeker.getAppliedJobs();
            return jobDescriptionMapper.queryByIds(jobIds);
        }
        return Collections.emptyList();
    }

    @Override
    public String getResumePath(Long jobSeekerId) {
        ResumeDO resume = resumeMapper.selectByJobSeekerId(jobSeekerId);
        if (resume == null || resume.getFilePath() == null) {
            throw new RuntimeException("未找到简历文件");
        }
        return resume.getFilePath();
    }
}
