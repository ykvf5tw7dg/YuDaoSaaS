package cn.iocoder.yudao.module.map.controller.admin.keywordsearch;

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

import cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.KeywordSearchDO;
import cn.iocoder.yudao.module.map.service.keywordsearch.KeywordSearchService;

@Tag(name = "管理后台 - 搜索记录")
@RestController
@RequestMapping("/map/keyword-search")
@Validated
public class KeywordSearchController {

    @Resource
    private KeywordSearchService keywordSearchService;

    @PostMapping("/create")
    @Operation(summary = "创建搜索记录")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:create')")
    public CommonResult<Long> createKeywordSearch(@Valid @RequestBody KeywordSearchSaveReqVO createReqVO) {
        return success(keywordSearchService.createKeywordSearch(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新搜索记录")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:update')")
    public CommonResult<Boolean> updateKeywordSearch(@Valid @RequestBody KeywordSearchSaveReqVO updateReqVO) {
        keywordSearchService.updateKeywordSearch(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除搜索记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('map:keyword-search:delete')")
    public CommonResult<Boolean> deleteKeywordSearch(@RequestParam("id") Long id) {
        keywordSearchService.deleteKeywordSearch(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得搜索记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:query')")
    public CommonResult<KeywordSearchRespVO> getKeywordSearch(@RequestParam("id") Long id) {
        KeywordSearchDO keywordSearch = keywordSearchService.getKeywordSearch(id);
        return success(BeanUtils.toBean(keywordSearch, KeywordSearchRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得搜索记录分页")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:query')")
    public CommonResult<PageResult<KeywordSearchRespVO>> getKeywordSearchPage(@Valid KeywordSearchPageReqVO pageReqVO) {
        PageResult<KeywordSearchDO> pageResult = keywordSearchService.getKeywordSearchPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, KeywordSearchRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出搜索记录 Excel")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportKeywordSearchExcel(@Valid KeywordSearchPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<KeywordSearchDO> list = keywordSearchService.getKeywordSearchPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "搜索记录.xls", "数据", KeywordSearchRespVO.class,
                        BeanUtils.toBean(list, KeywordSearchRespVO.class));
    }

}