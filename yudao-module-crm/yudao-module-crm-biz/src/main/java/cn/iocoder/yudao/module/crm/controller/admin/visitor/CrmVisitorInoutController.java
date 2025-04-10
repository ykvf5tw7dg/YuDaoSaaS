package cn.iocoder.yudao.module.crm.controller.admin.visitor;

import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorInoutPageReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorInoutRespVO;
import cn.iocoder.yudao.module.crm.controller.admin.visitor.vo.CrmVisitorInoutSaveReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorDO;
import cn.iocoder.yudao.module.crm.dal.mysql.visitor.CrmVisitorMapper;
import cn.iocoder.yudao.module.crm.service.visitor.CrmVisitorService;
import cn.iocoder.yudao.module.system.dal.dataobject.device.SystemDeviceDO;
import cn.iocoder.yudao.module.system.service.device.SystemDeviceService;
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

import cn.iocoder.yudao.module.crm.dal.dataobject.visitor.CrmVisitorInoutDO;
import cn.iocoder.yudao.module.crm.service.visitor.CrmVisitorInoutService;

@Tag(name = "管理后台 - CRM 访客出入记录")
@RestController
@RequestMapping("/crm/visitor-inout")
@Validated
public class CrmVisitorInoutController {

    @Resource
    private CrmVisitorInoutService visitorInoutService;

    @Resource
    private CrmVisitorService crmVisitorService;

    @Resource
    private SystemDeviceService systemDeviceService;

    @PostMapping("/create")
    @Operation(summary = "创建CRM 访客出入记录")
    @PreAuthorize("@ss.hasPermission('crm:visitor-inout:create')")
    public CommonResult<Long> createVisitorInout(@Valid @RequestBody CrmVisitorInoutSaveReqVO createReqVO) {
        return success(visitorInoutService.createVisitorInout(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新CRM 访客出入记录")
    @PreAuthorize("@ss.hasPermission('crm:visitor-inout:update')")
    public CommonResult<Boolean> updateVisitorInout(@Valid @RequestBody CrmVisitorInoutSaveReqVO updateReqVO) {
        visitorInoutService.updateVisitorInout(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除CRM 访客出入记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('crm:visitor-inout:delete')")
    public CommonResult<Boolean> deleteVisitorInout(@RequestParam("id") Long id) {
        visitorInoutService.deleteVisitorInout(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得CRM 访客出入记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('crm:visitor-inout:query')")
    public CommonResult<CrmVisitorInoutRespVO> getVisitorInout(@RequestParam("id") Long id) {
        CrmVisitorInoutDO visitorInout = visitorInoutService.getVisitorInout(id);
        return success(BeanUtils.toBean(visitorInout, CrmVisitorInoutRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得CRM 访客出入记录分页")
    @PreAuthorize("@ss.hasPermission('crm:visitor-inout:query')")
    public CommonResult<PageResult<CrmVisitorInoutRespVO>> getVisitorInoutPage(@Valid CrmVisitorInoutPageReqVO pageReqVO) {
        PageResult<CrmVisitorInoutDO> pageResult = visitorInoutService.getVisitorInoutPage(pageReqVO);
        PageResult<CrmVisitorInoutRespVO> crmVisitorInoutRespVOPageResult = BeanUtils.toBean(pageResult, CrmVisitorInoutRespVO.class);
        List<CrmVisitorInoutRespVO> crmVisitorInoutRespVOS = crmVisitorInoutRespVOPageResult.getList();
       // 补充字段
        List<Long> visitorIds = new ArrayList<>();
        List<Long> deviceIds = new ArrayList<>();
        crmVisitorInoutRespVOS.forEach(visitorInoutRespVO -> {
            // 构建访客idList
            visitorIds.add(visitorInoutRespVO.getVisitorId());
            // 构建门禁idList
            deviceIds.add(visitorInoutRespVO.getDeviceId());
        });
        //查询访客信息
        Map<Long, CrmVisitorDO> crmVisitorListByIds = crmVisitorService.getCrmVisitorListByIds(visitorIds);
        //查询门禁信息
        Map<Long, SystemDeviceDO> systemDeviceListByIds = systemDeviceService.getSystemDeviceListByIds(deviceIds);

        //遍历赋值
        crmVisitorInoutRespVOS.forEach(visitorInoutRespVO -> {
            // 构建访客信息
            CrmVisitorDO crmVisitorDO = crmVisitorListByIds.get(visitorInoutRespVO.getVisitorId());
            if (crmVisitorDO != null) {
                visitorInoutRespVO.setVisitorName(crmVisitorDO.getVisitorName());
            }
            // 构建门禁信息
            SystemDeviceDO systemDeviceDO = systemDeviceListByIds.get(visitorInoutRespVO.getDeviceId());
            if (systemDeviceDO!= null) {
                visitorInoutRespVO.setDeviceName(systemDeviceDO.getName());
            }
        });
        crmVisitorInoutRespVOPageResult.setList(crmVisitorInoutRespVOS);

        return success(crmVisitorInoutRespVOPageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出CRM 访客出入记录 Excel")
    @PreAuthorize("@ss.hasPermission('crm:visitor-inout:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportVisitorInoutExcel(@Valid CrmVisitorInoutPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CrmVisitorInoutDO> list = visitorInoutService.getVisitorInoutPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "CRM 访客出入记录.xls", "数据", CrmVisitorInoutRespVO.class,
                        BeanUtils.toBean(list, CrmVisitorInoutRespVO.class));
    }

}