package cn.iocoder.yudao.module.iot.controller.admin.thingmodel;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.iot.controller.admin.thingmodel.vo.*;
import cn.iocoder.yudao.module.iot.core.util.ModbusUtils;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.IotThingModelDO;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotThingModelTypeEnum;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;
import cn.iocoder.yudao.module.iot.service.thingmodel.IotThingModelService;

import com.google.common.base.Objects;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.filterList;

@Tag(name = "管理后台 - IoT 产品物模型")
@RestController
@RequestMapping("/iot/thing-model")
@Validated
public class IotThingModelController {

    @Resource
    private IotThingModelService thingModelService;
    @Resource
    private IotProductService productService;

    @PostMapping("/create")
    @Operation(summary = "创建产品物模型")
    @PreAuthorize("@ss.hasPermission('iot:thing-model:create')")
    public CommonResult<Long> createThingModel(@Valid @RequestBody IotThingModelSaveReqVO createReqVO) {
        return success(thingModelService.createThingModel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新产品物模型")
    @PreAuthorize("@ss.hasPermission('iot:thing-model:update')")
    public CommonResult<Boolean> updateThingModel(@Valid @RequestBody IotThingModelSaveReqVO updateReqVO) {
        thingModelService.updateThingModel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除产品物模型")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('iot:thing-model:delete')")
    public CommonResult<Boolean> deleteThingModel(@RequestParam("id") Long id) {
        thingModelService.deleteThingModel(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得产品物模型")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('iot:thing-model:query')")
    public CommonResult<IotThingModelRespVO> getThingModel(@RequestParam("id") Long id) {
        IotThingModelDO thingModel = thingModelService.getThingModel(id);
        return success(BeanUtils.toBean(thingModel, IotThingModelRespVO.class));
    }

    @GetMapping("/get-tsl")
    @Operation(summary = "获得产品物模型 TSL")
    @Parameter(name = "productId", description = "产品 ID", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:thing-model:query')")
    public CommonResult<IotThingModelTSLRespVO> getThingModelTsl(@RequestParam("productId") Long productId) {
        // 1. 获得产品
        IotProductDO product = productService.getProduct(productId);
        if (product == null) {
            return success(null);
        }
        IotThingModelTSLRespVO tslRespVO = new IotThingModelTSLRespVO()
                .setProductId(product.getId()).setProductKey(product.getProductKey());
        // 2. 获得物模型定义
        List<IotThingModelDO> thingModels = thingModelService.getThingModelListByProductId(productId);
        tslRespVO.setProperties(convertList(filterList(thingModels, item ->
                        Objects.equal(IotThingModelTypeEnum.PROPERTY.getType(), item.getType())), IotThingModelDO::getProperty))
                .setServices(convertList(filterList(thingModels, item ->
                        Objects.equal(IotThingModelTypeEnum.SERVICE.getType(), item.getType())), IotThingModelDO::getService))
                .setEvents(convertList(filterList(thingModels, item ->
                        Objects.equal(IotThingModelTypeEnum.EVENT.getType(), item.getType())), IotThingModelDO::getEvent));
        return success(tslRespVO);
    }

    @GetMapping("/list")
    @Operation(summary = "获得产品物模型列表")
    @PreAuthorize("@ss.hasPermission('iot:thing-model:query')")
    public CommonResult<List<IotThingModelRespVO>> getThingModelListByProductId(@Valid IotThingModelListReqVO reqVO) {
        List<IotThingModelDO> list = thingModelService.getThingModelList(reqVO);
        return success(BeanUtils.toBean(list, IotThingModelRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得产品物模型分页")
    @PreAuthorize("@ss.hasPermission('iot:thing-model:query')")
    public CommonResult<PageResult<IotThingModelRespVO>> getThingModelPage(@Valid IotThingModelPageReqVO pageReqVO) {
        PageResult<IotThingModelDO> pageResult = thingModelService.getProductThingModelPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, IotThingModelRespVO.class));
    }

    @PostMapping("/calculate-modbus-command")
    @Operation(summary = "计算 Modbus 命令（用于前端自动生成）")
    @PreAuthorize("@ss.hasPermission('iot:thing-model:create')")
    public CommonResult<Map<String, String>> calculateModbusCommand(@RequestBody Map<String, Object> params) {
        // 获取参数
        Long productId = Long.parseLong(params.get("productId").toString());
        Integer registerAddress = Integer.parseInt(params.get("registerAddress").toString());
        Integer functionCode = Integer.parseInt(params.get("functionCode").toString());
        Integer registerCount = Integer.parseInt(params.get("registerCount").toString());
        Integer byteOrder = Integer.parseInt(params.get("byteOrder").toString());

        // 获取产品信息
        IotProductDO product = productService.getProduct(productId);
        if (product == null || product.getModbusSlaveId() == null) {
            throw new IllegalArgumentException("产品不存在或未配置 Modbus 从站 ID");
        }

        // 生成 Modbus 命令
        // byteOrder: 1=ABCD(大端,CRC高位在前), 2=CDAB(小端,CRC低位在前)
        ModbusUtils.ModbusCommand command = ModbusUtils.generateReadCommand(
                product.getModbusSlaveId(), 
                functionCode,
                registerAddress,
                registerCount,
                byteOrder == 1  // true=ABCD(大端), false=CDAB(小端)
        );

        // 返回结果
        Map<String, String> result = new HashMap<>();
        result.put("fullFrame", command.getFullFrame());
        result.put("crcHex", command.getCrcHex());
        return success(result);
    }

}
