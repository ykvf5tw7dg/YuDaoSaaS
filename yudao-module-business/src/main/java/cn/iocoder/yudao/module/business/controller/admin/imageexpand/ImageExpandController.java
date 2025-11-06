package cn.iocoder.yudao.module.business.controller.admin.imageexpand;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.business.controller.admin.imageexpand.vo.*;
import cn.iocoder.yudao.module.business.dal.dataobject.imageexpand.ImageExpandDO;
import cn.iocoder.yudao.module.business.service.imageexpand.ImageExpandService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Tag(name = "管理后台 - 图片扩展")
@RestController
@RequestMapping("/business/image-expand")
@Validated
public class ImageExpandController {

    @Resource
    private ImageExpandService imageExpandService;

    @PostMapping("/create")
    @Operation(summary = "创建图片扩展")
    @PreAuthorize("@ss.hasPermission('business:image-expand:create')")
    public CommonResult<Long> createImageExpand(@Valid @RequestBody ImageExpandSaveReqVO createReqVO) {
        return success(imageExpandService.createImageExpand(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新图片扩展")
    @PreAuthorize("@ss.hasPermission('business:image-expand:update')")
    public CommonResult<Boolean> updateImageExpand(@Valid @RequestBody ImageExpandSaveReqVO updateReqVO) {
        imageExpandService.updateImageExpand(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除图片扩展")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('business:image-expand:delete')")
    public CommonResult<Boolean> deleteImageExpand(@RequestParam("id") Long id) {
        imageExpandService.deleteImageExpand(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除图片扩展")
                @PreAuthorize("@ss.hasPermission('business:image-expand:delete')")
    public CommonResult<Boolean> deleteImageExpandList(@RequestParam("ids") List<Long> ids) {
        imageExpandService.deleteImageExpandListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得图片扩展")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('business:image-expand:query')")
    public CommonResult<ImageExpandRespVO> getImageExpand(@RequestParam("id") Long id) {
        ImageExpandDO imageExpand = imageExpandService.getImageExpand(id);
        return success(BeanUtils.toBean(imageExpand, ImageExpandRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得图片扩展分页")
    @PreAuthorize("@ss.hasPermission('business:image-expand:query')")
    public CommonResult<PageResult<ImageExpandRespVO>> getImageExpandPage(@Valid ImageExpandPageReqVO pageReqVO) {
        PageResult<ImageExpandDO> pageResult = imageExpandService.getImageExpandPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ImageExpandRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出图片扩展 Excel")
    @PreAuthorize("@ss.hasPermission('business:image-expand:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportImageExpandExcel(@Valid ImageExpandPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ImageExpandDO> list = imageExpandService.getImageExpandPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "图片扩展.xls", "数据", ImageExpandRespVO.class,
                        BeanUtils.toBean(list, ImageExpandRespVO.class));
    }


    @GetMapping("/download")
    @Operation(summary = "下载图片扩展生成的图片（ZIP）")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('business:image-expand:query')")
    public void downloadImageExpand(@RequestParam Long id, HttpServletResponse response) throws IOException {
        imageExpandService.downloadImageExpand(id, response);
    }
    
}