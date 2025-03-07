package cn.iocoder.yudao.module.haoka.controller.admin.addressmapper;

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

import cn.iocoder.yudao.module.haoka.controller.admin.addressmapper.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.addressmapper.AddressMapperDO;
import cn.iocoder.yudao.module.haoka.service.addressmapper.AddressMapperService;

@Tag(name = "管理后台 - 打卡记录")
@RestController
@RequestMapping("/haoka/address-mapper")
@Validated
public class AddressMapperController {

    @Resource
    private AddressMapperService addressMapperService;

    @PostMapping("/create")
    @Operation(summary = "创建打卡记录")
    @PreAuthorize("@ss.hasPermission('haoka:address-mapper:create')")
    public CommonResult<Long> createAddressMapper(@Valid @RequestBody AddressMapperSaveReqVO createReqVO) {
        return success(addressMapperService.createAddressMapper(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新打卡记录")
    @PreAuthorize("@ss.hasPermission('haoka:address-mapper:update')")
    public CommonResult<Boolean> updateAddressMapper(@Valid @RequestBody AddressMapperSaveReqVO updateReqVO) {
        addressMapperService.updateAddressMapper(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除打卡记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('haoka:address-mapper:delete')")
    public CommonResult<Boolean> deleteAddressMapper(@RequestParam("id") Long id) {
        addressMapperService.deleteAddressMapper(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得打卡记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('haoka:address-mapper:query')")
    public CommonResult<AddressMapperRespVO> getAddressMapper(@RequestParam("id") Long id) {
        AddressMapperDO addressMapper = addressMapperService.getAddressMapper(id);
        return success(BeanUtils.toBean(addressMapper, AddressMapperRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得打卡记录分页")
    @PreAuthorize("@ss.hasPermission('haoka:address-mapper:query')")
    public CommonResult<PageResult<AddressMapperRespVO>> getAddressMapperPage(@Valid AddressMapperPageReqVO pageReqVO) {
        PageResult<AddressMapperDO> pageResult = addressMapperService.getAddressMapperPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AddressMapperRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出打卡记录 Excel")
    @PreAuthorize("@ss.hasPermission('haoka:address-mapper:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportAddressMapperExcel(@Valid AddressMapperPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<AddressMapperDO> list = addressMapperService.getAddressMapperPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "打卡记录.xls", "数据", AddressMapperRespVO.class,
                        BeanUtils.toBean(list, AddressMapperRespVO.class));
    }

}