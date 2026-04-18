package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.fastjson.JSON;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeListResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeResponse;
import com.jyc.module.recruit.convert.ResumeConverter;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dto.OperationResultDTO;
import com.jyc.module.recruit.service.ResumeService;
import com.jyc.module.recruit.util.ResumeAttachmentMigrationTool;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.Min;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 简历控制器
 * 不再依赖Python服务，所有解析逻辑由Java实现
 * 统一使用驼峰命名
 */
@Tag(name = "管理后台 - 简历管理")
@RestController
@RequestMapping("/recruit/resume")
@Validated
public class ResumeController {

    private static final Logger log = LoggerFactory.getLogger(ResumeController.class);

    @Resource
    private ResumeService resumeService;

    @Resource
    private ResumeAttachmentMigrationTool migrationTool;

    /**
     * 获取所有简历
     */
    @GetMapping("/list")
    @Operation(summary = "获取所有简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<PageResult<ResumeListResponse>> getResumes() {
        List<ResumeDO> resumes = resumeService.getAllResumes();
        List<ResumeListResponse> responseList = ResumeConverter.INSTANCE.toListResponseList(resumes);
        PageResult<ResumeListResponse> pageResult = new PageResult<>(responseList, (long) responseList.size());
        return success(pageResult);
    }

    /**
     * 分页查询简历
     */
    @PostMapping("/page")
    @Operation(summary = "分页查询简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<PageResult<ResumeListResponse>> getResumesPaginated(@Valid @RequestBody ResumePageRequest request) {
        PageResult<ResumeDO> pageResult = resumeService.getResumesPaginated(request);
        List<ResumeListResponse> responseList = ResumeConverter.INSTANCE.toListResponseList(pageResult.getList());
        return success(new PageResult<>(responseList, pageResult.getTotal()));
    }

    /**
     * 根据ID获取简历详情
     */
    @GetMapping("/{resumeId}")
    @Operation(summary = "根据ID获取简历详情")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public CommonResult<ResumeResponse> getResume(@PathVariable @Min(1) Integer resumeId) {
        ResumeDO resume = resumeService.getResumeById(resumeId);
        ResumeResponse response = ResumeConverter.INSTANCE.convert(resume);
        return success(response);
    }

    /**
     * 创建新简历（支持文件上传）
     * 直接调用Java服务，数据使用驼峰命名
     */
    @PostMapping("/create")
    @Operation(summary = "创建新简历（支持文件上传）")
    @PreAuthorize("@ss.hasPermission('recruit:resume:create')")
    public CommonResult<ResumeDO> createResume(
            @RequestParam(value = "resumeFile", required = false) MultipartFile resumeFile,
            @RequestParam("data") String request) {

        log.info("创建简历请求 - data 参数内容长度: {}", request.length());

        // 解析前端发送的JSON数据（驼峰命名）
        Map<String, Object> dataMap = JSON.parseObject(request, Map.class);

        // 直接调用Java服务创建简历
        ResumeDO resume = resumeService.createResume(dataMap, resumeFile);
        return success(resume);
    }

    /**
     * 更新简历信息
     */
    @PutMapping("/{resumeId}")
    @Operation(summary = "更新简历信息")
    @PreAuthorize("@ss.hasPermission('recruit:resume:update')")
    public CommonResult<ResumeDO> updateResume(
            @PathVariable Integer resumeId,
            @Valid @RequestBody ResumeUpdateRequest request) {

        // 确保请求中的ID与路径参数一致
        request.setId(resumeId);
        ResumeDO resume = resumeService.updateResume(resumeId, request);
        return success(resume);
    }

    /**
     * 删除简历
     */
    @DeleteMapping("/{resumeId}")
    @Operation(summary = "删除简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:delete')")
    public CommonResult<String> deleteResume(@PathVariable Integer resumeId) {
        OperationResultDTO result = resumeService.deleteResume(resumeId);
        if (result.getSuccess()) {
            return CommonResult.success(result.getMessage());
        } else {
            return CommonResult.error(result.getErrorCode() != null ? result.getErrorCode() : 500,
                    result.getMessage());
        }
    }

    /**
     * 解析简历文件
     * 直接调用Java服务，使用LLM解析结构化数据
     * 返回驼峰命名的数据
     */
    @PostMapping("/parse-resume-file")
    @Operation(summary = "解析简历文件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:parse')")
    public CommonResult<Map<String, Object>> parseResumeFile(
            @RequestParam("resumeFile") MultipartFile file) {

        log.info("开始解析简历文件: {}", file.getOriginalFilename());

        // 调用Java服务解析文件（返回驼峰命名数据）
        Map<String, Object> parsedData = resumeService.parseResumeFile(file);

        log.info("简历解析完成 - 提取字段: {}", parsedData.keySet());

        return success(parsedData);
    }

    /**
     * 解析并创建简历（一步完成）
     */
    @PostMapping("/upload-and-create")
    @Operation(summary = "解析并创建简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:create')")
    public CommonResult<ResumeDO> uploadAndCreateResume(
            @RequestParam("resumeFile") MultipartFile file) {

        log.info("开始解析并创建简历: {}", file.getOriginalFilename());

        ResumeDO resume = resumeService.parseAndCreateResume(file);

        log.info("简历创建成功 - ID: {}, 姓名: {}", resume.getId(), resume.getName());
        return success(resume);
    }

    /**
     * 预览简历附件
     * 返回PDF流用于iframe预览
     */
    @GetMapping("/preview-attachment/{resumeId}")
    @Operation(summary = "预览简历附件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public void previewAttachment(@PathVariable Integer resumeId, HttpServletResponse response) {
        resumeService.previewAttachment(resumeId, response);
    }

    /**
     * 下载简历附件
     * 返回带自定义文件名的下载文件
     */
    @GetMapping("/download-attachment/{resumeId}")
    @Operation(summary = "下载简历附件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    public void downloadAttachment(@PathVariable Integer resumeId, HttpServletResponse response) {
        resumeService.downloadAttachment(resumeId, response);
    }

    /**
     * 迁移历史附件到OSS
     * 仅管理员可调用
     */
    @PostMapping("/migrate-attachments")
    @Operation(summary = "迁移历史附件到OSS")
    @PreAuthorize("@ss.hasPermission('recruit:resume:migrate')")
    public CommonResult<ResumeAttachmentMigrationTool.MigrationResult> migrateAttachments() {
        log.info("开始执行附件迁移...");
        ResumeAttachmentMigrationTool.MigrationResult result = migrationTool.migrate();
        return success(result);
    }
}