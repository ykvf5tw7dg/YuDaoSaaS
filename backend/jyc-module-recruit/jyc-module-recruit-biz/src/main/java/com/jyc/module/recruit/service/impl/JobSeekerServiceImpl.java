package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.controller.admin.dto.request.UserPageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.UserSendMessageRequest;
import com.jyc.module.recruit.controller.admin.dto.response.JobSeekerWithResumeResponse;
import com.jyc.module.recruit.controller.admin.dto.response.UserResponse;
import com.jyc.module.recruit.convert.JobSeekerConverter;
import com.jyc.module.recruit.dal.dataobject.JobSeekerDO;
import com.jyc.module.recruit.dal.dataobject.MessageDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.mysql.JobSeekerMapper;
import com.jyc.module.recruit.service.JobSeekerService;
import com.jyc.module.recruit.service.MessageService;
import com.jyc.module.recruit.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserNickname;
import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.USER_NOT_FOUND;

/**
 * 求职者 Service 实现
 */
@Service
@RequiredArgsConstructor
public class JobSeekerServiceImpl extends ServiceImpl<JobSeekerMapper, JobSeekerDO> implements JobSeekerService {
    
    private final MessageService messageService;
    private final ResumeService resumeService;
    
    @Override
    public List<JobSeekerDO> getAllUsers() {
        return this.lambdaQuery()
                .eq(JobSeekerDO::getDeleted, 0)
                .orderByDesc(JobSeekerDO::getCreateTime)
                .list();
    }
    
    @Override
    public PageResult<JobSeekerWithResumeResponse> getUsersPaginated(UserPageRequest request) {
        // 1. 查询求职者分页数据
        Page<JobSeekerDO> pageParam = new Page<>(request.getPageNo(), request.getPageSize());
        LambdaQueryWrapper<JobSeekerDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(JobSeekerDO::getDeleted, 0);
        
        // 添加查询条件
        // 用户名或昵称查询
        if (request.getUsername() != null && !request.getUsername().isEmpty()) {
            wrapper.like(JobSeekerDO::getUsername, request.getUsername());
        }
        if (request.getNickname() != null && !request.getNickname().isEmpty()) {
            wrapper.like(JobSeekerDO::getUsername, request.getNickname());
        }
        // 手机号查询（支持phone和mobile字段）
        if (request.getPhone() != null && !request.getPhone().isEmpty()) {
            wrapper.like(JobSeekerDO::getPhone, request.getPhone());
        }
        if (request.getMobile() != null && !request.getMobile().isEmpty()) {
            wrapper.like(JobSeekerDO::getPhone, request.getMobile());
        }
        if (request.getEmail() != null && !request.getEmail().isEmpty()) {
            wrapper.like(JobSeekerDO::getEmail, request.getEmail());
        }
        if (request.getStatus() != null) {
            wrapper.eq(JobSeekerDO::getStatus, request.getStatus());
        }
        
        wrapper.orderByDesc(JobSeekerDO::getCreateTime);
        IPage<JobSeekerDO> userPage = this.page(pageParam, wrapper);
        
        List<JobSeekerDO> jobSeekerList = userPage.getRecords();
        long total = userPage.getTotal();
        
        if (jobSeekerList.isEmpty()) {
            return new PageResult<>(new ArrayList<>(), total);
        }
        
        // 2. 获取所有求职者ID
        List<Integer> jobSeekerIds = jobSeekerList.stream()
                .map(JobSeekerDO::getId)
                .collect(Collectors.toList());
        
        // 3. 批量查询每个求职者关联的最新简历（通过recruitUserId关联）
        Map<Integer, ResumeDO> resumeMap = getLatestResumesByRecruitUserIds(jobSeekerIds);
        
        // 4. 构建响应列表
        List<JobSeekerWithResumeResponse> responseList = new ArrayList<>();
        for (JobSeekerDO jobSeeker : jobSeekerList) {
            ResumeDO resume = resumeMap.get(jobSeeker.getId());
            JobSeekerWithResumeResponse response = convertToJobSeekerWithResumeResponse(jobSeeker, resume);
            responseList.add(response);
        }
        
        return new PageResult<>(responseList, total);
    }
    
    @Override
    public JobSeekerDO getUserById(Integer userId) {
        return this.lambdaQuery()
                .eq(JobSeekerDO::getId, userId)
                .eq(JobSeekerDO::getDeleted, 0)
                .one();
    }
    
    @Override
    public UserResponse getUserDetail(Integer userId) {
        JobSeekerDO jobSeekerDO = getUserById(userId);
        if (jobSeekerDO == null) {
            return null;
        }
        return JobSeekerConverter.INSTANCE.convert(jobSeekerDO);
    }
    
    @Override
    @Transactional
    public boolean sendMessage(UserSendMessageRequest request) {
        JobSeekerDO jobSeekerDO = getUserById(request.getUserId());
        if (jobSeekerDO == null) {
            throw new ServiceException(USER_NOT_FOUND);
        }
        
        MessageDO messageDO = new MessageDO();
        messageDO.setUserId(request.getUserId());
        messageDO.setTitle(request.getTitle());
        messageDO.setContent(request.getContent());
        messageDO.setMessageType(request.getMessageType());
        messageDO.setStatus(0);
        messageDO.setRelatedId(request.getRelatedId());
        messageDO.setCreator(getLoginUserNickname());
        messageDO.setDeleted(0);
        messageDO.setTenantId(jobSeekerDO.getTenantId());
        
        MessageDO savedMessage = messageService.createMessage(messageDO);
        return savedMessage != null;
    }
    
    @Override
    @Transactional
    public boolean enableUser(Integer userId) {
        JobSeekerDO jobSeekerDO = getUserById(userId);
        if (jobSeekerDO == null) {
            return false;
        }
        
        jobSeekerDO.setStatus(1); // 正常
        jobSeekerDO.setUpdater(getLoginUserNickname());
        jobSeekerDO.setUpdateTime(LocalDateTime.now());
        return this.updateById(jobSeekerDO);
    }
    
    @Override
    @Transactional
    public boolean disableUser(Integer userId) {
        JobSeekerDO jobSeekerDO = getUserById(userId);
        if (jobSeekerDO == null) {
            return false;
        }
        
        jobSeekerDO.setStatus(0); // 禁用
        jobSeekerDO.setUpdater(getLoginUserNickname());
        jobSeekerDO.setUpdateTime(LocalDateTime.now());
        return this.updateById(jobSeekerDO);
    }

    /**
     * 根据求职者ID列表获取每个求职者最新的简历
     */
    private Map<Integer, ResumeDO> getLatestResumesByRecruitUserIds(List<Integer> recruitUserIds) {
        if (recruitUserIds.isEmpty()) {
            return new java.util.HashMap<>();
        }
        
        // 查询所有关联的简历，按recruitUserId分组，每个用户取最新的简历
        List<ResumeDO> allResumes = resumeService.getResumesByRecruitUserIds(recruitUserIds);
        
        // 按recruitUserId分组，每个用户取第一条（最新的）简历
        return allResumes.stream()
                .collect(Collectors.toMap(
                        ResumeDO::getRecruitUserId,
                        resume -> resume,
                        (existing, replacement) -> existing // 如果有多条，保留第一条（最新的）
                ));
    }

    /**
     * 将JobSeekerDO转换为JobSeekerWithResumeResponse
     */
    private JobSeekerWithResumeResponse convertToJobSeekerWithResumeResponse(JobSeekerDO jobSeeker, ResumeDO resume) {
        JobSeekerWithResumeResponse response = new JobSeekerWithResumeResponse();
        
        response.setId(jobSeeker.getId());
        response.setUsername(jobSeeker.getUsername());
        response.setPhone(jobSeeker.getPhone());
        response.setEmail(jobSeeker.getEmail());
        response.setAvatar(jobSeeker.getAvatar());
        response.setStatus(jobSeeker.getStatus());
        response.setStatusDesc(jobSeeker.getStatus() == 1 ? "正常" : "禁用");
        response.setCreator(jobSeeker.getCreator());
        response.setCreateTime(jobSeeker.getCreateTime());
        response.setUpdater(jobSeeker.getUpdater());
        response.setUpdateTime(jobSeeker.getUpdateTime());
        response.setTenantId(jobSeeker.getTenantId());
        
        // 设置简历信息
        if (resume != null) {
            response.setResumeId(resume.getId());
            response.setUsername(resume.getName());
            response.setPhone(resume.getPhone());
            response.setEmail(resume.getEmail());
            response.setAppliedPosition(resume.getAppliedPosition());
            response.setGraduateSchool(resume.getGraduateSchool());
            response.setEducationLevel(resume.getEducationLevel());
            response.setMajor(resume.getMajor());
            response.setResumeAttachment(resume.getResumeAttachment());
        }
        
        return response;
    }
}
