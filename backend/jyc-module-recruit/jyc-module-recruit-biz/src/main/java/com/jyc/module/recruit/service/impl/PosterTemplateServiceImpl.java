package com.jyc.module.recruit.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.config.ImageGenerationProperties;
import com.jyc.module.recruit.config.OssConfig;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterGenerateReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplatePageReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateUpdateReqVO;
import com.jyc.module.recruit.convert.PosterTemplateConvert;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.dal.dataobject.PosterTemplateDO;
import com.jyc.module.recruit.dal.mysql.PosterTemplateMapper;
import com.jyc.module.recruit.dto.JobRequirementWithCompanyDTO;
import com.jyc.module.recruit.client.WanImageClient;
import com.jyc.module.recruit.client.HunyuanImageClient;
import com.jyc.module.recruit.service.JobRequirementService;
import com.jyc.module.recruit.service.OssService;
import com.jyc.module.recruit.service.PosterTemplateService;
import com.jyc.module.recruit.util.PosterDrawUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.*;

/**
 * 海报模板 Service 实现类
 */
@Slf4j
@Service
@Validated
public class PosterTemplateServiceImpl implements PosterTemplateService {

    @Resource
    private PosterTemplateMapper posterTemplateMapper;

    @Resource
    private OssService ossService;

    @Resource
    private OssConfig ossConfig;

    @Resource
    private ImageGenerationProperties imageGenerationProperties;

    @Resource
    private WanImageClient wanImageClient;

    @Resource
    private HunyuanImageClient hunyuanImageClient;

    @Resource
    @Lazy
    private JobRequirementService jobRequirementService;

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

    private static final String GENERATED_POSTER_URL_PREFIX = "/recruit-api/poster-template/generated-poster-image?name=";

    private String buildGeneratedPosterUrl(String objectName) {
        if (objectName == null || objectName.isEmpty()) {
            return null;
        }
        return GENERATED_POSTER_URL_PREFIX + objectName;
    }

    @Override
    public String generatePoster(@Valid PosterGenerateReqVO reqVO) {
        log.info("开始生成海报 - 职位ID: {}, 生成方式: {}", reqVO.getJobId(), reqVO.getGenerateType());

        // 1. 获取职位数据
        JobRequirementWithCompanyDTO jobWithCompany = jobRequirementService.getJobRequirementWithCompanyById(reqVO.getJobId().intValue());
        if (jobWithCompany == null) {
            log.error("职位不存在 - ID: {}", reqVO.getJobId());
            throw exception(JOB_REQUIREMENT_NOT_FOUND);
        }

        // 转换为 JobRequirementDO（海报绘制工具需要）
        JobRequirementDO job = convertToJobRequirementDO(jobWithCompany);

        // 2. 根据生成方式选择不同的生成逻辑
        String generateType = reqVO.getGenerateType();
        String posterUrl;

        if ("template".equals(generateType)) {
            // 使用模板绘制海报
            posterUrl = generatePosterFromTemplate(job, reqVO.getTemplateId());

        } else if ("ai".equals(generateType)) {
            // 使用AI生成海报
            posterUrl = generatePosterFromAI(job, reqVO, jobWithCompany);

        } else {
            log.error("不支持的生成方式: {}", generateType);
            throw new RuntimeException("不支持的生成方式: " + generateType);
        }

        log.info("海报生成成功 - URL: {}", posterUrl);
        return posterUrl;
    }

    /**
     * 使用模板绘制海报
     */
    private String generatePosterFromTemplate(JobRequirementDO job, Long templateId) {
        log.info("使用模板绘制海报 - 模板ID: {}", templateId);

        if (templateId == null) {
            log.error("模板ID为空");
            throw exception(POSTER_TEMPLATE_NOT_EXISTS);
        }

        // 获取模板
        PosterTemplateDO template = getTemplate(templateId);
        if (template == null) {
            log.error("模板不存在 - ID: {}", templateId);
            throw exception(POSTER_TEMPLATE_NOT_EXISTS);
        }

        // 预加载背景图片（从OSS直接读取）
        BufferedImage backgroundImage = null;
        if ("image".equals(template.getBackgroundType()) && template.getBackgroundValue() != null) {
            try {
                String backgroundValue = template.getBackgroundValue();
                String objectName = extractObjectName(backgroundValue);
                
                byte[] imageBytes = ossService.downloadFile(objectName, ossConfig.getPosterFolder());
                try (ByteArrayInputStream bais = new ByteArrayInputStream(imageBytes)) {
                    backgroundImage = javax.imageio.ImageIO.read(bais);
                }
            } catch (Exception e) {
                log.error("背景图片加载失败: {}", e.getMessage(), e);
            }
        }

        // 构建二维码内容（小程序职位详情链接）
        String qrcodeContent = imageGenerationProperties.buildJobDetailPageUrl(job.getId() != null ? job.getId().longValue() : null);
        log.debug("二维码内容: {}", qrcodeContent);

        // 绘制海报
        BufferedImage posterImage = PosterDrawUtil.drawPoster(template, job, qrcodeContent, backgroundImage);
        if (posterImage == null) {
            log.error("海报绘制失败");
            throw new RuntimeException("海报绘制失败");
        }

        // 转换为字节并上传到OSS
        byte[] posterBytes = PosterDrawUtil.posterToBytes(posterImage);
        if (posterBytes == null) {
            log.error("海报转换字节失败");
            throw new RuntimeException("海报处理失败");
        }

        String objectName = ossService.uploadImageBytes(posterBytes, "generated-posters/");
        return buildGeneratedPosterUrl(objectName);
    }

    /**
     * 使用AI生成海报
     */
    private String generatePosterFromAI(JobRequirementDO job, PosterGenerateReqVO reqVO, JobRequirementWithCompanyDTO jobWithCompany) {
        log.info("使用AI生成海报 - 提供商: {}", reqVO.getAiProvider());

        // 构建提示词
        String prompt = buildAIPosterPrompt(job, reqVO.getUserPrompt(), reqVO.getStylePreset(), jobWithCompany.getCompanyName());
        log.debug("AI生成提示词: {}", prompt);

        // 选择提供商（如果未指定，使用系统默认）
        String provider = reqVO.getAiProvider();
        if (provider == null || provider.isEmpty()) {
            provider = imageGenerationProperties.getProvider();
        }

        String imageUrl;
        switch (provider) {
            case "wan":
                imageUrl = wanImageClient.generateImage(prompt, reqVO.getImageSize());
                break;
            case "hunyuan":
                imageUrl = hunyuanImageClient.generateImage(prompt, null, null);
                break;
            default:
                log.error("不支持的AI提供商: {}", provider);
                throw new RuntimeException("不支持的AI提供商: " + provider);
        }

        return buildGeneratedPosterUrl(imageUrl);
    }

    /**
     * 构建AI生成海报的提示词
     */
    private String buildAIPosterPrompt(JobRequirementDO job, String userPrompt, String stylePreset, String companyName) {
        // 基础提示词（职位信息）
        String basePrompt = imageGenerationProperties.buildPosterPrompt(
                job.getPositionName(),
                job.getSalaryRange(),
                job.getWorkLocation(),
                companyName != null ? companyName : ""
        );

        // 风格预设补充
        String stylePrompt = "";
        if (stylePreset != null) {
            switch (stylePreset) {
                case "professional":
                    stylePrompt = "专业商务风格，蓝色或灰色调，简洁大气，适合企业招聘。";
                    break;
                case "creative":
                    stylePrompt = "创意活泼风格，色彩鲜艳，现代设计感，吸引年轻求职者。";
                    break;
                case "minimalist":
                    stylePrompt = "简约清新风格，白色或浅色背景，极简设计，注重文字排版。";
                    break;
            }
        }

        // 用户自定义提示词
        String customPrompt = userPrompt != null ? userPrompt : "";

        // 组合完整提示词
        String fullPrompt = basePrompt + " " + stylePrompt + " " + customPrompt;
        
        // 清理多余空格
        return fullPrompt.trim().replaceAll(" +", " ");
    }

    /**
     * 将 JobRequirementWithCompanyDTO 转换为 JobRequirementDO
     */
    private JobRequirementDO convertToJobRequirementDO(JobRequirementWithCompanyDTO dto) {
        JobRequirementDO job = new JobRequirementDO();
        job.setId(dto.getId());
        job.setPositionName(dto.getPositionName());
        job.setSalaryRange(dto.getSalaryRange());
        job.setWorkLocation(dto.getWorkLocation());
        job.setHeadcount(dto.getHeadcount());
        job.setJobDescription(dto.getJobDescription());
        job.setJobHighlights(dto.getJobHighlights());
        return job;
    }
}