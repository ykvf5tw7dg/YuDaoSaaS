package cn.iocoder.yudao.module.haoka.controller.admin.address;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.haoka.api.ApiFrom;
import cn.iocoder.yudao.module.haoka.controller.admin.address.vo.AddressVo;
import cn.iocoder.yudao.module.haoka.service.address.HaoKaAddressService;
import cn.iocoder.yudao.module.haoka.service.api.ApiDealResp;
import cn.iocoder.yudao.module.haoka.service.api.OrderApiCreateParam;
import cn.iocoder.yudao.module.haoka.service.api.OrderApiCreateResp;
import cn.iocoder.yudao.module.haoka.service.api.strategy.LianTongApiDealStrategy;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 地址")
@RestController
@RequestMapping("/haoka/address")
@Validated
public class AddressAreaController {

    @Resource
    private HaoKaAddressService haoKaAddressService;


    @PermitAll
    @GetMapping("/get")
    @Operation(summary = "获得区县")
    @Parameter(name = "code", description = "编号", required = true, example = "1024")
    @Parameter(name = "level", description = "编号", required = true, example = "1024")
    public CommonResult<List<AddressVo>> getSubAddressList(@RequestParam(required = false) String code, @RequestParam AddressVo.Level level) {
        return success(haoKaAddressService.getSubAddressList(code, level));
    }


    @PermitAll
    @GetMapping("/getAllAddress")
    @Operation(summary = "获得省市县")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    public CommonResult<List<AddressVo>> getAllAddress() {
        return success(haoKaAddressService.getAllAddress());
    }

    @Autowired
    @Qualifier(ApiFrom.LianTongApiDealStrategy)
    private LianTongApiDealStrategy lianTongApiDealStrategy;

    @Operation(summary = "联通订单全部流程接口")
    @PostMapping("/preOrder")
    public CommonResult<ApiDealResp<OrderApiCreateResp>> proOrder(@RequestBody OrderApiCreateParam param) {
        ApiDealResp<OrderApiCreateResp> order = lianTongApiDealStrategy.createOrder(param);
        return success(order);
    }
}
