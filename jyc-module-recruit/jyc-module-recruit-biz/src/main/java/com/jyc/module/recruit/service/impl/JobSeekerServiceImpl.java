package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.controller.admin.dto.request.UserPageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.UserSendMessageRequest;
import com.jyc.module.recruit.controller.admin.dto.response.UserResponse;
import com.jyc.module.recruit.convert.JobSeekerConverter;
import com.jyc.module.recruit.dal.dataobject.JobSeekerDO;
import com.jyc.module.recruit.dal.dataobject.MessageDO;
import com.jyc.module.recruit.dal.mysql.JobSeekerMapper;
import com.jyc.module.recruit.service.JobSeekerService;
import com.jyc.module.recruit.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 求职者 Service 实现
 */
@Service
@RequiredArgsConstructor
public class JobSeekerServiceImpl extends ServiceImpl<JobSeekerMapper, JobSeekerDO> implements JobSeekerService {
    
    private final MessageService messageService;
    
    @Override
    public List<JobSeekerDO> getAllUsers() {
        return this.lambdaQuery()
                .eq(JobSeekerDO::getDeleted, 0)
                .orderByDesc(JobSeekerDO::getCreateTime)
                .list();
    }
    
    @Override
    public PageResult<JobSeekerDO> getUsersPaginated(UserPageRequest request) {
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
        
        return new PageResult<>(userPage.getRecords(), userPage.getTotal());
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
        // 验证用户是否存在
        JobSeekerDO jobSeekerDO = getUserById(request.getUserId());
        if (jobSeekerDO == null) {
            throw new RuntimeException("用户不存在");
        }
        
        // 创建消息
        MessageDO messageDO = new MessageDO();
        messageDO.setUserId(request.getUserId());
        messageDO.setTitle(request.getTitle());
        messageDO.setContent(request.getContent());
        messageDO.setMessageType(request.getMessageType());
        messageDO.setStatus(0); // 未读
        messageDO.setRelatedId(request.getRelatedId());
        messageDO.setCreator("admin");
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
        jobSeekerDO.setUpdater("admin");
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
        jobSeekerDO.setUpdater("admin");
        jobSeekerDO.setUpdateTime(LocalDateTime.now());
        return this.updateById(jobSeekerDO);
    }
}
