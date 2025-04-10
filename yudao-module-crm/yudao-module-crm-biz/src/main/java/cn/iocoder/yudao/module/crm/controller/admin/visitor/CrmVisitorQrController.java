package cn.iocoder.yudao.module.crm.controller.admin.visitor;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.*;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorQrDeviceMapDO;
import cn.iocoder.yudao.module.crm.enums.common.CrmVisitorQrStatusEnum;
import cn.iocoder.yudao.module.crm.service.visitor.CrmVisitorInoutService;
import cn.iocoder.yudao.module.crm.service.visitor.CrmVisitorQrDeviceMapService;
import cn.iocoder.yudao.module.system.dal.dataobject.device.SystemDeviceDO;
import cn.iocoder.yudao.module.system.service.device.SystemDeviceService;
import jakarta.annotation.security.PermitAll;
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

    @Resource
    private SystemDeviceService systemDeviceService;

    @Resource
    private CrmVisitorInoutService crmVisitorInoutService;

    /**
     * 通过手机号查询访客码
     */
    @PermitAll
    @GetMapping("/select-by-mobile")
    public CommonResult<CrmVisitorQrRespVO> selectByPhone(@RequestParam("mobile") String mobile) {
        CrmVisitorQrDO crmVisitorQrDO = crmVisitorQrService.selectByPhone(mobile);
        return success(BeanUtils.toBean(crmVisitorQrDO, CrmVisitorQrRespVO.class));
    }

    /**
     * 检查访客码是否可以用来开门
     */
    @GetMapping("/check")
    @Operation(summary = "验证访客码是否可以用来开门")
    @PreAuthorize("@ss.hasPermission('crm:crm-visitor-qr:query')")
    public CommonResult<Boolean> checkCanOpen(@RequestParam("sn") String sn, @RequestParam("qrCode") String qrCode) {
        //先检查设备是否合法
        SystemDeviceDO systemDeviceDO = systemDeviceService.checkDevice(sn);
        if (systemDeviceDO == null) {
            return success(false);
        }
        // 再检测访客码是否合法
        CrmVisitorQrDO crmVisitorQrDO = crmVisitorQrService.checkQr(qrCode);
        // 再检查设备是否已经绑定了该访客码
        List<Long> qrIds = new ArrayList<>();
        qrIds.add(crmVisitorQrDO.getId());
        Map<Long, List<CrmVisitorQrDeviceMapDO>> deviceIdsByQrIdMap = crmVisitorQrDeviceMapService.getDeviceIdsByQrId(qrIds);
        List<CrmVisitorQrDeviceMapDO> crmVisitorQrDeviceMapDOList = deviceIdsByQrIdMap.get(crmVisitorQrDO.getId());
        if (CollUtil.isEmpty(crmVisitorQrDeviceMapDOList)) {
            return success(false);
        }
        //过滤状态为 1 的
        crmVisitorQrDeviceMapDOList = crmVisitorQrDeviceMapDOList.stream().filter(crmVisitorQrDeviceMapDO -> crmVisitorQrDeviceMapDO.getStatus().equals(CrmVisitorQrStatusEnum.NOT_EXPIRED.getStatus())).collect(Collectors.toList());
        // 再检查设备是否已经绑定了该访客码
        for (CrmVisitorQrDeviceMapDO crmVisitorQrDeviceMapDO : crmVisitorQrDeviceMapDOList) {
            if (crmVisitorQrDeviceMapDO.getDeviceId().equals(systemDeviceDO.getId())) {
                //记录访客进入
                CrmVisitorInoutSaveReqVO crmVisitorInoutSaveReqVO = new CrmVisitorInoutSaveReqVO();
                crmVisitorInoutSaveReqVO.setQrId(crmVisitorQrDO.getId());
                crmVisitorInoutSaveReqVO.setDeviceId(systemDeviceDO.getId());
                crmVisitorInoutSaveReqVO.setVisitorId(crmVisitorQrDO.getVisitorId());
                crmVisitorInoutSaveReqVO.setStatus(CommonStatusEnum.ENABLE.getStatus().toString());
                crmVisitorInoutService.createVisitorInout(crmVisitorInoutSaveReqVO);
                return success(true);
            }
        }
        return success(false);

    }

    /**
     * 续期
     *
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