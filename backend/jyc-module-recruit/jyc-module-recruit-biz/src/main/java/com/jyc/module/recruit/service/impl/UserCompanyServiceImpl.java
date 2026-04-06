package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.controller.admin.dto.request.UserCompanyCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.UserCompanyPageRequest;
import com.jyc.module.recruit.controller.admin.dto.response.UserCompanyResponse;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.dal.dataobject.JobSeekerDO;
import com.jyc.module.recruit.dal.dataobject.UserCompanyDO;
import com.jyc.module.recruit.dal.mysql.CompanyInfoMapper;
import com.jyc.module.recruit.dal.mysql.JobSeekerMapper;
import com.jyc.module.recruit.dal.mysql.UserCompanyMapper;
import com.jyc.module.recruit.service.UserCompanyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.*;

/**
 * 用户-公司关联 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserCompanyServiceImpl implements UserCompanyService {

    private final UserCompanyMapper userCompanyMapper;
    private final JobSeekerMapper jobSeekerMapper;
    private final CompanyInfoMapper companyInfoMapper;

    /**
     * 角色名称映射
     */
    private static final Map<String, String> ROLE_NAME_MAP = new HashMap<>();
    static {
        ROLE_NAME_MAP.put("owner", "企业所有者");
        ROLE_NAME_MAP.put("hr", "HR");
        ROLE_NAME_MAP.put("employee", "普通员工");
    }

    @Override
    public PageResult<UserCompanyResponse> getMembersByCompanyId(Integer companyId, UserCompanyPageRequest request) {
        // 查询关联记录
        List<UserCompanyDO> userCompanyList = userCompanyMapper.selectByCompanyId(companyId);

        if (userCompanyList.isEmpty()) {
            return new PageResult<>(Collections.emptyList(), 0L);
        }

        // 提取用户ID列表
        List<Integer> userIds = userCompanyList.stream()
                .map(UserCompanyDO::getUserId)
                .collect(Collectors.toList());

        // 批量查询用户信息
        Map<Integer, JobSeekerDO> userMap = new HashMap<>();
        if (!userIds.isEmpty()) {
            List<JobSeekerDO> users = jobSeekerMapper.selectBatchIds(userIds);
            userMap = users.stream()
                    .collect(Collectors.toMap(JobSeekerDO::getId, user -> user));
        }

        // 查询公司信息
        CompanyInfoDO company = companyInfoMapper.selectById(companyId);
        String companyName = company != null ? company.getCompanyName() : "";

        // 组装响应
        Map<Integer, JobSeekerDO> finalUserMap = userMap;
        List<UserCompanyResponse> responseList = userCompanyList.stream()
                .map(uc -> {
                    UserCompanyResponse response = new UserCompanyResponse();
                    response.setId(uc.getId());
                    response.setUserId(uc.getUserId());
                    response.setCompanyId(uc.getCompanyId());
                    response.setRole(uc.getRole());
                    response.setRoleName(ROLE_NAME_MAP.getOrDefault(uc.getRole(), uc.getRole()));
                    response.setIsDefault(uc.getIsDefault());
                    response.setStatus(uc.getStatus());
                    response.setCreateTime(uc.getCreateTime());
                    response.setCompanyName(companyName);

                    // 填充用户信息
                    JobSeekerDO user = finalUserMap.get(uc.getUserId());
                    if (user != null) {
                        response.setUsername(user.getUsername());
                        response.setPhone(user.getPhone());
                        response.setEmail(user.getEmail());
                        response.setAvatar(user.getAvatar());
                        response.setUserStatus(user.getStatus());
                    }

                    return response;
                })
                .collect(Collectors.toList());

        // 分页处理
        int pageNo = request.getPageNo() != null ? request.getPageNo() : 1;
        int pageSize = request.getPageSize() != null ? request.getPageSize() : 10;
        int total = responseList.size();
        int fromIndex = (pageNo - 1) * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, total);

        List<UserCompanyResponse> pagedList = fromIndex < total
                ? responseList.subList(fromIndex, toIndex)
                : Collections.emptyList();

        return new PageResult<>(pagedList, (long) total);
    }

    @Override
    @Transactional
    public void addMember(UserCompanyCreateRequest request) {
        JobSeekerDO user = jobSeekerMapper.selectById(request.getUserId());
        if (user == null || user.getDeleted() == 1) {
            throw new ServiceException(USER_NOT_FOUND);
        }

        CompanyInfoDO company = companyInfoMapper.selectById(request.getCompanyId());
        if (company == null || company.getDeleted() == 1) {
            throw new ServiceException(COMPANY_NOT_FOUND);
        }

        boolean exists = userCompanyMapper.existsByUserIdAndCompanyId(request.getUserId(), request.getCompanyId());
        if (exists) {
            throw new ServiceException(USER_COMPANY_EXISTS);
        }

        UserCompanyDO userCompany = new UserCompanyDO();
        userCompany.setUserId(request.getUserId());
        userCompany.setCompanyId(request.getCompanyId());
        userCompany.setRole(request.getRole() != null ? request.getRole() : "employee");
        userCompany.setIsDefault(request.getIsDefault() != null ? request.getIsDefault() : false);
        userCompany.setStatus(1);
        userCompany.setCreateTime(LocalDateTime.now());

        userCompanyMapper.insert(userCompany);
        log.info("添加公司成员: companyId={}, userId={}, role={}", request.getCompanyId(), request.getUserId(), userCompany.getRole());
    }

    @Override
    @Transactional
    public void removeMember(Integer userId, Integer companyId) {
        int deleted = userCompanyMapper.deleteByUserIdAndCompanyId(userId, companyId);
        if (deleted == 0) {
            throw new ServiceException(RELATION_NOT_FOUND);
        }
        log.info("解除成员绑定: companyId={}, userId={}", companyId, userId);
    }

    @Override
    public PageResult<JobSeekerDO> searchUsers(String keyword, Integer companyId, Integer pageNo, Integer pageSize) {
        // 查询已关联该公司的用户ID列表
        List<UserCompanyDO> existingRelations = userCompanyMapper.selectByCompanyId(companyId);
        Set<Integer> excludeUserIds = existingRelations.stream()
                .map(UserCompanyDO::getUserId)
                .collect(Collectors.toSet());

        // 构建查询条件
        LambdaQueryWrapper<JobSeekerDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(JobSeekerDO::getDeleted, 0);

        // 关键词搜索
        if (StringUtils.hasText(keyword)) {
            queryWrapper.and(wrapper -> wrapper
                    .like(JobSeekerDO::getUsername, keyword)
                    .or()
                    .like(JobSeekerDO::getPhone, keyword)
                    .or()
                    .like(JobSeekerDO::getEmail, keyword)
            );
        }

        // 排除已关联的用户
        if (!excludeUserIds.isEmpty()) {
            queryWrapper.notIn(JobSeekerDO::getId, excludeUserIds);
        }

        // 分页查询
        Page<JobSeekerDO> page = new Page<>(pageNo, pageSize);
        Page<JobSeekerDO> result = jobSeekerMapper.selectPage(page, queryWrapper);

        return new PageResult<>(result.getRecords(), result.getTotal());
    }
}