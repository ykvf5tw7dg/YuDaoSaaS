package cn.iocoder.yudao.module.map.controller.admin.keywordsearch;

import cn.hutool.core.collection.CollUtil;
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
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo.*;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.KeywordSearchDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisBusinessDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisIndoorDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisNaviDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisPhotosDO;
import cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch.PoisDO;
import cn.iocoder.yudao.module.map.service.keywordsearch.KeywordSearchService;

@Tag(name = "管理后台 - 高德关键字搜索记录")
@RestController
@RequestMapping("/map/keyword-search")
@Validated
public class KeywordSearchController {

    @Resource
    private KeywordSearchService keywordSearchService;

    @PostMapping("/create")
    @Operation(summary = "创建高德关键字搜索记录")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:create')")
    public CommonResult<Long> createKeywordSearch(@Valid @RequestBody KeywordSearchSaveReqVO createReqVO) {
        return success(keywordSearchService.createKeywordSearch(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新高德关键字搜索记录")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:update')")
    public CommonResult<Boolean> updateKeywordSearch(@Valid @RequestBody KeywordSearchSaveReqVO updateReqVO) {
        keywordSearchService.updateKeywordSearch(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除高德关键字搜索记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('map:keyword-search:delete')")
    public CommonResult<Boolean> deleteKeywordSearch(@RequestParam("id") Long id) {
        keywordSearchService.deleteKeywordSearch(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得高德关键字搜索记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:query')")
    public CommonResult<KeywordSearchRespVO> getKeywordSearch(@RequestParam("id") Long id) {
        KeywordSearchDO keywordSearch = keywordSearchService.getKeywordSearch(id);
        return success(BeanUtils.toBean(keywordSearch, KeywordSearchRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得高德关键字搜索记录分页")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:query')")
    public CommonResult<PageResult<KeywordSearchRespVO>> getKeywordSearchPage(@Valid KeywordSearchPageReqVO pageReqVO) {
        pageReqVO.setPageSize(25);
        PageResult<KeywordSearchDO> pageResult = keywordSearchService.getKeywordSearchPage(pageReqVO);
        if (CollUtil.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }
        return success(BeanUtils.toBean(pageResult, KeywordSearchRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出高德关键字搜索记录 Excel")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportKeywordSearchExcel(@Valid KeywordSearchPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<KeywordSearchDO> list = keywordSearchService.getKeywordSearchPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "高德关键字搜索记录.xls", "数据", KeywordSearchRespVO.class,
                        BeanUtils.toBean(list, KeywordSearchRespVO.class));
    }

    // ==================== 子表（商业信息） ====================

    @GetMapping("/pois-business/get-by-key-search-id")
    @Operation(summary = "获得商业信息")
    @Parameter(name = "keySearchId", description = "搜索记录ID")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:query')")
    public CommonResult<PoisBusinessDO> getPoisBusinessByKeySearchId(@RequestParam("keySearchId") Long keySearchId) {
        return success(keywordSearchService.getPoisBusinessByKeySearchId(keySearchId));
    }

    // ==================== 子表（室内信息） ====================

    @GetMapping("/pois-indoor/get-by-key-search-id")
    @Operation(summary = "获得室内信息")
    @Parameter(name = "keySearchId", description = "搜索记录ID")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:query')")
    public CommonResult<PoisIndoorDO> getPoisIndoorByKeySearchId(@RequestParam("keySearchId") Long keySearchId) {
        return success(keywordSearchService.getPoisIndoorByKeySearchId(keySearchId));
    }

    // ==================== 子表（导航信息） ====================

    @GetMapping("/pois-navi/get-by-key-search-id")
    @Operation(summary = "获得导航信息")
    @Parameter(name = "keySearchId", description = "搜索记录ID")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:query')")
    public CommonResult<PoisNaviDO> getPoisNaviByKeySearchId(@RequestParam("keySearchId") Long keySearchId) {
        return success(keywordSearchService.getPoisNaviByKeySearchId(keySearchId));
    }

    // ==================== 子表（图片信息） ====================

    @GetMapping("/pois-photos/get-by-key-search-id")
    @Operation(summary = "获得图片信息")
    @Parameter(name = "keySearchId", description = "搜索记录ID")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:query')")
    public CommonResult<PoisPhotosDO> getPoisPhotosByKeySearchId(@RequestParam("keySearchId") Long keySearchId) {
        return success(keywordSearchService.getPoisPhotosByKeySearchId(keySearchId));
    }

    // ==================== 子表（基础信息） ====================

    @GetMapping("/pois/get-by-key-search-id")
    @Operation(summary = "获得基础信息")
    @Parameter(name = "keySearchId", description = "搜索记录ID")
    @PreAuthorize("@ss.hasPermission('map:keyword-search:query')")
    public CommonResult<PoisDO> getPoisByKeySearchId(@RequestParam("keySearchId") Long keySearchId) {
        return success(keywordSearchService.getPoisByKeySearchId(keySearchId));
    }

}