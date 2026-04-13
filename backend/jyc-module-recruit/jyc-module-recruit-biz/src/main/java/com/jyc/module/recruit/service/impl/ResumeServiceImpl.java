package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.convert.ResumeConverter;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.mysql.ResumeMapper;
import com.jyc.module.recruit.dto.OperationResultDTO;
import com.jyc.module.recruit.llm.LLMService;
import com.jyc.module.recruit.parser.ResumeFileParser;
import com.jyc.module.recruit.parser.ResumeFileParserFactory;
import com.jyc.module.recruit.service.ResumeService;
import com.jyc.module.recruit.validator.ResumeDataValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.RESUME_NOT_FOUND;

/**
 * 简历 Service 实现
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeServiceImpl extends ServiceImpl<ResumeMapper, ResumeDO> implements ResumeService {

    private final ResumeMapper resumeMapper;
    private final ResumeFileParserFactory parserFactory;
    private final LLMService llmService;
    private final ResumeDataValidator dataValidator;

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
    public ResumeDO updateResume(Integer resumeId, ResumeUpdateRequest request) {
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            throw new ServiceException(RESUME_NOT_FOUND);
        }

        ResumeConverter.INSTANCE.update(request, resume);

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
    public ResumeDO createResume(Map<String, Object> data, MultipartFile resumeFile) {
        log.info("开始创建简历 - 姓名: {}", data.get("name"));

        // 1. 如果有文件，保存附件信息
        if (resumeFile != null && !resumeFile.isEmpty()) {
            String attachmentPath = saveResumeAttachment(resumeFile);
            data.put("resumeAttachment", attachmentPath);
        }

        // 2. 转换数据并创建实体
        ResumeDO resume = convertToResumeDO(data);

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
     * 保存简历附件（返回相对路径）
     * TODO: 实现文件存储逻辑（本地存储或OSS）
     */
    private String saveResumeAttachment(MultipartFile file) {
        // 简单实现：生成唯一文件名
        String originalFilename = file.getOriginalFilename();
        String extension = getFileExtension(originalFilename);
        String timestamp = java.time.LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String newFilename = "resumes/" + timestamp + "_" + System.nanoTime() + "." + extension;

        // TODO: 实际保存文件到存储
        // 目前仅返回路径，实际存储需要在后续实现
        log.info("简历附件路径: {}", newFilename);
        return newFilename;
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
}
