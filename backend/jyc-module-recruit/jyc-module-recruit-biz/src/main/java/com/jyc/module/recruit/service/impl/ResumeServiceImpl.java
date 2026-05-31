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
import com.jyc.module.recruit.controller.admin.dto.response.ParseBatchResult;
import com.jyc.module.recruit.convert.ResumeConverter;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.dataobject.ResumeEnDO;
import com.jyc.module.recruit.dal.dataobject.ResumeLlmStandardizeDO;
import com.jyc.module.recruit.dal.mysql.CompanyInfoMapper;
import com.jyc.module.recruit.dal.mysql.ResumeEnMapper;
import com.jyc.module.recruit.dal.mysql.ResumeLlmStandardizeMapper;
import com.jyc.module.recruit.dal.mysql.ResumeMapper;
import com.jyc.module.recruit.dto.OperationResultDTO;
import com.jyc.module.recruit.llm.LLMService;
import com.jyc.module.recruit.llm.prompts.ResumeCompanyMatchPrompt;
import com.jyc.module.recruit.parser.ResumeFileParser;
import com.jyc.module.recruit.parser.ResumeFileParserFactory;
import com.jyc.module.recruit.service.ResumeService;
import com.jyc.module.recruit.service.ResumeFileService;
import com.jyc.module.recruit.service.ResumeWatermarkService;
import com.jyc.module.recruit.service.JobRequirementService;
import com.jyc.module.recruit.util.ResumePdfConverter;
import com.jyc.module.recruit.validator.ResumeDataValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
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
    private final ResumeEnMapper resumeEnMapper;
    private final ResumeLlmStandardizeMapper resumeLlmStandardizeMapper;
    private final ResumeFileParserFactory parserFactory;
    private final LLMService llmService;
    private final ResumeDataValidator dataValidator;
    private final ResumeFileService resumeFileService;  // 文件服务，OSS + 本地降级
    private final ResumeWatermarkService watermarkService;  // 水印服务
    private final ResumePdfConverter pdfConverter;  // PDF转换工具
    private final JobRequirementService jobRequirementService;  // 岗位服务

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

        // 手动处理日期字段（MapStruct已忽略）
        if (request.getBirthDate() != null) {
            resume.setBirthDate(parseFlexibleDate(request.getBirthDate()));
        }
        if (request.getGraduationDate() != null) {
            resume.setGraduationDate(parseFlexibleDate(request.getGraduationDate()));
        }

        // 如果有新附件，保存并更新 URL
        if (resumeFile != null && !resumeFile.isEmpty()) {
            String attachmentPath = saveResumeAttachment(resumeFile);
            resume.setResumeAttachment(attachmentPath);
            log.info("更新简历附件 - ID: {}, 新URL: {}", resumeId, attachmentPath);
        }

        this.updateById(resume);

        // 异步触发英文翻译和摘要生成
        triggerAsyncTranslation(resumeId, request);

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
    public List<ParseBatchResult> parseResumeFiles(List<MultipartFile> files) {
        if (files == null || files.isEmpty()) {
            return new ArrayList<>();
        }

        int totalFiles = files.size();
        log.info("开始批量解析简历文件，共 {} 个文件", totalFiles);

        // 创建固定大小为5的线程池，用于并发解析
        ExecutorService executor = new ThreadPoolExecutor(
                5, 5, 60L, TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(),
                r -> {
                    Thread t = new Thread(r, "resume-parse-batch");
                    t.setDaemon(true);
                    return t;
                });

        // 用于按顺序收集结果
        List<ParseBatchResult> results = new ArrayList<>(totalFiles);
        List<CompletableFuture<Void>> futures = new ArrayList<>(totalFiles);

        try {
            for (MultipartFile file : files) {
                String fileName = file.getOriginalFilename();
                long fileSize = file.getSize();

                CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                    ParseBatchResult result = new ParseBatchResult();
                    result.setFileName(fileName);
                    result.setSize(fileSize);

                    try {
                        log.info("[批量解析] 开始处理文件: {}", fileName);
                        // 复用现有的单文件解析逻辑：提取文本 → LLM解析 → 验证修复
                        Map<String, Object> parsedData = parseResumeFile(file);
                        result.setSuccess(true);
                        result.setData(parsedData);
                        log.info("[批量解析] 文件解析成功: {}", fileName);
                    } catch (Exception e) {
                        result.setSuccess(false);
                        result.setError(e.getMessage() != null ? e.getMessage() : "未知错误");
                        log.error("[批量解析] 文件解析失败: {} - {}", fileName, e.getMessage());
                    }

                    synchronized (results) {
                        results.add(result);
                    }
                }, executor);

                futures.add(future);
            }

            // 等待所有任务完成，总超时120秒
            CompletableFuture<Void> allFutures = CompletableFuture.allOf(
                    futures.toArray(new CompletableFuture[0]));

            try {
                allFutures.get(120, TimeUnit.SECONDS);
            } catch (TimeoutException e) {
                log.warn("[批量解析] 部分任务超时，已完成 {} 个", results.size());
            }

        } catch (Exception e) {
            log.error("[批量解析] 批量解析过程异常", e);
        } finally {
            // 关闭线程池
            executor.shutdown();
            try {
                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }

        log.info("批量解析完成 - 成功: {}, 失败: {}",
                results.stream().filter(ParseBatchResult::isSuccess).count(),
                results.stream().filter(r -> !r.isSuccess()).count());

        return results;
    }

    @Override
    public List<ParseBatchResult> parseResumeFiles(List<MultipartFile> files, Integer jobId) {
        // 委托给已有方法执行实际解析
        List<ParseBatchResult> results = parseResumeFiles(files);

        // 如果指定了岗位ID，查找岗位名称并设置到每个结果上
        if (jobId != null) {
            JobRequirementDO job = jobRequirementService.getJobRequirementById(jobId);
            if (job != null) {
                String positionName = job.getPositionName();
                for (ParseBatchResult result : results) {
                    result.setJobId(jobId);
                    result.setPositionName(positionName);
                }
                log.info("批量解析结果已关联岗位 - jobId: {}, positionName: {}", jobId, positionName);
            } else {
                log.warn("指定的岗位不存在 - jobId: {}", jobId);
            }
        }

        return results;
    }

    @Override
    @Transactional
    public ResumeDO createResume(ResumeCreateRequest request, MultipartFile resumeFile) {
        log.info("开始创建简历 - 姓名: {}", request.getName());

        // 1. 转换数据并创建实体
        ResumeDO resume = ResumeConverter.INSTANCE.convert(request);

        // 手动处理日期字段（MapStruct已忽略）
        resume.setBirthDate(parseFlexibleDate(request.getBirthDate()));
        resume.setGraduationDate(parseFlexibleDate(request.getGraduationDate()));

        // 2. 如果有文件，保存附件信息
        if (resumeFile != null && !resumeFile.isEmpty()) {
            String attachmentPath = saveResumeAttachment(resumeFile);
            resume.setResumeAttachment(attachmentPath);
        }

        // 3. 保存到数据库
        this.save(resume);

        // 4. 异步触发英文翻译和摘要生成
        triggerAsyncTranslation(resume.getId(), request);

        log.info("简历创建成功 - ID: {}, 姓名: {}", resume.getId(), resume.getName());
        return resume;
    }

    @Override
    @Transactional
    public ResumeDO parseAndCreateResume(MultipartFile file) {
        log.info("开始解析并创建简历 - 文件: {}", file.getOriginalFilename());

        // 1. 解析文件（三合一：中文 + 英文 + 摘要）
        Map<String, Object> parsedData = parseResumeFile(file);

        // 2. 保存附件信息
        String attachmentPath = saveResumeAttachment(file);
        parsedData.put("resumeAttachment", attachmentPath);

        // 3. 提取中文部分并创建中文简历
        Map<String, Object> chinesePart = llmService.extractChinesePart(parsedData);
        chinesePart.put("resumeAttachment", attachmentPath);
        ResumeDO resume = convertToResumeDO(chinesePart);
        this.save(resume);

        log.info("中文简历创建成功 - ID: {}, 姓名: {}", resume.getId(), resume.getName());

        // 4. 保存英文简历
        saveEnglishResume(resume.getId(), parsedData);

        // 5. 保存检索摘要
        saveResumeSummary(resume.getId(), parsedData);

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
        return parseFlexibleDate(dateStr);
    }

    /**
     * 灵活解析日期字符串，支持 yyyy-MM-dd、yyyy-MM、yyyy 格式
     */
    private LocalDate parseFlexibleDate(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr, DATE_FORMATTER);
        } catch (Exception e) {
            try {
                return LocalDate.parse(dateStr + "-01", DATE_FORMATTER);
            } catch (Exception ex) {
                try {
                    return LocalDate.parse(dateStr + "-01-01", DATE_FORMATTER);
                } catch (Exception ex2) {
                    log.warn("日期解析失败: {}", dateStr);
                    return null;
                }
            }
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
            String filename = URLEncoder.encode(generateDownloadFilename(resume, "pdf"), "UTF-8");
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + filename);
            response.setContentLength(watermarkedPdf.length);

            OutputStream out = response.getOutputStream();
            out.write(watermarkedPdf);
            out.flush();

        } catch (Exception e) {
            log.error("下载简历附件失败: {}", e.getMessage(), e);
            throw new ServiceException(500, "下载简历附件失败: " + e.getMessage());
        }
    }

    @Override
    public void downloadStandardizedResume(Integer resumeId, boolean maskContact, HttpServletResponse response) {
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            throw new ServiceException(RESUME_NOT_FOUND);
        }
        if (resume.getResumeAttachment() == null) {
            throw new ServiceException(400, "简历附件不存在");
        }

        String objectName = resume.getResumeAttachment();
        try {
            // 1. 获取原始文件
            byte[] fileBytes = resumeFileService.getFile(objectName);
            String extension = getFileExtension(objectName);

            // 2. 提取文本内容
            String fileContent;
            if (parserFactory.isSupported(extension)) {
                // 使用工厂从原始字节创建临时 MultipartFile 来解析
                ResumeFileParser parser = parserFactory.getParser(extension);
                final byte[] parserBytes = fileBytes;
                final String parserName = objectName;
                MultipartFile tempFile = new MultipartFile() {
                    @Override public String getName() { return parserName; }
                    @Override public String getOriginalFilename() { return parserName; }
                    @Override public String getContentType() { return "application/octet-stream"; }
                    @Override public boolean isEmpty() { return parserBytes.length == 0; }
                    @Override public long getSize() { return parserBytes.length; }
                    @Override public byte[] getBytes() { return parserBytes; }
                    @Override public java.io.InputStream getInputStream() { return new java.io.ByteArrayInputStream(parserBytes); }
                    @Override public void transferTo(File dest) throws IOException, IllegalStateException {
                        java.nio.file.Files.write(dest.toPath(), parserBytes);
                    }
                };
                fileContent = parser.parse(tempFile);
            } else {
                // 不支持的文件格式，尝试用PDFBox直接提取
                if ("pdf".equalsIgnoreCase(extension)) {
                    try {
                        PDDocument document = PDDocument.load(fileBytes);
                        org.apache.pdfbox.text.PDFTextStripper stripper = new org.apache.pdfbox.text.PDFTextStripper();
                        fileContent = stripper.getText(document);
                        document.close();
                    } catch (Exception e) {
                        log.error("PDF文本提取失败: {}", e.getMessage(), e);
                        throw new ServiceException(400, "无法从PDF中提取文本内容");
                    }
                } else {
                    throw new ServiceException(400, "不支持的简历文件格式: " + extension);
                }
            }

            if (fileContent == null || fileContent.trim().isEmpty()) {
                throw new ServiceException(400, "无法从简历文件中提取文本内容");
            }

            // 文件内容大小校验（避免 OOM / LLM token 超限）
            if (fileContent.length() > 500_000) {
                throw new ServiceException(400, "简历文件内容过大（超过50万字符），请尝试拆分后上传");
            }

            // 3. 调用LLM解析结构化数据
            Map<String, Object> parsedData = llmService.parseResume(fileContent);

            // 兼容新格式：提取 chinese 子对象
            if (parsedData.containsKey("chinese")) {
                parsedData = (Map<String, Object>) parsedData.get("chinese");
            }

            if (parsedData == null || parsedData.isEmpty()) {
                throw new ServiceException(500, "LLM解析简历失败，返回结果为空");
            }
            log.info("LLM解析完成 - resumeId: {}, 字段: {}", resumeId, parsedData.keySet());

            // 4. 联系方式打码
            if (maskContact) {
                parsedData = maskContactInfo(parsedData);
                log.info("联系方式已打码 - resumeId: {}", resumeId);
            }

            // 5. 生成格式化PDF
            byte[] formattedPdf = generateFormattedPdf(parsedData);
            log.info("格式化PDF生成成功 - 大小: {} bytes", formattedPdf.length);

            // 5. 返回PDF
            String safeName = resume.getName() != null ? resume.getName() : "未知";
            String filename = URLEncoder.encode(
                    safeName + "_标准化简历.pdf", "UTF-8");
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename*=UTF-8''" + filename);
            response.setContentLength(formattedPdf.length);

            OutputStream out = response.getOutputStream();
            out.write(formattedPdf);
            out.flush();

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("下载格式化简历失败: {}", e.getMessage(), e);
            throw new ServiceException(500, "下载格式化简历失败: " + e.getMessage());
        }
    }

    /**
     * 根据结构化数据生成格式化的简历PDF
     */
    private byte[] generateFormattedPdf(Map<String, Object> data) throws IOException {
        PDDocument document = new PDDocument();
        PDPageContentStream cs = null;
        try {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            // 加载中文字体
            PDType0Font font = loadChineseFont(document);

            cs = new PDPageContentStream(document, page);
            float margin = 50;
            float y = page.getMediaBox().getHeight() - 50;
            float pageWidth = page.getMediaBox().getWidth() - 2 * margin;

            // === 标题 ===
            y = writeLine(cs, font, 18, margin, y, "个人简历", true);
            y -= 15;

            // === 基本信息 ===
            y = writeSectionTitle(cs, font, margin, y, "基本信息");
            y = writeField(cs, font, margin, y, "姓名", getStr(data, "name"));
            y = writeField(cs, font, margin, y, "性别", getStr(data, "gender"));
            String birthDate = getStr(data, "birthDate");
            if (!birthDate.isEmpty()) {
                y = writeField(cs, font, margin, y, "出生日期", birthDate);
            }
            y = writeField(cs, font, margin, y, "手机", getStr(data, "phone"));
            y = writeField(cs, font, margin, y, "邮箱", getStr(data, "email"));
            y = writeField(cs, font, margin, y, "应聘职位", getStr(data, "appliedPosition"));
            y -= 8;

            // === 教育背景 ===
            y = writeSectionTitle(cs, font, margin, y, "教育背景");
            y = writeField(cs, font, margin, y, "毕业院校", getStr(data, "graduateSchool"));
            y = writeField(cs, font, margin, y, "学历", getStr(data, "educationLevel"));
            y = writeField(cs, font, margin, y, "专业", getStr(data, "major"));
            String graduationDate = getStr(data, "graduationDate");
            if (!graduationDate.isEmpty()) {
                y = writeField(cs, font, margin, y, "毕业时间", graduationDate);
            }

            // 教育经历详情
            Object eduObj = data.get("education");
            if (eduObj instanceof List && !((List<?>) eduObj).isEmpty()) {
                y = writeListSection(cs, font, margin, y, "教育经历", (List<?>) eduObj, page);
            }
            y -= 8;

            // === 工作经历 ===
            Object workObj = data.get("workExperience");
            if (workObj instanceof List && !((List<?>) workObj).isEmpty()) {
                y = writeSectionTitle(cs, font, margin, y, "工作经历");
                y = writeListSection(cs, font, margin, y, null, (List<?>) workObj, page);
            }

            // === 项目经历 ===
            Object projObj = data.get("projectExperience");
            if (projObj instanceof List && !((List<?>) projObj).isEmpty()) {
                y = writeSectionTitle(cs, font, margin, y, "项目经历");
                y = writeListSection(cs, font, margin, y, null, (List<?>) projObj, page);
            }

            // === 技能 ===
            Object skillsObj = data.get("skills");
            if (skillsObj != null) {
                String skillsStr = extractStringList(skillsObj);
                if (!skillsStr.isEmpty()) {
                    y = writeSectionTitle(cs, font, margin, y, "专业技能");
                    y = writeMultilineText(cs, font, 10, margin, y, pageWidth, skillsStr);
                }
            }

            // === 证书/荣誉 ===
            Object certsObj = data.get("certifications");
            if (certsObj != null) {
                String certsStr = extractStringList(certsObj);
                if (!certsStr.isEmpty()) {
                    y = writeSectionTitle(cs, font, margin, y, "荣誉与奖励");
                    y = writeMultilineText(cs, font, 10, margin, y, pageWidth, certsStr);
                }
            }

            // === 科研成果 ===
            Object researchObj = data.get("researchAchievements");
            if (researchObj != null) {
                String researchStr = extractStringList(researchObj);
                if (!researchStr.isEmpty()) {
                    y = writeSectionTitle(cs, font, margin, y, "科研成果");
                    y = writeMultilineText(cs, font, 10, margin, y, pageWidth, researchStr);
                }
            }

            cs.close();
            cs = null;

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            return baos.toByteArray();
        } finally {
            if (cs != null) {
                try { cs.close(); } catch (IOException ignored) { }
            }
            document.close();
        }
    }

    private PDType0Font loadChineseFont(PDDocument document) throws IOException {
        String[] paths = {
                "/usr/local/share/fonts/NotoSansCJKsc-Regular.otf",
                "/usr/share/fonts/truetype/wqy/wqy-microhei.ttc",
                "/usr/share/fonts/truetype/noto/NotoSansCJK-Regular.ttc",
                "/usr/share/fonts/chinese/simhei.ttf",
                "/System/Library/Fonts/Supplemental/Arial Unicode.ttf",
                "C:/Windows/Fonts/simhei.ttf"
        };
        for (String path : paths) {
            File f = new File(path);
            if (f.exists() && f.canRead()) {
                try {
                    return PDType0Font.load(document, f);
                } catch (IOException e) {
                    log.warn("字体加载失败 {}: {}", path, e.getMessage());
                }
            }
        }
        throw new IOException("未找到可用的中文字体，请安装 fonts-wqy-microhei 或将 NotoSansCJK 字体放入 /usr/local/share/fonts/");
    }

    private float writeLine(PDPageContentStream cs, PDType0Font font, float fontSize,
                              float x, float y, String text, boolean bold) throws IOException {
        cs.beginText();
        cs.setFont(font, fontSize);
        cs.newLineAtOffset(x, y);
        cs.showText(text);
        cs.endText();
        return y - fontSize - 6;
    }

    private float writeSectionTitle(PDPageContentStream cs, PDType0Font font,
                                     float x, float y, String title) throws IOException {
        // 画一条线
        cs.setNonStrokingColor(0.3f, 0.3f, 0.3f);
        cs.setLineWidth(1);
        cs.moveTo(x, y + 2);
        cs.lineTo(x + 500, y + 2);
        cs.stroke();
        y -= 6;
        return writeLine(cs, font, 14, x, y, title, true);
    }

    private float writeField(PDPageContentStream cs, PDType0Font font,
                              float x, float y, String label, String value) throws IOException {
        if (value == null || value.isEmpty()) return y;

        float fontSize = 10;
        String labelText = label + "：";
        float labelWidth = font.getStringWidth(labelText) / 1000 * fontSize;
        float valueX = x + labelWidth + 10;
        float pageWidth = PDRectangle.A4.getWidth();
        float maxValueWidth = pageWidth - 50 - valueX;
        float valueWidth = font.getStringWidth(value) / 1000 * fontSize;

        // 写标签
        cs.beginText();
        cs.setFont(font, fontSize);
        cs.setNonStrokingColor(0.4f, 0.4f, 0.4f);
        cs.newLineAtOffset(x, y);
        cs.showText(labelText);
        cs.endText();

        cs.setNonStrokingColor(0f, 0f, 0f);

        if (valueWidth <= maxValueWidth) {
            // 一行放下：值跟在标签后
            cs.beginText();
            cs.setFont(font, fontSize);
            cs.newLineAtOffset(valueX, y);
            cs.showText(value);
            cs.endText();
            return y - 14;
        } else {
            // 超宽：值另起一行，从x开始，可折行
            float currentY = y - 14;
            float fullWidth = pageWidth - 100;  // x到右边距（x=50, 右边距=50, 595-100=495）
            List<String> lines = wrapTextByWidth(font, fontSize, value, fullWidth);
            for (String line : lines) {
                cs.beginText();
                cs.setFont(font, fontSize);
                cs.newLineAtOffset(x, currentY);
                cs.showText(line);
                cs.endText();
                currentY -= fontSize + 4;
            }
            return currentY;
        }
    }

    @SuppressWarnings("unchecked")
    private float writeListSection(PDPageContentStream cs, PDType0Font font,
                                    float x, float y, String title, List<?> items,
                                    PDPage page) throws IOException {
        if (title != null) {
            y = writeLine(cs, font, 11, x, y, title, true);
        }
        for (Object item : items) {
            if (item instanceof Map) {
                Map<String, Object> m = (Map<String, Object>) item;
                String desc = getStr(m, "description");
                StringBuilder sb = new StringBuilder();
                if (m.containsKey("company")) sb.append(m.get("company"));
                if (m.containsKey("position")) sb.append(" / ").append(m.get("position"));
                if (m.containsKey("name")) sb.append(m.get("name"));
                if (m.containsKey("role")) sb.append(" / ").append(m.get("role"));
                if (m.containsKey("school")) sb.append(m.get("school"));
                if (m.containsKey("degree")) sb.append(" / ").append(m.get("degree"));
                String titleLine = sb.toString();
                if (!titleLine.isEmpty()) {
                    float pageWidth = PDRectangle.A4.getWidth();
                    float titleX = x + 10;
                    float availableWidth = pageWidth - titleX - 50;
                    float titleWidth = font.getStringWidth(titleLine) / 1000 * 10;
                    if (titleWidth <= availableWidth) {
                        cs.beginText();
                        cs.setFont(font, 10);
                        cs.newLineAtOffset(titleX, y);
                        cs.showText(titleLine);
                        cs.endText();
                    } else {
                        // 标题行超宽，折行处理
                        List<String> titleLines = wrapTextByWidth(font, 10, titleLine, availableWidth);
                        float titleY = y;
                        for (String tl : titleLines) {
                            cs.beginText();
                            cs.setFont(font, 10);
                            cs.newLineAtOffset(titleX, titleY);
                            cs.showText(tl);
                            cs.endText();
                            titleY -= 10 + 4;
                        }
                        y = titleY + 10 + 4;  // 修正最后一行多减的
                    }
                }
                y -= 13;
                if (desc != null && !desc.isEmpty()) {
                    y = writeMultilineText(cs, font, 9, x + 15, y, 400, desc);
                }
            } else if (item instanceof String) {
                y = writeLine(cs, font, 10, x + 10, y, "• " + item, false);
            }
            y -= 3;
        }
        return y;
    }

    private float writeMultilineText(PDPageContentStream cs, PDType0Font font,
                                      float fontSize, float x, float y,
                                      float maxWidth, String text) throws IOException {
        String[] paragraphs = text.split("\n");
        for (String paragraph : paragraphs) {
            List<String> lines = wrapTextByWidth(font, fontSize, paragraph, maxWidth);
            for (String line : lines) {
                cs.beginText();
                cs.setFont(font, fontSize);
                cs.newLineAtOffset(x, y);
                cs.showText(line);
                cs.endText();
                y -= fontSize + 4;
            }
        }
        return y;
    }

    /**
     * 按精确像素宽度折行，使用 font.getStringWidth() 计算
     */
    private List<String> wrapTextByWidth(PDType0Font font, float fontSize,
                                          String text, float maxWidth) throws IOException {
        List<String> lines = new ArrayList<>();
        StringBuilder currentLine = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            String testLine = currentLine.toString() + text.charAt(i);
            float width = font.getStringWidth(testLine) / 1000 * fontSize;
            if (width > maxWidth && currentLine.length() > 0) {
                lines.add(currentLine.toString());
                currentLine = new StringBuilder();
            }
            currentLine.append(text.charAt(i));
        }
        if (currentLine.length() > 0) {
            lines.add(currentLine.toString());
        }
        return lines.isEmpty() ? List.of(text) : lines;
    }

    /**
     * 对联系方式进行打码处理
     */
    private Map<String, Object> maskContactInfo(Map<String, Object> data) {
        Map<String, Object> masked = new HashMap<>(data);

        // 手机号：保留前3后4
        String phone = getStr(data, "phone");
        if (phone.length() >= 11) {
            masked.put("phone", phone.substring(0, 3) + "****" + phone.substring(7));
        } else if (phone.length() >= 7) {
            masked.put("phone", phone.substring(0, 3) + "****");
        }

        // 邮箱：保留首字符，@前其余替换为***
        String email = getStr(data, "email");
        if (email.contains("@")) {
            int atIndex = email.indexOf("@");
            String localPart = email.substring(0, atIndex);
            String domain = email.substring(atIndex);
            if (localPart.length() <= 1) {
                masked.put("email", "***" + domain);
            } else {
                masked.put("email", localPart.substring(0, 1) + "***" + domain);
            }
        }

        return masked;
    }

    private String getStr(Map<String, Object> data, String key) {
        Object v = data.get(key);
        return v != null ? String.valueOf(v).trim() : "";
    }

    @SuppressWarnings("unchecked")
    private String extractStringList(Object obj) {
        if (obj instanceof List) {
            return String.join("、", ((List<String>) obj));
        }
        if (obj instanceof String) {
            String s = (String) obj;
            if (s.startsWith("[") && s.endsWith("]")) {
                try {
                    List<String> list = com.alibaba.fastjson.JSON.parseArray(s, String.class);
                    return String.join("、", list);
                } catch (Exception e) {
                    return s;
                }
            }
            return s;
        }
        return String.valueOf(obj);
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
     * @param resume 简历实体
     * @param extension 文件扩展名（如 "pdf"）
     */
    private String generateDownloadFilename(ResumeDO resume, String extension) {
        String date = java.time.LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String position = resume.getAppliedPosition() != null ? resume.getAppliedPosition() : "未知职位";
        String name = resume.getName() != null ? resume.getName() : "未知";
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

    /**
     * 保存英文简历（存在则更新，不存在则插入）
     */
    private void saveEnglishResume(Integer resumeId, Map<String, Object> fullData) {
        Map<String, Object> englishPart = llmService.extractEnglishPart(fullData);
        if (englishPart == null || englishPart.isEmpty()) {
            log.warn("无英文简历数据 - resumeId: {}", resumeId);
            return;
        }

        ResumeEnDO existing = resumeEnMapper.selectOne(
                new LambdaQueryWrapper<ResumeEnDO>()
                        .eq(ResumeEnDO::getResumeId, resumeId)
                        .eq(ResumeEnDO::getDeleted, 0));

        if (existing != null) {
            existing.setWorkExperience(getJsonStringValue(englishPart, "workExperience"));
            existing.setEducation(getJsonStringValue(englishPart, "education"));
            existing.setProjectExperience(getJsonStringValue(englishPart, "projectExperience"));
            existing.setSkills(getJsonStringValue(englishPart, "skills"));
            existing.setCertifications(getJsonStringValue(englishPart, "certifications"));
            existing.setResearchAchievements(getJsonStringValue(englishPart, "researchAchievements"));
            existing.setUpdater("system");
            resumeEnMapper.updateById(existing);
            log.info("英文简历已更新 - ID: {}, resumeId: {}", existing.getId(), resumeId);
        } else {
            ResumeEnDO enResume = new ResumeEnDO();
            enResume.setResumeId(resumeId);
            enResume.setWorkExperience(getJsonStringValue(englishPart, "workExperience"));
            enResume.setEducation(getJsonStringValue(englishPart, "education"));
            enResume.setProjectExperience(getJsonStringValue(englishPart, "projectExperience"));
            enResume.setSkills(getJsonStringValue(englishPart, "skills"));
            enResume.setCertifications(getJsonStringValue(englishPart, "certifications"));
            enResume.setResearchAchievements(getJsonStringValue(englishPart, "researchAchievements"));
            enResume.setCreator("system");
            enResume.setTenantId(1);
            enResume.setDeleted(0);
            resumeEnMapper.insert(enResume);
            log.info("英文简历保存成功 - ID: {}, resumeId: {}", enResume.getId(), resumeId);
        }
    }

    /**
     * 保存检索摘要（存在则更新，不存在则插入）
     */
    private void saveResumeSummary(Integer resumeId, Map<String, Object> fullData) {
        Map<String, Object> summary = llmService.extractSummaryPart(fullData);
        if (summary == null || summary.isEmpty()) {
            log.warn("无检索摘要数据 - resumeId: {}", resumeId);
            return;
        }

        ResumeLlmStandardizeDO existing = resumeLlmStandardizeMapper.selectOne(
                new LambdaQueryWrapper<ResumeLlmStandardizeDO>()
                        .eq(ResumeLlmStandardizeDO::getResumeId, resumeId)
                        .eq(ResumeLlmStandardizeDO::getDeleted, 0));

        if (existing != null) {
            existing.setAnalysisData(JSON.toJSONString(summary));
            existing.setAnalysisVersion("1.0");
            existing.setAnalysisTimestamp(LocalDateTime.now());
            existing.setUpdater("system");
            resumeLlmStandardizeMapper.updateById(existing);
            log.info("检索摘要已更新 - ID: {}, resumeId: {}", existing.getId(), resumeId);
        } else {
            ResumeLlmStandardizeDO standardize = new ResumeLlmStandardizeDO();
            standardize.setResumeId(resumeId);
            standardize.setAnalysisData(JSON.toJSONString(summary));
            standardize.setAnalysisVersion("1.0");
            standardize.setAnalysisTimestamp(LocalDateTime.now());
            standardize.setCreator("system");
            standardize.setTenantId(1);
            standardize.setDeleted(0);
            resumeLlmStandardizeMapper.insert(standardize);
            log.info("检索摘要保存成功 - ID: {}, resumeId: {}", standardize.getId(), resumeId);
        }
    }

    @Override
    @Transactional
    public Map<String, Object> standardizeResume(Integer resumeId) {
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            throw new ServiceException(RESUME_NOT_FOUND);
        }

        log.info("开始简历标准化 - resumeId: {}", resumeId);

        // 构建简历文本内容用于调用 LLM
        String resumeText = buildResumeTextForLLM(resume);

        // 调用 LLM（三合一）
        Map<String, Object> result = llmService.parseResume(resumeText);

        // 保存英文版本（存在则更新，不存在则插入）
        saveEnglishResume(resumeId, result);

        // 保存检索摘要（存在则更新，不存在则插入）
        saveResumeSummary(resumeId, result);

        log.info("简历标准化完成 - resumeId: {}", resumeId);
        return result;
    }

    @Override
    public ResumeEnDO getEnglishResume(Integer resumeId) {
        return resumeEnMapper.selectOne(
                new LambdaQueryWrapper<ResumeEnDO>()
                        .eq(ResumeEnDO::getResumeId, resumeId)
                        .eq(ResumeEnDO::getDeleted, 0));
    }

    /**
     * 构建简历文本内容，用于 LLM 标准化调用
     */
    private String buildResumeTextForLLM(ResumeDO resume) {
        StringBuilder sb = new StringBuilder();
        sb.append("姓名：").append(resume.getName()).append("\n");
        sb.append("性别：").append(resume.getGender()).append("\n");
        if (resume.getBirthDate() != null) {
            sb.append("出生日期：").append(resume.getBirthDate()).append("\n");
        }
        sb.append("联系电话：").append(resume.getPhone()).append("\n");
        sb.append("邮箱：").append(resume.getEmail()).append("\n");
        sb.append("应聘职位：").append(resume.getAppliedPosition()).append("\n");
        sb.append("毕业院校：").append(resume.getGraduateSchool()).append("\n");
        if (resume.getGraduationDate() != null) {
            sb.append("毕业时间：").append(resume.getGraduationDate()).append("\n");
        }
        sb.append("学历：").append(resume.getEducationLevel()).append("\n");
        sb.append("专业：").append(resume.getMajor()).append("\n");

        if (resume.getWorkExperience() != null && !"[]".equals(resume.getWorkExperience())) {
            sb.append("\n工作经历：\n");
            List<Map> works = JSON.parseArray(resume.getWorkExperience(), Map.class);
            for (Map w : works) {
                sb.append("- ").append(w.get("company")).append(" / ").append(w.get("position"))
                        .append(" / ").append(w.get("startDate")).append(" ~ ").append(w.get("endDate"))
                        .append("\n  描述：").append(w.get("description")).append("\n");
            }
        }

        if (resume.getEducation() != null && !"[]".equals(resume.getEducation())) {
            sb.append("\n教育背景：\n");
            List<Map> eduList = JSON.parseArray(resume.getEducation(), Map.class);
            for (Map e : eduList) {
                sb.append("- ").append(e.get("school")).append(" / ").append(e.get("degree"))
                        .append(" / ").append(e.get("major"))
                        .append(" / ").append(e.get("startDate")).append(" ~ ").append(e.get("endDate"))
                        .append("\n  描述：").append(e.get("description")).append("\n");
            }
        }

        if (resume.getProjectExperience() != null && !"[]".equals(resume.getProjectExperience())) {
            sb.append("\n项目经历：\n");
            List<Map> projects = JSON.parseArray(resume.getProjectExperience(), Map.class);
            for (Map p : projects) {
                sb.append("- ").append(p.get("name")).append(" / ").append(p.get("role"))
                        .append(" / ").append(p.get("startDate")).append(" ~ ").append(p.get("endDate"))
                        .append("\n  描述：").append(p.get("description")).append("\n");
            }
        }

        if (resume.getSkills() != null && !"[]".equals(resume.getSkills())) {
            sb.append("\n专业技能：\n");
            List<String> skills = JSON.parseArray(resume.getSkills(), String.class);
            for (String s : skills) {
                sb.append("- ").append(s).append("\n");
            }
        }

        if (resume.getCertifications() != null && !"[]".equals(resume.getCertifications())) {
            sb.append("\n荣誉与奖励：\n");
            List<String> certs = JSON.parseArray(resume.getCertifications(), String.class);
            for (String c : certs) {
                sb.append("- ").append(c).append("\n");
            }
        }

        if (resume.getResearchAchievements() != null && !"[]".equals(resume.getResearchAchievements())) {
            sb.append("\n科研成果：\n");
            List<String> results = JSON.parseArray(resume.getResearchAchievements(), String.class);
            for (String r : results) {
                sb.append("- ").append(r).append("\n");
            }
        }

        return sb.toString();
    }

    /**
     * 异步触发英文翻译和摘要生成
     */
    private void triggerAsyncTranslation(Integer resumeId, Object request) {
        try {
            Map<String, Object> chineseData = new HashMap<>();
            if (request instanceof ResumeCreateRequest) {
                ResumeCreateRequest req = (ResumeCreateRequest) request;
                chineseData.put("name", req.getName());
                chineseData.put("gender", req.getGender());
                chineseData.put("birthDate", req.getBirthDate());
                chineseData.put("phone", req.getPhone());
                chineseData.put("email", req.getEmail());
                chineseData.put("appliedPosition", req.getAppliedPosition());
                chineseData.put("graduateSchool", req.getGraduateSchool());
                chineseData.put("graduationDate", req.getGraduationDate());
                chineseData.put("educationLevel", req.getEducationLevel());
                chineseData.put("major", req.getMajor());
                chineseData.put("workExperience", req.getWorkExperience());
                chineseData.put("education", req.getEducation());
                chineseData.put("projectExperience", req.getProjectExperience());
                chineseData.put("skills", req.getSkills());
                chineseData.put("certifications", req.getCertifications());
                chineseData.put("researchAchievements", req.getResearchAchievements());
            } else if (request instanceof ResumeUpdateRequest) {
                ResumeUpdateRequest req = (ResumeUpdateRequest) request;
                chineseData.put("name", req.getName());
                chineseData.put("gender", req.getGender());
                chineseData.put("birthDate", req.getBirthDate());
                chineseData.put("phone", req.getPhone());
                chineseData.put("email", req.getEmail());
                chineseData.put("appliedPosition", req.getAppliedPosition());
                chineseData.put("graduateSchool", req.getGraduateSchool());
                chineseData.put("graduationDate", req.getGraduationDate());
                chineseData.put("educationLevel", req.getEducationLevel());
                chineseData.put("major", req.getMajor());
                chineseData.put("workExperience", req.getWorkExperience());
                chineseData.put("education", req.getEducation());
                chineseData.put("projectExperience", req.getProjectExperience());
                chineseData.put("skills", req.getSkills());
                chineseData.put("certifications", req.getCertifications());
                chineseData.put("researchAchievements", req.getResearchAchievements());
            }

            llmService.generateEnglishAndSummaryAsync(resumeId, chineseData);
        } catch (Exception e) {
            log.warn("触发异步翻译失败 - resumeId: {}", resumeId, e);
        }
    }

    @Override
    @Transactional
    public void saveEnglishAndSummaryFromTranslation(Integer resumeId, Map<String, Object> translationResult) {
        // 将 {english, summary} 包装成兼容格式
        Map<String, Object> wrapped = wrapTranslationResult(translationResult);

        // 保存英文版
        saveEnglishResume(resumeId, wrapped);
        // 保存检索摘要
        saveResumeSummary(resumeId, wrapped);

        log.info("异步翻译完成 - resumeId: {}", resumeId);
    }

    /**
     * 将 {english, summary} 包装成 {english, summary} 以兼容现有方法
     */
    private Map<String, Object> wrapTranslationResult(Map<String, Object> result) {
        Map<String, Object> wrapped = new HashMap<>();
        wrapped.put("english", result.get("english"));
        wrapped.put("summary", result.get("summary"));
        return wrapped;
    }
}
