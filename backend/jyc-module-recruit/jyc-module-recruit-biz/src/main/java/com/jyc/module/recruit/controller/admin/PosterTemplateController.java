package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterGenerateReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateCreateReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplatePageReqVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateRespVO;
import com.jyc.module.recruit.controller.admin.vo.poster.PosterTemplateUpdateReqVO;
import com.jyc.module.recruit.convert.PosterTemplateConvert;
import com.jyc.module.recruit.dal.dataobject.PosterTemplateDO;
import com.jyc.module.recruit.service.OssService;
import com.jyc.module.recruit.service.PosterTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 海报模板管理 Controller
 */
@Tag(name = "管理后台 - 海报模板")
@RestController
@RequestMapping("/recruit/poster-template")
@Validated
public class PosterTemplateController {

    @Resource
    private PosterTemplateService posterTemplateService;

    @Resource
    private OssService ossService;

    @PostMapping("/create")
    @Operation(summary = "创建海报模板")
    @PreAuthorize("@ss.hasPermission('recruit:poster-template:create')")
    public CommonResult<Long> createTemplate(@Valid @RequestBody PosterTemplateCreateReqVO createReqVO) {
        return success(posterTemplateService.createTemplate(createReqVO));
    }

    @PostMapping("/upload-background")
    @Operation(summary = "上传海报背景图片")
    public CommonResult<String> uploadBackground(@RequestParam("file") MultipartFile file) throws Exception {
        return success(posterTemplateService.uploadBackground(file));
    }

    @GetMapping("/background-image")
    @Operation(summary = "获取海报背景图片")
    @PermitAll
    public void getBackgroundImage(@RequestParam("name") String objectName, HttpServletResponse response) throws IOException {
        byte[] imageBytes = posterTemplateService.getBackgroundImage(objectName);
        // 根据文件扩展名设置 Content-Type
        String contentType = "image/jpeg";
        if (objectName.toLowerCase().endsWith(".png")) {
            contentType = "image/png";
        } else if (objectName.toLowerCase().endsWith(".gif")) {
            contentType = "image/gif";
        } else if (objectName.toLowerCase().endsWith(".webp")) {
            contentType = "image/webp";
        }
        response.setContentType(contentType);
        response.getOutputStream().write(imageBytes);
    }

    @PutMapping("/update")
    @Operation(summary = "更新海报模板")
    @PreAuthorize("@ss.hasPermission('recruit:poster-template:update')")
    public CommonResult<Boolean> updateTemplate(@Valid @RequestBody PosterTemplateUpdateReqVO updateReqVO) {
        posterTemplateService.updateTemplate(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除海报模板")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:poster-template:delete')")
    public CommonResult<Boolean> deleteTemplate(@RequestParam("id") Long id) {
        posterTemplateService.deleteTemplate(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得海报模板")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('recruit:poster-template:query')")
    public CommonResult<PosterTemplateRespVO> getTemplate(@RequestParam("id") Long id) {
        PosterTemplateDO template = posterTemplateService.getTemplate(id);
        return success(PosterTemplateConvert.INSTANCE.convert(template));
    }

    @GetMapping("/page")
    @Operation(summary = "获得海报模板分页")
    @PreAuthorize("@ss.hasPermission('recruit:poster-template:query')")
    public CommonResult<PageResult<PosterTemplateRespVO>> getTemplatePage(@Valid PosterTemplatePageReqVO pageVO) {
        PageResult<PosterTemplateDO> pageResult = posterTemplateService.getTemplatePage(pageVO);
        return success(new PageResult<>(PosterTemplateConvert.INSTANCE.convertList(pageResult.getList()),
                pageResult.getTotal()));
    }

    @GetMapping("/list-all-simple")
    @Operation(summary = "获取海报模板精简信息列表", description = "只包含启用的模板，主要用于前端的下拉选项")
    public CommonResult<List<PosterTemplateRespVO>> getSimpleTemplateList() {
        List<PosterTemplateDO> list = posterTemplateService.getActiveTemplateList();
        return success(PosterTemplateConvert.INSTANCE.convertList(list));
    }

    @PutMapping("/toggle-status")
    @Operation(summary = "切换海报模板状态（启用/禁用）")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:poster-template:update')")
    public CommonResult<PosterTemplateRespVO> toggleStatus(@RequestParam("id") Long id) {
        PosterTemplateDO template = posterTemplateService.toggleStatus(id);
        return success(PosterTemplateConvert.INSTANCE.convert(template));
    }

    @PostMapping("/generate")
    @Operation(summary = "生成职位海报", description = "支持模板绘制和AI生成两种方式")
    public CommonResult<String> generatePoster(@Valid @RequestBody PosterGenerateReqVO reqVO) {
        String posterUrl = posterTemplateService.generatePoster(reqVO);
        return success(posterUrl);
    }

    @GetMapping("/generated-poster-image")
    @Operation(summary = "获取生成的海报图片")
    @PermitAll
    public void getGeneratedPosterImage(
            @RequestParam("name") String objectName, 
            HttpServletResponse response) throws IOException {
        
        byte[] imageBytes = ossService.downloadGeneratedPoster(objectName);
        
        String contentType = "image/png";
        if (objectName.toLowerCase().endsWith(".jpg") || objectName.toLowerCase().endsWith(".jpeg")) {
            contentType = "image/jpeg";
        } else if (objectName.toLowerCase().endsWith(".gif")) {
            contentType = "image/gif";
        } else if (objectName.toLowerCase().endsWith(".webp")) {
            contentType = "image/webp";
        }
        
        response.setContentType(contentType);
        response.getOutputStream().write(imageBytes);
    }
}