package cn.iocoder.yudao.module.crm.controller.admin.visitor;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDeviceMapDO;
import cn.iocoder.yudao.module.crm.service.visitor.CrmVisitorQrDeviceMapService;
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
import java.util.stream.Collectors;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDO;
import cn.iocoder.yudao.module.crm.service.visitor.CrmVisitorQrService;

@Tag(name = "管理后台 - CRM 访客码")
@RestController
@RequestMapping("/crm/crm-visitor-qr")
@Validated
public class CrmVisitorQrController {

    @Resource
    private CrmVisitorQrService crmVisitorQrService;

    @Resource
    private CrmVisitorQrDeviceMapService crmVisitorQrDeviceMapService;

    /**
     * 续期
     * @param crmVisitorQrChangeTimeReqVO
     * @return
     */
    @PutMapping("/xq")
    @Operation(summary = "续期")
    @PreAuthorize("@ss.hasPermission('crm:crm-visitor-qr:xq')")
    public CommonResult<Boolean> xq(@Valid @RequestBody CrmVisitorQrChangeTimeReqVO crmVisitorQrChangeTimeReqVO) {
        return success(crmVisitorQrService.xq(crmVisitorQrChangeTimeReqVO));
    }


    @PutMapping("/change-status")
    @Operation(summary = "修改CRM 访客码状态")
    @PreAuthorize("@ss.hasPermission('crm:crm-visitor-qr:cancel')")
    public CommonResult<Boolean> changeStatus(@Valid @RequestBody CrmVisitorQrChangeStatusReqVO changeStatusReqVO) {
        return success(crmVisitorQrService.changeStatus(changeStatusReqVO));
    }

    @PostMapping("/create")
    @Operation(summary = "创建CRM 访客码")
    @PreAuthorize("@ss.hasPermission('crm:crm-visitor-qr:create')")
    public CommonResult<Long> createCrmVisitorQr(@Valid @RequestBody CrmVisitorQrSaveReqVO createReqVO) {
        return success(crmVisitorQrService.createCrmVisitorQr(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新CRM 访客码")
    @PreAuthorize("@ss.hasPermission('crm:crm-visitor-qr:update')")
    public CommonResult<Boolean> updateCrmVisitorQr(@Valid @RequestBody CrmVisitorQrSaveReqVO updateReqVO) {
        crmVisitorQrService.updateCrmVisitorQr(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除CRM 访客码")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('crm:crm-visitor-qr:delete')")
    public CommonResult<Boolean> deleteCrmVisitorQr(@RequestParam("id") Long id) {
        crmVisitorQrService.deleteCrmVisitorQr(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得CRM 访客码")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:crm-visitor-qr:query')")
    public CommonResult<CrmVisitorQrRespVO> getCrmVisitorQr(@RequestParam("id") Long id) {
        CrmVisitorQrDO crmVisitorQr = crmVisitorQrService.getCrmVisitorQr(id);

        List<Long> ids = new ArrayList<>();
        ids.add(crmVisitorQr.getId());
        Map<Long, List<CrmVisitorQrDeviceMapDO>> deviceIdsByQrIdMap = crmVisitorQrDeviceMapService.getDeviceIdsByQrId(ids);
        CrmVisitorQrRespVO crmVisitorQrRespVO = BeanUtils.toBean(crmVisitorQr, CrmVisitorQrRespVO.class);
        List<CrmVisitorQrDeviceMapDO> crmVisitorQrDeviceMapDOList = deviceIdsByQrIdMap.get(crmVisitorQr.getId());
        List<Long> deviceIds = crmVisitorQrDeviceMapDOList.stream().map(CrmVisitorQrDeviceMapDO::getDeviceId).toList();
        crmVisitorQrRespVO.setDeviceIds(deviceIds);
        return success(crmVisitorQrRespVO);
    }

    @GetMapping("/page")
    @Operation(summary = "获得CRM 访客码分页")
    @PreAuthorize("@ss.hasPermission('crm:crm-visitor-qr:query')")
    public CommonResult<PageResult<CrmVisitorQrRespVO>> getCrmVisitorQrPage(@Valid CrmVisitorQrPageReqVO pageReqVO) {
        PageResult<CrmVisitorQrDO> pageResult = crmVisitorQrService.getCrmVisitorQrPage(pageReqVO);
//        List<Long> ids = pageResult.getList().stream().map(CrmVisitorQrDO::getId).toList();
//        if (CollUtil.isEmpty(ids)) {
            return success(BeanUtils.toBean(pageResult, CrmVisitorQrRespVO.class));
//        }
//        Map<Long, List<CrmVisitorQrDeviceMapDO>> deviceIdsByQrIdMap = crmVisitorQrDeviceMapService.getDeviceIdsByQrId(ids);
//        List<CrmVisitorQrRespVO> crmVisitorQrRespVOList = BeanUtils.toBean(pageResult.getList(), CrmVisitorQrRespVO.class);
//        for (CrmVisitorQrRespVO crmVisitorQrRespVO : crmVisitorQrRespVOList) {
//            List<CrmVisitorQrDeviceMapDO> crmVisitorQrDeviceMapDOList = deviceIdsByQrIdMap.get(crmVisitorQrRespVO.getId());
//            List<Long> deviceIds = crmVisitorQrDeviceMapDOList.stream().map(CrmVisitorQrDeviceMapDO::getDeviceId).toList();
//            crmVisitorQrRespVO.setDeviceIds(deviceIds);
//        }
//        PageResult<CrmVisitorQrRespVO> crmVisitorQrRespVOPageResult = new PageResult<>(crmVisitorQrRespVOList, pageResult.getTotal());
//        return success(crmVisitorQrRespVOPageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出CRM 访客码 Excel")
    @PreAuthorize("@ss.hasPermission('crm:crm-visitor-qr:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCrmVisitorQrExcel(@Valid CrmVisitorQrPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CrmVisitorQrDO> list = crmVisitorQrService.getCrmVisitorQrPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "CRM 访客码.xls", "数据", CrmVisitorQrRespVO.class,
                        BeanUtils.toBean(list, CrmVisitorQrRespVO.class));
    }

}