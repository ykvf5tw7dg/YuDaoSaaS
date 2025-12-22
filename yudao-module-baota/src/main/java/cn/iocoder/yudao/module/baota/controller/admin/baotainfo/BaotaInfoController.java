package cn.iocoder.yudao.module.baota.controller.admin.baotainfo;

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

import cn.iocoder.yudao.module.baota.controller.admin.baotainfo.vo.*;
import cn.iocoder.yudao.module.baota.dal.dataobject.baotainfo.BaotaInfoDO;
import cn.iocoder.yudao.module.baota.service.baotainfo.BaotaInfoService;

@Tag(name = "管理后台 - 客户宝塔信息")
@RestController
@RequestMapping("/baota/info")
@Validated
public class BaotaInfoController {

    @Resource
    private BaotaInfoService infoService;

    @PostMapping("/create")
    @Operation(summary = "创建客户宝塔信息")
    @PreAuthorize("@ss.hasPermission('baota:info:create')")
    public CommonResult<Long> createInfo(@Valid @RequestBody BaotaInfoSaveReqVO createReqVO) {
        return success(infoService.createInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新客户宝塔信息")
    @PreAuthorize("@ss.hasPermission('baota:info:update')")
    public CommonResult<Boolean> updateInfo(@Valid @RequestBody BaotaInfoSaveReqVO updateReqVO) {
        infoService.updateInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除客户宝塔信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('baota:info:delete')")
    public CommonResult<Boolean> deleteInfo(@RequestParam("id") Long id) {
        infoService.deleteInfo(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除客户宝塔信息")
                @PreAuthorize("@ss.hasPermission('baota:info:delete')")
    public CommonResult<Boolean> deleteInfoList(@RequestParam("ids") List<Long> ids) {
        infoService.deleteInfoListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得客户宝塔信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('baota:info:query')")
    public CommonResult<BaotaInfoRespVO> getInfo(@RequestParam("id") Long id) {
        BaotaInfoDO info = infoService.getInfo(id);
        return success(BeanUtils.toBean(info, BaotaInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得客户宝塔信息分页")
    @PreAuthorize("@ss.hasPermission('baota:info:query')")
    public CommonResult<PageResult<BaotaInfoRespVO>> getInfoPage(@Valid BaotaInfoPageReqVO pageReqVO) {
        PageResult<BaotaInfoDO> pageResult = infoService.getInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, BaotaInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出客户宝塔信息 Excel")
    @PreAuthorize("@ss.hasPermission('baota:info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInfoExcel(@Valid BaotaInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<BaotaInfoDO> list = infoService.getInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "客户宝塔信息.xls", "数据", BaotaInfoRespVO.class,
                        BeanUtils.toBean(list, BaotaInfoRespVO.class));
    }

}
