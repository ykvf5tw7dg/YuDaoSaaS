package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.convert.ResumeConverter;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.mysql.CompanyInfoMapper;
import com.jyc.module.recruit.dal.mysql.ResumeMapper;
import com.jyc.module.recruit.dto.OperationResultDTO;
import com.jyc.module.recruit.llm.LLMService;
import com.jyc.module.recruit.llm.prompts.ResumeCompanyMatchPrompt;
import com.jyc.module.recruit.parser.ResumeFileParser;
import com.jyc.module.recruit.parser.ResumeFileParserFactory;
import com.jyc.module.recruit.service.ResumeService;
import com.jyc.module.recruit.service.ResumeFileService;
import com.jyc.module.recruit.service.ResumeWatermarkService;
import com.jyc.module.recruit.util.ResumePdfConverter;
import com.jyc.module.recruit.validator.ResumeDataValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.RESUME_NOT_FOUND;

/**
 * 简历 Service 实现
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeServiceImpl extends ServiceImpl<ResumeMapper, ResumeDO> implements ResumeService {

    private final ResumeMapper resumeMapper;
    private final CompanyInfoMapper companyInfoMapper;
    private final ResumeFileParserFactory parserFactory;
    private final LLMService llmService;
    private final ResumeDataValidator dataValidator;
    private final ResumeFileService resumeFileService;  // 文件服务，OSS + 本地降级
    private final ResumeWatermarkService watermarkService;  // 水印服务
    private final ResumePdfConverter pdfConverter;  // PDF转换工具

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public List<ResumeDO> getAllResumes() {
        return this.lambdaQuery()
                .eq(ResumeDO::getDeleted, 0)
                .orderByDesc(ResumeDO::getCreateTime)
                .list();
    }

    @Override
    public PageResult<ResumeDO> getResumesPaginated(ResumePageRequest request) {
        Page<ResumeDO> pageParam = new Page<>(request.getPageNo(), request.getPageSize());
        LambdaQueryWrapper<ResumeDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ResumeDO::getDeleted, 0);

        // 添加查询条件
        if (request.getName() != null) {
            wrapper.like(ResumeDO::getName, request.getName());
        }
        if (request.getAppliedPosition() != null) {
            wrapper.like(ResumeDO::getAppliedPosition, request.getAppliedPosition());
        }
        if (request.getGraduateSchool() != null) {
            wrapper.like(ResumeDO::getGraduateSchool, request.getGraduateSchool());
        }
        if (request.getEducationLevel() != null) {
            wrapper.eq(ResumeDO::getEducationLevel, request.getEducationLevel());
        }
        if (request.getMajor() != null) {
            wrapper.like(ResumeDO::getMajor, request.getMajor());
        }
        // 创建日期区间查询
        if (request.getCreateTimeStart() != null) {
            wrapper.ge(ResumeDO::getCreateTime, request.getCreateTimeStart().atStartOfDay());
        }
        if (request.getCreateTimeEnd() != null) {
            wrapper.le(ResumeDO::getCreateTime, request.getCreateTimeEnd().atTime(23, 59, 59));
        }

        // 按ID降序排序
        wrapper.orderByDesc(ResumeDO::getId);
        IPage<ResumeDO> resumePage = this.page(pageParam, wrapper);

        return new PageResult<>(resumePage.getRecords(), resumePage.getTotal());
    }

    @Override
    public ResumeDO getResumeById(Integer resumeId) {
        return this.lambdaQuery()
                .eq(ResumeDO::getId, resumeId)
                .eq(ResumeDO::getDeleted, 0)
                .one();
    }

    @Override
    @Transactional
    public ResumeDO updateResume(Integer resumeId, ResumeUpdateRequest request, MultipartFile resumeFile) {
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            throw new ServiceException(RESUME_NOT_FOUND);
        }

        // 更新基本信息
        ResumeConverter.INSTANCE.update(request, resume);

        // 如果有新附件，保存并更新 URL
        if (resumeFile != null && !resumeFile.isEmpty()) {
            String attachmentPath = saveResumeAttachment(resumeFile);
            resume.setResumeAttachment(attachmentPath);
            log.info("更新简历附件 - ID: {}, 新URL: {}", resumeId, attachmentPath);
        }

        this.updateById(resume);
        return resume;
    }

    @Override
    @Transactional
    public OperationResultDTO deleteResume(Integer resumeId) {
        // 1. 检查简历是否存在
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            return OperationResultDTO.failure(RESUME_NOT_FOUND, "简历不存在");
        }

        // 2. 执行软删除（使用 Mapper 的精准更新方法）
        int rows = resumeMapper.softDeleteById(resumeId);
        if (rows == 0) {
            return OperationResultDTO.failure(RESUME_NOT_FOUND, "简历不存在或已被删除");
        }

        return OperationResultDTO.success("删除成功");
    }

    @Override
    public List<ResumeDO> getResumesByRecruitUserIds(List<Integer> recruitUserIds) {
        if (recruitUserIds == null || recruitUserIds.isEmpty()) {
            return new java.util.ArrayList<>();
        }

        return this.lambdaQuery()
                .in(ResumeDO::getRecruitUserId, recruitUserIds)
                .eq(ResumeDO::getDeleted, 0)
                .orderByDesc(ResumeDO::getCreateTime)
                .list();
    }

    @Override
    public Map<String, Object> parseResumeFile(MultipartFile file) {
        log.info("开始解析简历文件: {}", file.getOriginalFilename());

        // 1. 获取文件扩展名
        String extension = getFileExtension(file.getOriginalFilename());
        if (!parserFactory.isSupported(extension)) {
            throw new ServiceException(400, "不支持的简历文件格式: " + extension + "，仅支持 PDF、DOCX、TXT");
        }

        // 2. 使用对应解析器提取文本
        ResumeFileParser parser = parserFactory.getParser(extension);
        String fileContent = parser.parse(file);

        if (fileContent == null || fileContent.trim().isEmpty()) {
            throw new ServiceException(400, "无法从文件中提取文本内容");
        }

        // 3. 调用LLM解析结构化数据
        Map<String, Object> parsedData = llmService.parseResume(fileContent);

        // 4. 验证和标准化数据
        parsedData = dataValidator.validateAndFix(parsedData);

        // 5. 添加元数据（驼峰命名）
        parsedData.put("creator", "system");
        parsedData.put("tenantId", 1);

        log.info("简历文件解析完成 - 提取字段: {}", parsedData.keySet());
        return parsedData;
    }

    @Override
    @Transactional
    public ResumeDO createResume(ResumeCreateRequest request, MultipartFile resumeFile) {
        log.info("开始创建简历 - 姓名: {}", request.getName());

        // 1. 转换数据并创建实体
        ResumeDO resume = ResumeConverter.INSTANCE.convert(request);

        // 2. 如果有文件，保存附件信息
        if (resumeFile != null && !resumeFile.isEmpty()) {
            String attachmentPath = saveResumeAttachment(resumeFile);
            resume.setResumeAttachment(attachmentPath);
        }

        // 3. 保存到数据库
        this.save(resume);

        log.info("简历创建成功 - ID: {}, 姓名: {}", resume.getId(), resume.getName());
        return resume;
    }

    @Override
    @Transactional
    public ResumeDO parseAndCreateResume(MultipartFile file) {
        log.info("开始解析并创建简历 - 文件: {}", file.getOriginalFilename());

        // 1. 解析文件
        Map<String, Object> parsedData = parseResumeFile(file);

        // 2. 保存附件信息
        String attachmentPath = saveResumeAttachment(file);
        parsedData.put("resumeAttachment", attachmentPath);

        // 3. 创建简历
        ResumeDO resume = convertToResumeDO(parsedData);
        this.save(resume);

        log.info("简历解析并创建成功 - ID: {}, 姓名: {}", resume.getId(), resume.getName());
        return resume;
    }

    /**
     * 获取文件扩展名
     */
    private String getFileExtension(String filename) {
        if (filename == null || filename.isEmpty()) {
            return "";
        }
        int dotIndex = filename.lastIndexOf('.');
        if (dotIndex > 0) {
            return filename.substring(dotIndex + 1).toLowerCase();
        }
        return "";
    }

    /**
     * 保存简历附件到OSS
     * 返回 objectName（路径）
     */
    private String saveResumeAttachment(MultipartFile file) {
        try {
            // 调用 ResumeFileService 上传（OSS优先，失败时降级到本地）
            String objectName = resumeFileService.uploadFile(file);
            log.info("简历附件上传成功 - objectName: {}", objectName);
            return objectName;
        } catch (Exception e) {
            log.error("简历附件上传失败", e);
            throw new ServiceException(500, "简历附件上传失败: " + e.getMessage());
        }
    }

    /**
     * 将解析数据转换为ResumeDO实体（输入数据使用驼峰命名）
     */
    private ResumeDO convertToResumeDO(Map<String, Object> data) {
        ResumeDO resume = new ResumeDO();

        // 基本信息
        resume.setName(getStringValue(data, "name"));
        resume.setGender(getStringValue(data, "gender"));
        resume.setBirthDate(getLocalDateValue(data, "birthDate"));
        resume.setPhone(getStringValue(data, "phone"));
        resume.setEmail(getStringValue(data, "email"));
        resume.setAppliedPosition(getStringValue(data, "appliedPosition"));

        // 教育背景
        resume.setGraduateSchool(getStringValue(data, "graduateSchool"));
        resume.setGraduationDate(getLocalDateValue(data, "graduationDate"));
        resume.setEducationLevel(getStringValue(data, "educationLevel"));
        resume.setMajor(getStringValue(data, "major"));

        // 附件
        resume.setResumeAttachment(getStringValue(data, "resumeAttachment"));

        // JSON字段
        resume.setWorkExperience(getJsonStringValue(data, "workExperience"));
        resume.setEducation(getJsonStringValue(data, "education"));
        resume.setProjectExperience(getJsonStringValue(data, "projectExperience"));
        resume.setSkills(getJsonStringValue(data, "skills"));
        resume.setCertifications(getJsonStringValue(data, "certifications"));
        resume.setResearchAchievements(getJsonStringValue(data, "researchAchievements"));

        // 系统字段
        resume.setCreator(getStringValue(data, "creator", "system"));
        resume.setTenantId(getIntValue(data, "tenantId", 1));
        resume.setDeleted(0);

        return resume;
    }

    private String getStringValue(Map<String, Object> data, String key) {
        return getStringValue(data, key, "");
    }

    private String getStringValue(Map<String, Object> data, String key, String defaultValue) {
        Object value = data.get(key);
        if (value == null) {
            return defaultValue;
        }
        return String.valueOf(value).trim();
    }

    private LocalDate getLocalDateValue(Map<String, Object> data, String key) {
        String dateStr = getStringValue(data, key);
        if (dateStr == null || dateStr.isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr, DATE_FORMATTER);
        } catch (Exception e) {
            log.warn("日期解析失败: {} - {}", key, dateStr);
            return null;
        }
    }

    private Integer getIntValue(Map<String, Object> data, String key, int defaultValue) {
        Object value = data.get(key);
        if (value == null) {
            return defaultValue;
        }
        if (value instanceof Integer) {
            return (Integer) value;
        }
        try {
            return Integer.parseInt(String.valueOf(value));
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private String getJsonStringValue(Map<String, Object> data, String key) {
        Object value = data.get(key);
        if (value == null) {
            return "[]";
        }
        if (value instanceof String) {
            return (String) value;
        }
        // 如果是列表或对象，转换为JSON字符串
        return JSON.toJSONString(value);
    }

    @Override
    public void previewAttachment(Integer resumeId, HttpServletResponse response) {
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            throw new ServiceException(RESUME_NOT_FOUND);
        }
        if (resume.getResumeAttachment() == null) {
            throw new ServiceException(400, "简历附件不存在");
        }

        String objectName = resume.getResumeAttachment();
        try {
            // 1. 使用 ResumeFileService 获取文件（OSS → 本地降级）
            byte[] fileBytes = resumeFileService.getFile(objectName);
            log.info("下载简历附件成功 - 大小: {} bytes", fileBytes.length);

            // 2. 判断文件类型并转换
            String fileType = getFileExtension(objectName);
            byte[] pdfBytes;

            if ("pdf".equalsIgnoreCase(fileType)) {
                pdfBytes = fileBytes;  // PDF直接使用
            } else if ("docx".equalsIgnoreCase(fileType) || "doc".equalsIgnoreCase(fileType)) {
                // Word转PDF
                pdfBytes = pdfConverter.convertDocxToPdf(fileBytes);
                log.info("Word转PDF成功 - 大小: {} bytes", pdfBytes.length);
            } else {
                throw new ServiceException(400, "不支持的文件格式: " + fileType);
            }

            // 3. 添加水印
            byte[] watermarkedPdf = watermarkService.addWatermark(pdfBytes);
            log.info("添加水印成功 - 大小: {} bytes", watermarkedPdf.length);

            // 4. 返回带水印的PDF
            response.setContentType("application/pdf");
            String filename = URLEncoder.encode(getSafeFilename(resume), "UTF-8");
            response.setHeader("Content-Disposition", "inline; filename*=UTF-8''" + filename);
            response.setContentLength(watermarkedPdf.length);

            OutputStream out = response.getOutputStream();
            out.write(watermarkedPdf);
            out.flush();

        } catch (Exception e) {
            log.error("预览简历附件失败: {}", e.getMessage(), e);
            throw new ServiceException(500, "预览简历附件失败: " + e.getMessage());
        }
    }

    @Override
    public void downloadAttachment(Integer resumeId, HttpServletResponse response) {
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            throw new ServiceException(RESUME_NOT_FOUND);
        }
        if (resume.getResumeAttachment() == null) {
            throw new ServiceException(400, "简历附件不存在");
        }

        String objectName = resume.getResumeAttachment();
        try {
            // 使用 ResumeFileService 获取文件内容
            byte[] fileBytes = resumeFileService.getFile(objectName);

            String filename = URLEncoder.encode(generateDownloadFilename(resume), "UTF-8");
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + filename);
            response.setContentLength(fileBytes.length);

            OutputStream out = response.getOutputStream();
            out.write(fileBytes);
            out.flush();
        } catch (Exception e) {
            log.error("下载简历附件失败: {}", e.getMessage());
            throw new ServiceException(500, "下载简历附件失败: " + e.getMessage());
        }
    }

    @Override
    public Map<String, Object> recommendCompanies(Integer resumeId) {
        // 1. 查询简历
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            throw new ServiceException(RESUME_NOT_FOUND);
        }

        // 2. 查询所有未删除的公司
        List<CompanyInfoDO> companies = companyInfoMapper.selectList(
                new LambdaQueryWrapper<CompanyInfoDO>()
                        .eq(CompanyInfoDO::getDeleted, 0));

        if (companies.isEmpty()) {
            log.warn("公司列表为空，无法推荐");
            Map<String, Object> emptyResult = new java.util.HashMap<>();
            emptyResult.put("list", java.util.Collections.emptyList());
            emptyResult.put("total", 0);
            return emptyResult;
        }

        // 3. 构建简历数据Map
        Map<String, Object> resumeData = buildResumeDataMap(resume);

        // 4. 构建公司数据列表
        List<Map<String, Object>> companyList = companies.stream()
                .map(this::buildCompanyDataMap)
                .collect(Collectors.toList());

        // 5. 构建提示词并调用LLM
        String prompt = ResumeCompanyMatchPrompt.getPrompt(resumeData, companyList);
        Map<String, Object> result = llmService.matchResumeToCompanies(prompt);

        log.info("简历-公司匹配完成 - resumeId: {}, 推荐公司数: {}", resumeId, result.get("total"));
        return result;
    }

    /**
     * 构建简历数据的Map，用于LLM提示词
     */
    private Map<String, Object> buildResumeDataMap(ResumeDO resume) {
        Map<String, Object> data = new java.util.LinkedHashMap<>();
        data.put("name", resume.getName());
        data.put("gender", resume.getGender());
        data.put("appliedPosition", resume.getAppliedPosition());
        data.put("educationLevel", resume.getEducationLevel());
        data.put("graduateSchool", resume.getGraduateSchool());
        data.put("major", resume.getMajor());
        data.put("workExperience", resume.getWorkExperience());
        data.put("education", resume.getEducation());
        data.put("projectExperience", resume.getProjectExperience());
        data.put("skills", resume.getSkills());
        data.put("certifications", resume.getCertifications());
        data.put("researchAchievements", resume.getResearchAchievements());
        return data;
    }

    /**
     * 构建公司数据的Map，用于LLM提示词
     */
    private Map<String, Object> buildCompanyDataMap(CompanyInfoDO company) {
        Map<String, Object> data = new java.util.LinkedHashMap<>();
        data.put("companyId", company.getId());
        data.put("companyName", company.getCompanyName());
        data.put("industry", company.getIndustry());
        data.put("companySize", company.getCompanySize());
        data.put("companyIntro", company.getCompanyIntro());
        data.put("coreAdvantages", company.getCoreAdvantages());
        data.put("companyProducts", company.getCompanyProducts());
        data.put("foundingTeamBackground", company.getFoundingTeamBackground());
        data.put("workAtmosphere", company.getWorkAtmosphere());
        return data;
    }

    /**
     * 生成下载文件名
     */
    private String generateDownloadFilename(ResumeDO resume) {
        String date = java.time.LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String position = resume.getAppliedPosition() != null ? resume.getAppliedPosition() : "未知职位";
        String name = resume.getName() != null ? resume.getName() : "未知";
        String extension = getFileExtension(resume.getResumeAttachment());
        return position + "-" + name + "-" + date + "-JY推荐." + extension;
    }

    /**
     * 获取安全的文件名（用于预览）
     */
    private String getSafeFilename(ResumeDO resume) {
        String name = resume.getName() != null ? resume.getName() : "resume";
        String extension = getFileExtension(resume.getResumeAttachment());
        return name + "." + extension;
    }
}
