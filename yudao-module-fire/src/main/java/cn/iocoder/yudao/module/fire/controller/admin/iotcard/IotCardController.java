package cn.iocoder.yudao.module.fire.controller.admin.iotcard;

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

import cn.iocoder.yudao.module.fire.controller.admin.iotcard.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.iotcard.IotCardDO;
import cn.iocoder.yudao.module.fire.service.iotcard.IotCardService;

@Tag(name = "管理后台 - 物联网卡")
@RestController
@RequestMapping("/fire/iot-card")
@Validated
public class IotCardController {

    @Resource
    private IotCardService iotCardService;

    @PostMapping("/create")
    @Operation(summary = "创建物联网卡")
    @PreAuthorize("@ss.hasPermission('fire:iot-card:create')")
    public CommonResult<Long> createIotCard(@Valid @RequestBody IotCardSaveReqVO createReqVO) {
        return success(iotCardService.createIotCard(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新物联网卡")
    @PreAuthorize("@ss.hasPermission('fire:iot-card:update')")
    public CommonResult<Boolean> updateIotCard(@Valid @RequestBody IotCardSaveReqVO updateReqVO) {
        iotCardService.updateIotCard(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除物联网卡")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('fire:iot-card:delete')")
    public CommonResult<Boolean> deleteIotCard(@RequestParam("id") Long id) {
        iotCardService.deleteIotCard(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除物联网卡")
                @PreAuthorize("@ss.hasPermission('fire:iot-card:delete')")
    public CommonResult<Boolean> deleteIotCardList(@RequestParam("ids") List<Long> ids) {
        iotCardService.deleteIotCardListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物联网卡")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fire:iot-card:query')")
    public CommonResult<IotCardRespVO> getIotCard(@RequestParam("id") Long id) {
        IotCardDO iotCard = iotCardService.getIotCard(id);
        return success(BeanUtils.toBean(iotCard, IotCardRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得物联网卡分页")
    @PreAuthorize("@ss.hasPermission('fire:iot-card:query')")
    public CommonResult<PageResult<IotCardRespVO>> getIotCardPage(@Valid IotCardPageReqVO pageReqVO) {
        PageResult<IotCardDO> pageResult = iotCardService.getIotCardPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, IotCardRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物联网卡 Excel")
    @PreAuthorize("@ss.hasPermission('fire:iot-card:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportIotCardExcel(@Valid IotCardPageReqVO pageReqVO,
              @RequestParam(value = "ids", required = false) List<Long> ids,
              HttpServletResponse response) throws IOException {
        // 勾选了行：按勾选的 id 导出；否则按查询条件导出
        List<IotCardDO> list;
        if (ids != null && !ids.isEmpty()) {
            list = iotCardService.getIotCardListByIds(ids);
        } else {
            pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
            list = iotCardService.getIotCardPage(pageReqVO).getList();
        }
        // 导出 Excel
        ExcelUtils.write(response, "物联网卡.xls", "数据", IotCardRespVO.class,
                        BeanUtils.toBean(list, IotCardRespVO.class));
    }

}