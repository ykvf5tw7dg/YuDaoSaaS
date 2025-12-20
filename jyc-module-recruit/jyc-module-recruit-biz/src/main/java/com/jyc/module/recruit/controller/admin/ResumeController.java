package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.excel.EasyExcel;
import com.jyc.module.recruit.controller.admin.dto.excel.ResumeImportDTO;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.service.ResumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 简历管理")
@RestController
@RequestMapping("/recruit/resume")
public class ResumeController {

    @Resource
    private ResumeService resumeService;
    @PostMapping("/import")
    @Operation(summary = "批量导入简历数据")
    @PreAuthorize("@ss.hasPermission('recruit:resume:create')")
    public CommonResult<Boolean> importData(@RequestParam("file") MultipartFile file) throws IOException {
        resumeService.importData(file);
        return success(true);
    }

    @GetMapping("/import-template")
    @Operation(summary = "下载导入模板")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    @ResponseBody
    public void importTemplate(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("简历数据导入模板", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        try {
            EasyExcel.write(response.getOutputStream(), ResumeImportDTO.class)
                    .autoCloseStream(false)
                    .sheet("简历信息")
                    .doWrite(Collections.emptyList());
        } finally {
            response.flushBuffer();
        }
    }

    @PostMapping("/create")
    @Operation(summary = "创建简历")
    public CommonResult<Long> createResume(@Valid @RequestBody ResumeDO resume) {
        return success(resumeService.createResume(resume));
    }

    @PutMapping("/update")
    @Operation(summary = "更新简历")
    public CommonResult updateResume(@Valid @RequestBody ResumeDO resume) {
        resumeService.updateResume(resume);
        return success("");
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除简历")
    public void deleteResume(@RequestParam("id") Long id) {
        resumeService.deleteResume(id);
    }

    @GetMapping("/get/{id}")
    @Operation(summary = "获取简历详情")
    public CommonResult<ResumeDO> getResume(@PathVariable("id") Long id) {
        return success(resumeService.getResume(id));
    }

    @GetMapping("/list")
    @Operation(summary = "获取简历列表")
    public CommonResult<List<ResumeDO>> getResumeList(@RequestParam("userId") Long userId) {
        return success(resumeService.getResumeList(userId));
    }

    @GetMapping("/page")
    @Operation(summary = "获取简历分页")
    public CommonResult<PageResult<ResumeDO>> getResumePage(@Valid ResumePageRequest request) {
        return success(resumeService.page(request));
    }

    @GetMapping("/download-attachment/{id}")
    @Operation(summary = "下载简历附件")
    @PreAuthorize("@ss.hasPermission('recruit:resume:query')")
    @ResponseBody
    public void downloadAttachment(@PathVariable("id") Long id, HttpServletResponse response) throws IOException {
        ResumeDO resume = resumeService.getResume(id);
        if (resume == null || resume.getResumeAttachment() == null || resume.getResumeAttachment().isEmpty()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        File file = new File(resume.getResumeAttachment());
        if (!file.exists()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        // 设置响应头
        String fileName = URLEncoder.encode(resume.getName() + "_简历附件", "UTF-8").replaceAll("\\+", "%20");
        response.setContentType("application/octet-stream");
        response.setCharacterEncoding("utf-8");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + getFileExtension(file.getName()));

        // 写入文件内容到响应流
        Path filePath = Paths.get(resume.getResumeAttachment());
        Files.copy(filePath, response.getOutputStream());
        response.flushBuffer();
    }

    private String getFileExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex > 0) {
            return fileName.substring(lastDotIndex);
        }
        return "";
    }
}
