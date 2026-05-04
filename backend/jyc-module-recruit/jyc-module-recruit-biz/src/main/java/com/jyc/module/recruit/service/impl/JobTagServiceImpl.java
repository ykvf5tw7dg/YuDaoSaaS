package com.jyc.module.recruit.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagPageReqVO;
import com.jyc.module.recruit.controller.admin.vo.jobtag.JobTagUpdateReqVO;
import com.jyc.module.recruit.convert.JobTagConvert;
import com.jyc.module.recruit.dal.dataobject.JobTagDO;
import com.jyc.module.recruit.dal.mysql.JobTagMapper;
import com.jyc.module.recruit.dal.mysql.JobTagRelationMapper;
import com.jyc.module.recruit.service.JobTagService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.*;

/**
 * 职位标签 Service 实现类
 */
@Service
@Validated
public class JobTagServiceImpl implements JobTagService {

    @Resource
    private JobTagMapper jobTagMapper;

    @Resource
    private JobTagRelationMapper jobTagRelationMapper;

    @Override
    public Long createTag(JobTagCreateReqVO createReqVO) {
        // 校验名称唯一
        validateTagNameUnique(null, createReqVO.getName());
        // 插入
        JobTagDO tag = JobTagConvert.INSTANCE.convert(createReqVO);
        // 默认颜色
        if (tag.getColor() == null || tag.getColor().isEmpty()) {
            tag.setColor("#409EFF");
        }
        // 手动设置必要字段
        tag.setCreateTime(LocalDateTime.now());
        tag.setCreator("1");
        tag.setTenantId(TenantContextHolder.getTenantId());
        tag.setDeleted(false);
        jobTagMapper.insert(tag);
        // 返回
        return tag.getId();
    }

    @Override
    public void updateTag(JobTagUpdateReqVO updateReqVO) {
        // 校验存在
        validateTagExists(updateReqVO.getId());
        // 校验名称唯一
        validateTagNameUnique(updateReqVO.getId(), updateReqVO.getName());
        // 更新
        JobTagDO updateObj = JobTagConvert.INSTANCE.convert(updateReqVO);
        // 手动设置必要字段
        updateObj.setUpdateTime(LocalDateTime.now());
        updateObj.setUpdater("1");
        jobTagMapper.updateById(updateObj);
    }

    @Override
    public void deleteTag(Long id) {
        // 校验存在
        validateTagExists(id);
        // 校验标签下是否有职位
        validateTagHasJob(id);
        // 删除标签关联
        jobTagRelationMapper.deleteByTagId(id);
        // 删除标签
        jobTagMapper.deleteById(id);
    }

    private void validateTagExists(Long id) {
        if (jobTagMapper.selectById(id) == null) {
            throw exception(JOB_TAG_NOT_EXISTS);
        }
    }

    private void validateTagNameUnique(Long id, String name) {
        if (name == null || name.isEmpty()) {
            return;
        }
        LambdaQueryWrapper<JobTagDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(JobTagDO::getName, name);
        JobTagDO tag = jobTagMapper.selectOne(wrapper);
        if (tag == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的标签
        if (id == null) {
            throw exception(JOB_TAG_NAME_EXISTS);
        }
        if (!tag.getId().equals(id)) {
            throw exception(JOB_TAG_NAME_EXISTS);
        }
    }

    private void validateTagHasJob(Long id) {
        List<Integer> jobIds = jobTagRelationMapper.selectJobIdsByTagId(id);
        if (CollUtil.isNotEmpty(jobIds)) {
            throw exception(JOB_TAG_HAS_JOB);
        }
    }

    @Override
    public JobTagDO getTag(Long id) {
        return jobTagMapper.selectById(id);
    }

    @Override
    public List<JobTagDO> getTagList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return ListUtil.empty();
        }
        return jobTagMapper.selectBatchIds(ids);
    }

    @Override
    public PageResult<JobTagDO> getTagPage(JobTagPageReqVO pageReqVO) {
        LambdaQueryWrapper<JobTagDO> wrapper = new LambdaQueryWrapper<>();
        // 标签名称筛选（模糊匹配）
        if (pageReqVO.getName() != null && !pageReqVO.getName().isEmpty()) {
            wrapper.like(JobTagDO::getName, pageReqVO.getName());
        }
        // 标签类型筛选（模糊匹配，支持多类型筛选）
        if (pageReqVO.getTagType() != null && !pageReqVO.getTagType().isEmpty()) {
            wrapper.like(JobTagDO::getTagType, pageReqVO.getTagType());
        }
        wrapper.orderByDesc(JobTagDO::getCreateTime);
        Page<JobTagDO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        Page<JobTagDO> result = jobTagMapper.selectPage(page, wrapper);
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<JobTagDO> getTagList() {
        LambdaQueryWrapper<JobTagDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(JobTagDO::getCreateTime);
        return jobTagMapper.selectList(wrapper);
    }
}