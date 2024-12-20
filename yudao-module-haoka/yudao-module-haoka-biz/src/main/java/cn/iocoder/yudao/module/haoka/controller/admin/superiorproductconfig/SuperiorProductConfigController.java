package cn.iocoder.yudao.module.haoka.controller.admin.superiorproductconfig;

import cn.iocoder.yudao.module.haoka.controller.admin.product.vo.HaoKaProductRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapi.vo.SuperiorApiRespVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.product.HaoKaProductDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDO;
import cn.iocoder.yudao.module.haoka.service.product.HaoKaProductService;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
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
import java.util.stream.Collectors;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.haoka.controller.admin.superiorproductconfig.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorproductconfig.SuperiorProductConfigDO;
import cn.iocoder.yudao.module.haoka.service.superiorproductconfig.SuperiorProductConfigService;

@Tag(name = "管理后台 - 产品对接上游配置")
@RestController
@RequestMapping("/haoka/superior-product-config")
@Validated
public class SuperiorProductConfigController {

    @Resource
    private SuperiorProductConfigService superiorProductConfigService;

    @Resource
    private SuperiorApiService superiorApiService;
    @Resource
    private HaoKaProductService haoKaProductService;

    @PostMapping("/create")
    @Operation(summary = "创建产品对接上游配置")
    @PreAuthorize("@ss.hasPermission('haoka:superior-product-config:create')")
    public CommonResult<Long> createSuperiorProductConfig(@Valid @RequestBody SuperiorProductConfigSaveReqVO createReqVO) {
        return success(superiorProductConfigService.createSuperiorProductConfig(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产品对接上游配置")
    @PreAuthorize("@ss.hasPermission('haoka:superior-product-config:update')")
    public CommonResult<Boolean> updateSuperiorProductConfig(@Valid @RequestBody SuperiorProductConfigSaveReqVO updateReqVO) {
        superiorProductConfigService.updateSuperiorProductConfig(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产品对接上游配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('haoka:superior-product-config:delete')")
    public CommonResult<Boolean> deleteSuperiorProductConfig(@RequestParam("id") Long id) {
        superiorProductConfigService.deleteSuperiorProductConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产品对接上游配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('haoka:superior-product-config:query')")
    public CommonResult<SuperiorProductConfigRespVO> getSuperiorProductConfig(@RequestParam("id") Long id) {
        SuperiorProductConfigDO superiorProductConfig = superiorProductConfigService.getSuperiorProductConfig(id);
        SuperiorApiDO superiorApi = superiorApiService.getSuperiorApi(superiorProductConfig.getHaokaSuperiorApiId());
        HaoKaProductDO haoKaProduct = haoKaProductService.getHaoKaProduct(superiorProductConfig.getHaokaProductId());
        SuperiorProductConfigRespVO bean = BeanUtils.toBean(superiorProductConfig, SuperiorProductConfigRespVO.class);
        bean.setSuperiorApiRespVO(BeanUtils.toBean(superiorApi, SuperiorApiRespVO.class));
        bean.setHaoKaProductRespVO(BeanUtils.toBean(haoKaProduct, HaoKaProductRespVO.class));
        return success(bean);
    }

    @GetMapping("/page")
    @Operation(summary = "获得产品对接上游配置分页")
    @PreAuthorize("@ss.hasPermission('haoka:superior-product-config:query')")
    public CommonResult<PageResult<SuperiorProductConfigRespVO>> getSuperiorProductConfigPage(@Valid SuperiorProductConfigPageReqVO pageReqVO) {
        PageResult<SuperiorProductConfigDO> pageResult = superiorProductConfigService.getSuperiorProductConfigPage(pageReqVO);
        if (pageResult.getList().isEmpty()){
            return success(BeanUtils.toBean(pageResult, SuperiorProductConfigRespVO.class));
        }

        Map<Long, SuperiorApiDO> superiorApi = superiorApiService
                .listByIds(pageResult.getList()
                        .stream()
                        .map(SuperiorProductConfigDO::getHaokaSuperiorApiId)
                        .collect(Collectors.toList())
                ).stream().collect(Collectors.toMap(SuperiorApiDO::getId, obj -> obj));

        Map<Long, HaoKaProductDO> haoKaProduct = haoKaProductService
                .listByIds(pageResult.getList()
                        .stream()
                        .map(SuperiorProductConfigDO::getHaokaProductId)
                        .collect(Collectors.toList()))
                .stream()
                .collect(Collectors.toMap(HaoKaProductDO::getId, obj -> obj));

        PageResult<SuperiorProductConfigRespVO> result = BeanUtils.toBean(pageResult, SuperiorProductConfigRespVO.class);
        result.getList().forEach(one -> {
            HaoKaProductDO source = haoKaProduct.get(one.getHaokaProductId());
            if (source != null) {
                one.setHaoKaProductRespVO(BeanUtils.toBean(source, HaoKaProductRespVO.class));
            }
            SuperiorApiDO superiorApiDO = superiorApi.get(one.getHaokaSuperiorApiId());
            if (superiorApiDO != null) {
                one.setSuperiorApiRespVO(BeanUtils.toBean(superiorApiDO, SuperiorApiRespVO.class));
            }
        });

        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出产品对接上游配置 Excel")
    @PreAuthorize("@ss.hasPermission('haoka:superior-product-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSuperiorProductConfigExcel(@Valid SuperiorProductConfigPageReqVO pageReqVO,
                                                 HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SuperiorProductConfigDO> list = superiorProductConfigService.getSuperiorProductConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "产品对接上游配置.xls", "数据", SuperiorProductConfigRespVO.class,
                BeanUtils.toBean(list, SuperiorProductConfigRespVO.class));
    }

}
