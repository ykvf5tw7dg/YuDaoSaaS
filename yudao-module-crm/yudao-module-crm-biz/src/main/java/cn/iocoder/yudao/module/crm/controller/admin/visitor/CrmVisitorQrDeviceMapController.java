package cn.iocoder.yudao.module.crm.controller.admin.visitor;

import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.*;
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

import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDeviceMapDO;
import cn.iocoder.yudao.module.crm.service.visitor.CrmVisitorQrDeviceMapService;

@Tag(name = "管理后台 - CRM 访客码授权")
@RestController
@RequestMapping("/crm/visitor-qr-device-map")
@Validated
public class CrmVisitorQrDeviceMapController {

    @Resource
    private CrmVisitorQrDeviceMapService crmVisitorQrDeviceMapService;

    /**
     * 更改状态
     */
    @PutMapping("/change-status")
    @Operation(summary = "更改状态")
    @PreAuthorize("@ss.hasPermission('crm:visitor-qr-device-map:change-status')")
    public CommonResult<Boolean> changeStatus(@Valid @RequestBody CrmVisitorQrDeviceMapChangeStatusSaveReqVO changeStatusReqVO) {
        return success(crmVisitorQrDeviceMapService.changeStatus(changeStatusReqVO));
    }


    /**
     * 批量新增
     *
     * @param createReqVO
     * @return
     */
    @PostMapping("/create-batch")
    @Operation(summary = "批量新增CRM 访客码授权")
    @PreAuthorize("@ss.hasPermission('crm:visitor-qr-device-map:create')")
    public CommonResult<Boolean> createVisitorQrDeviceMapBatch(@Valid @RequestBody CrmVisitorQrDeviceMapBatchSaveReqVO createReqVO) {
        return success(crmVisitorQrDeviceMapService.createVisitorQrDeviceMapBatch(createReqVO));
    }

    @PostMapping("/create")
    @Operation(summary = "创建CRM 访客码授权")
    @PreAuthorize("@ss.hasPermission('crm:visitor-qr-device-map:create')")
    public CommonResult<Long> createVisitorQrDeviceMap(@Valid @RequestBody CrmVisitorQrDeviceMapSaveReqVO createReqVO) {
        return success(crmVisitorQrDeviceMapService.createVisitorQrDeviceMap(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新CRM 访客码授权")
    @PreAuthorize("@ss.hasPermission('crm:visitor-qr-device-map:update')")
    public CommonResult<Boolean> updateVisitorQrDeviceMap(@Valid @RequestBody CrmVisitorQrDeviceMapSaveReqVO updateReqVO) {
        crmVisitorQrDeviceMapService.updateVisitorQrDeviceMap(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除CRM 访客码授权")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('crm:visitor-qr-device-map:delete')")
    public CommonResult<Boolean> deleteVisitorQrDeviceMap(@RequestParam("id") Long id) {
        crmVisitorQrDeviceMapService.deleteVisitorQrDeviceMap(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得CRM 访客码授权")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:visitor-qr-device-map:query')")
    public CommonResult<CrmVisitorQrDeviceMapRespVO> getVisitorQrDeviceMap(@RequestParam("id") Long id) {
        CrmVisitorQrDeviceMapDO visitorQrDeviceMap = crmVisitorQrDeviceMapService.getVisitorQrDeviceMap(id);
        return success(BeanUtils.toBean(visitorQrDeviceMap, CrmVisitorQrDeviceMapRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得CRM 访客码授权分页")
    @PreAuthorize("@ss.hasPermission('crm:visitor-qr-device-map:query')")
    public CommonResult<PageResult<CrmVisitorQrDeviceMapRespVO>> getVisitorQrDeviceMapPage(@Valid CrmVisitorQrDeviceMapPageReqVO pageReqVO) {
        PageResult<CrmVisitorQrDeviceMapDO> pageResult = crmVisitorQrDeviceMapService.getVisitorQrDeviceMapPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CrmVisitorQrDeviceMapRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出CRM 访客码授权 Excel")
    @PreAuthorize("@ss.hasPermission('crm:visitor-qr-device-map:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportVisitorQrDeviceMapExcel(@Valid CrmVisitorQrDeviceMapPageReqVO pageReqVO,
                                              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CrmVisitorQrDeviceMapDO> list = crmVisitorQrDeviceMapService.getVisitorQrDeviceMapPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "CRM 访客码授权.xls", "数据", CrmVisitorQrDeviceMapRespVO.class,
                BeanUtils.toBean(list, CrmVisitorQrDeviceMapRespVO.class));
    }

}