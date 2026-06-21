package cn.iocoder.yudao.module.shop.controller.admin.sale;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.sale.vo.*;
import cn.iocoder.yudao.module.shop.dal.dataobject.sale.ShopSaleOrderDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.sale.ShopSaleOrderItemDO;
import cn.iocoder.yudao.module.shop.service.sale.ShopSaleOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Shop 出售订单")
@RestController
@RequestMapping("/shop/sale-order")
@Validated
public class ShopSaleOrderController {

    @Resource
    private ShopSaleOrderService saleOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建出售订单")
    @PreAuthorize("@ss.hasPermission('shop:sale-order:create')")
    public CommonResult<Long> createSaleOrder(@Valid @RequestBody ShopSaleOrderCreateReqVO createReqVO) {
        return success(saleOrderService.createSaleOrder(createReqVO));
    }

    @PutMapping("/cancel")
    @Operation(summary = "取消出售订单")
    @PreAuthorize("@ss.hasPermission('shop:sale-order:cancel')")
    public CommonResult<Boolean> cancelSaleOrder(@Valid @RequestBody ShopSaleOrderCancelReqVO cancelReqVO) {
        saleOrderService.cancelSaleOrder(cancelReqVO);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取出售订单分页")
    @PreAuthorize("@ss.hasPermission('shop:sale-order:query')")
    public CommonResult<PageResult<ShopSaleOrderRespVO>> getSaleOrderPage(@Validated ShopSaleOrderPageReqVO pageReqVO) {
        PageResult<ShopSaleOrderDO> pageResult = saleOrderService.getSaleOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopSaleOrderRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得出售订单")
    @Parameter(name = "id", description = "出售订单编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:sale-order:query')")
    public CommonResult<ShopSaleOrderRespVO> getSaleOrder(@RequestParam("id") Long id) {
        ShopSaleOrderDO order = saleOrderService.getSaleOrder(id);
        ShopSaleOrderRespVO respVO = BeanUtils.toBean(order, ShopSaleOrderRespVO.class);
        List<ShopSaleOrderItemDO> items = saleOrderService.getSaleOrderItemList(id);
        respVO.setItems(BeanUtils.toBean(items, ShopSaleOrderItemRespVO.class));
        return success(respVO);
    }

}
