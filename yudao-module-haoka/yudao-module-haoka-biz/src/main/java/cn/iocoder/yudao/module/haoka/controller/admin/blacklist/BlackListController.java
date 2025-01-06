package cn.iocoder.yudao.module.haoka.controller.admin.blacklist;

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

import cn.iocoder.yudao.module.haoka.controller.admin.blacklist.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.blacklist.BlackListDO;
import cn.iocoder.yudao.module.haoka.service.blacklist.BlackListService;

@Tag(name = "管理后台 - 黑名单")
@RestController
@RequestMapping("/haoka/black-list")
@Validated
public class BlackListController {

    @Resource
    private BlackListService blackListService;

    @PostMapping("/create")
    @Operation(summary = "创建黑名单")
    @PreAuthorize("@ss.hasPermission('haoka:black-list:create')")
    public CommonResult<Long> createBlackList(@Valid @RequestBody BlackListSaveReqVO createReqVO) {
        return success(blackListService.createBlackList(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新黑名单")
    @PreAuthorize("@ss.hasPermission('haoka:black-list:update')")
    public CommonResult<Boolean> updateBlackList(@Valid @RequestBody BlackListSaveReqVO updateReqVO) {
        blackListService.updateBlackList(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除黑名单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('haoka:black-list:delete')")
    public CommonResult<Boolean> deleteBlackList(@RequestParam("id") Long id) {
        blackListService.deleteBlackList(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得黑名单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('haoka:black-list:query')")
    public CommonResult<BlackListRespVO> getBlackList(@RequestParam("id") Long id) {
        BlackListDO blackList = blackListService.getBlackList(id);
        return success(BeanUtils.toBean(blackList, BlackListRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得黑名单分页")
    @PreAuthorize("@ss.hasPermission('haoka:black-list:query')")
    public CommonResult<PageResult<BlackListRespVO>> getBlackListPage(@Valid BlackListPageReqVO pageReqVO) {
        PageResult<BlackListDO> pageResult = blackListService.getBlackListPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, BlackListRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出黑名单 Excel")
    @PreAuthorize("@ss.hasPermission('haoka:black-list:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportBlackListExcel(@Valid BlackListPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<BlackListDO> list = blackListService.getBlackListPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "黑名单.xls", "数据", BlackListRespVO.class,
                        BeanUtils.toBean(list, BlackListRespVO.class));
    }

}