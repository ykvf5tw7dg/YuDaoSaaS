package com.jyc.module.recruit.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplatePageReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateUpdateReqVO;
import com.jyc.module.recruit.convert.PosterTemplateConvert;
import com.jyc.module.recruit.dal.dataobject.PosterTemplateDO;
import com.jyc.module.recruit.dal.mysql.PosterTemplateMapper;
import com.jyc.module.recruit.service.PosterTemplateService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.*;

/**
 * 海报模板 Service 实现类
 */
@Service
@Validated
public class PosterTemplateServiceImpl implements PosterTemplateService {

    @Resource
    private PosterTemplateMapper posterTemplateMapper;

    @Override
    public Long createTemplate(PosterTemplateCreateReqVO createReqVO) {
        // 校验templateId唯一
        validateTemplateIdUnique(null, createReqVO.getTemplateId());
        // 插入
        PosterTemplateDO template = PosterTemplateConvert.INSTANCE.convert(createReqVO);
        // 设置默认值
        if (template.getStatus() == null) {
            template.setStatus(true);
        }
        template.setCreateTime(LocalDateTime.now());
        template.setCreator("1");
        template.setTenantId(TenantContextHolder.getTenantId());
        template.setDeleted(false);
        posterTemplateMapper.insert(template);
        // 返回
        return template.getId();
    }

    @Override
    public void updateTemplate(PosterTemplateUpdateReqVO updateReqVO) {
        // 校验存在
        validateTemplateExists(updateReqVO.getId());
        // 校验templateId唯一
        validateTemplateIdUnique(updateReqVO.getId(), updateReqVO.getTemplateId());
        // 更新
        PosterTemplateDO updateObj = PosterTemplateConvert.INSTANCE.convert(updateReqVO);
        updateObj.setUpdateTime(LocalDateTime.now());
        updateObj.setUpdater("1");
        posterTemplateMapper.updateById(updateObj);
    }

    @Override
    public void deleteTemplate(Long id) {
        // 校验存在
        validateTemplateExists(id);
        // 删除
        posterTemplateMapper.deleteById(id);
    }

    private void validateTemplateExists(Long id) {
        if (posterTemplateMapper.selectById(id) == null) {
            throw exception(POSTER_TEMPLATE_NOT_EXISTS);
        }
    }

    private void validateTemplateIdUnique(Long id, String templateId) {
        if (templateId == null || templateId.isEmpty()) {
            return;
        }
        LambdaQueryWrapper<PosterTemplateDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PosterTemplateDO::getTemplateId, templateId);
        PosterTemplateDO template = posterTemplateMapper.selectOne(wrapper);
        if (template == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的模板
        if (id == null) {
            throw exception(POSTER_TEMPLATE_ID_EXISTS);
        }
        if (!template.getId().equals(id)) {
            throw exception(POSTER_TEMPLATE_ID_EXISTS);
        }
    }

    @Override
    public PosterTemplateDO getTemplate(Long id) {
        return posterTemplateMapper.selectById(id);
    }

    @Override
    public PosterTemplateDO getTemplateByTemplateId(String templateId) {
        LambdaQueryWrapper<PosterTemplateDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PosterTemplateDO::getTemplateId, templateId);
        return posterTemplateMapper.selectOne(wrapper);
    }

    @Override
    public PageResult<PosterTemplateDO> getTemplatePage(PosterTemplatePageReqVO pageReqVO) {
        LambdaQueryWrapper<PosterTemplateDO> wrapper = new LambdaQueryWrapper<>();
        if (pageReqVO.getName() != null && !pageReqVO.getName().isEmpty()) {
            wrapper.like(PosterTemplateDO::getName, pageReqVO.getName());
        }
        if (pageReqVO.getStatus() != null) {
            wrapper.eq(PosterTemplateDO::getStatus, pageReqVO.getStatus());
        }
        wrapper.orderByDesc(PosterTemplateDO::getCreateTime);
        Page<PosterTemplateDO> page = new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize());
        Page<PosterTemplateDO> result = posterTemplateMapper.selectPage(page, wrapper);
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<PosterTemplateDO> getActiveTemplateList() {
        LambdaQueryWrapper<PosterTemplateDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PosterTemplateDO::getStatus, true);
        wrapper.orderByDesc(PosterTemplateDO::getCreateTime);
        return posterTemplateMapper.selectList(wrapper);
    }

    @Override
    public PosterTemplateDO toggleStatus(Long id) {
        // 校验存在
        PosterTemplateDO template = validateTemplateExistsAndGet(id);
        // 切换状态
        template.setStatus(!template.getStatus());
        template.setUpdateTime(LocalDateTime.now());
        template.setUpdater("1");
        posterTemplateMapper.updateById(template);
        return template;
    }

    private PosterTemplateDO validateTemplateExistsAndGet(Long id) {
        PosterTemplateDO template = posterTemplateMapper.selectById(id);
        if (template == null) {
            throw exception(POSTER_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }
}