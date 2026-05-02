package com.jyc.module.recruit.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.config.OssConfig;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplatePageReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateUpdateReqVO;
import com.jyc.module.recruit.convert.PosterTemplateConvert;
import com.jyc.module.recruit.dal.dataobject.PosterTemplateDO;
import com.jyc.module.recruit.dal.mysql.PosterTemplateMapper;
import com.jyc.module.recruit.service.OssService;
import com.jyc.module.recruit.service.PosterTemplateService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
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

    @Resource
    private OssService ossService;

    @Resource
    private OssConfig ossConfig;

    @Override
    public String uploadBackground(MultipartFile file) throws IOException {
        return ossService.uploadFile(file, ossConfig.getPosterFolder());
    }

    @Override
    public byte[] getBackgroundImage(String objectName) throws IOException {
        return ossService.downloadFile(objectName, ossConfig.getPosterFolder());
    }

    @Override
    public Long createTemplate(PosterTemplateCreateReqVO createReqVO) {
        validateTemplateIdUnique(null, createReqVO.getTemplateId());
        PosterTemplateDO template = PosterTemplateConvert.INSTANCE.convert(createReqVO);
        template.setBackgroundValue(extractObjectName(template.getBackgroundValue()));
        if (template.getStatus() == null) {
            template.setStatus(true);
        }
        template.setCreateTime(LocalDateTime.now());
        template.setCreator("1");
        template.setTenantId(TenantContextHolder.getTenantId());
        template.setDeleted(false);
        posterTemplateMapper.insert(template);
        return template.getId();
    }

    @Override
    public void updateTemplate(PosterTemplateUpdateReqVO updateReqVO) {
        validateTemplateExists(updateReqVO.getId());
        validateTemplateIdUnique(updateReqVO.getId(), updateReqVO.getTemplateId());
        PosterTemplateDO updateObj = PosterTemplateConvert.INSTANCE.convert(updateReqVO);
        updateObj.setBackgroundValue(extractObjectName(updateObj.getBackgroundValue()));
        updateObj.setUpdateTime(LocalDateTime.now());
        updateObj.setUpdater("1");
        posterTemplateMapper.updateById(updateObj);
    }

    @Override
    public void deleteTemplate(Long id) {
        validateTemplateExists(id);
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
        if (id == null) {
            throw exception(POSTER_TEMPLATE_ID_EXISTS);
        }
        if (!template.getId().equals(id)) {
            throw exception(POSTER_TEMPLATE_ID_EXISTS);
        }
    }

    @Override
    public PosterTemplateDO getTemplate(Long id) {
        PosterTemplateDO template = posterTemplateMapper.selectById(id);
        if (template != null) {
            template.setBackgroundValue(buildBackgroundUrl(template.getBackgroundValue()));
        }
        return template;
    }

    @Override
    public PosterTemplateDO getTemplateByTemplateId(String templateId) {
        LambdaQueryWrapper<PosterTemplateDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PosterTemplateDO::getTemplateId, templateId);
        PosterTemplateDO template = posterTemplateMapper.selectOne(wrapper);
        if (template != null) {
            template.setBackgroundValue(buildBackgroundUrl(template.getBackgroundValue()));
        }
        return template;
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
        result.getRecords().forEach(t -> t.setBackgroundValue(buildBackgroundUrl(t.getBackgroundValue())));
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<PosterTemplateDO> getActiveTemplateList() {
        LambdaQueryWrapper<PosterTemplateDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PosterTemplateDO::getStatus, true);
        wrapper.orderByDesc(PosterTemplateDO::getCreateTime);
        List<PosterTemplateDO> list = posterTemplateMapper.selectList(wrapper);
        list.forEach(t -> t.setBackgroundValue(buildBackgroundUrl(t.getBackgroundValue())));
        return list;
    }

    @Override
    public PosterTemplateDO toggleStatus(Long id) {
        PosterTemplateDO template = validateTemplateExistsAndGet(id);
        template.setStatus(!template.getStatus());
        template.setUpdateTime(LocalDateTime.now());
        template.setUpdater("1");
        posterTemplateMapper.updateById(template);
        template.setBackgroundValue(buildBackgroundUrl(template.getBackgroundValue()));
        return template;
    }

    private PosterTemplateDO validateTemplateExistsAndGet(Long id) {
        PosterTemplateDO template = posterTemplateMapper.selectById(id);
        if (template == null) {
            throw exception(POSTER_TEMPLATE_NOT_EXISTS);
        }
        return template;
    }

    private static final String BACKGROUND_IMAGE_URL_PREFIX = "/recruit-api/poster-template/background-image?name=";

    private String extractObjectName(String backgroundValue) {
        if (backgroundValue == null || backgroundValue.startsWith("#")) {
            return backgroundValue;
        }
        String posterPrefix = ossService.getFolderUrl(ossConfig.getPosterFolder());
        if (backgroundValue.startsWith(posterPrefix)) {
            return StrUtil.removePrefix(backgroundValue, posterPrefix);
        }
        if (backgroundValue.startsWith(BACKGROUND_IMAGE_URL_PREFIX)) {
            return StrUtil.removePrefix(backgroundValue, BACKGROUND_IMAGE_URL_PREFIX);
        }
        return backgroundValue;
    }

    private String buildBackgroundUrl(String backgroundValue) {
        if (backgroundValue == null || backgroundValue.startsWith("#") || backgroundValue.startsWith("http")) {
            return backgroundValue;
        }
        return BACKGROUND_IMAGE_URL_PREFIX + backgroundValue;
    }
}