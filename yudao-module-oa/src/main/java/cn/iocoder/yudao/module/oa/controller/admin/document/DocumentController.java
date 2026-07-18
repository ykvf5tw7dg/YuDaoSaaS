package cn.iocoder.yudao.module.oa.controller.admin.document;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.oa.controller.admin.document.vo.*;
import cn.iocoder.yudao.module.oa.dal.dataobject.document.DocumentDO;
import cn.iocoder.yudao.module.oa.service.document.DocumentService;
import cn.iocoder.yudao.module.oa.convert.DocumentConvert;

@Tag(name = "OA协同办公 - 公文管理")
@RestController
@RequestMapping("/oa/document")
@Validated
public class DocumentController {

    @Resource
    private DocumentService documentService;

    @PostMapping("/create")
    @Operation(summary = "创建公文")
    @PreAuthorize("@ss.hasPermission('oa:document:create')")
    public CommonResult<Long> createDocument(@Valid @RequestBody DocumentSaveReqVO createReqVO) {
        return success(documentService.createDocument(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新公文")
    @PreAuthorize("@ss.hasPermission('oa:document:update')")
    public CommonResult<Boolean> updateDocument(@Valid @RequestBody DocumentSaveReqVO updateReqVO) {
        documentService.updateDocument(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除公文")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('oa:document:delete')")
    public CommonResult<Boolean> deleteDocument(@RequestParam("id") Long id) {
        documentService.deleteDocument(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除公文")
    @PreAuthorize("@ss.hasPermission('oa:document:delete')")
    public CommonResult<Boolean> deleteDocumentList(@RequestParam("ids") List<Long> ids) {
        documentService.deleteDocumentListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得公文")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('oa:document:query')")
    public CommonResult<DocumentRespVO> getDocument(@RequestParam("id") Long id) {
        DocumentDO document = documentService.getDocument(id);
        return success(DocumentConvert.INSTANCE.convert(document));
    }

    @GetMapping("/page")
    @Operation(summary = "获得公文分页")
    @PreAuthorize("@ss.hasPermission('oa:document:query')")
    public CommonResult<PageResult<DocumentRespVO>> getDocumentPage(@Valid DocumentPageReqVO pageReqVO) {
        PageResult<DocumentDO> pageResult = documentService.getDocumentPage(pageReqVO);
        return success(DocumentConvert.INSTANCE.convertPage(pageResult));
    }

    @PutMapping("/publish")
    @Operation(summary = "发布公文")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('oa:document:update')")
    public CommonResult<Boolean> publishDocument(@RequestParam("id") Long id) {
        documentService.publishDocument(id);
        return success(true);
    }

    @PutMapping("/archive")
    @Operation(summary = "归档公文")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('oa:document:update')")
    public CommonResult<Boolean> archiveDocument(@RequestParam("id") Long id) {
        documentService.archiveDocument(id);
        return success(true);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出公文 Excel")
    @PreAuthorize("@ss.hasPermission('oa:document:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDocumentExcel(@Valid DocumentPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DocumentDO> list = documentService.getDocumentPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "公文管理.xls", "数据", DocumentRespVO.class,
                        DocumentConvert.INSTANCE.convertList(list));
    }

}
