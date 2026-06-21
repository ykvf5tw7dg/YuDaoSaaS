package cn.iocoder.yudao.module.shop.controller.admin.purchase;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.purchase.vo.*;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchaseOrderDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchaseOrderItemDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.purchase.ShopPurchasePaymentRecordDO;
import cn.iocoder.yudao.module.shop.framework.security.ShopSensitiveAccess;
import cn.iocoder.yudao.module.shop.service.purchase.ShopPurchaseOrderService;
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

@Tag(name = "管理后台 - Shop 进货记录")
@RestController
@RequestMapping("/shop/purchase-order")
@Validated
@ShopSensitiveAccess
public class ShopPurchaseOrderController {

    @Resource
    private ShopPurchaseOrderService purchaseOrderService;

    @PostMapping("/create")
    @Operation(summary = "创建进货单")
    @PreAuthorize("@ss.hasPermission('shop:purchase-order:create')")
    public CommonResult<Long> createPurchaseOrder(@Valid @RequestBody ShopPurchaseOrderCreateReqVO createReqVO) {
        return success(purchaseOrderService.createPurchaseOrder(createReqVO));
    }

    @PutMapping("/cancel")
    @Operation(summary = "取消进货单")
    @PreAuthorize("@ss.hasPermission('shop:purchase-order:cancel')")
    public CommonResult<Boolean> cancelPurchaseOrder(@Valid @RequestBody ShopPurchaseOrderCancelReqVO cancelReqVO) {
        purchaseOrderService.cancelPurchaseOrder(cancelReqVO);
        return success(true);
    }

    @PostMapping("/payment/create")
    @Operation(summary = "创建进货还款")
    @PreAuthorize("@ss.hasPermission('shop:purchase-payment:create')")
    public CommonResult<Long> createPurchasePayment(@Valid @RequestBody ShopPurchasePaymentCreateReqVO createReqVO) {
        return success(purchaseOrderService.createPurchasePayment(createReqVO));
    }

    @PutMapping("/payment/update")
    @Operation(summary = "修改进货还款")
    @PreAuthorize("@ss.hasPermission('shop:purchase-payment:update')")
    public CommonResult<Boolean> updatePurchasePayment(@Valid @RequestBody ShopPurchasePaymentUpdateReqVO updateReqVO) {
        purchaseOrderService.updatePurchasePayment(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/payment/delete")
    @Operation(summary = "删除进货还款")
    @Parameter(name = "id", description = "还款记录编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:purchase-payment:delete')")
    public CommonResult<Boolean> deletePurchasePayment(@RequestParam("id") Long id) {
        purchaseOrderService.deletePurchasePayment(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取进货单分页")
    @PreAuthorize("@ss.hasPermission('shop:purchase-order:query')")
    public CommonResult<PageResult<ShopPurchaseOrderRespVO>> getPurchaseOrderPage(
            @Validated ShopPurchaseOrderPageReqVO pageReqVO) {
        PageResult<ShopPurchaseOrderDO> pageResult = purchaseOrderService.getPurchaseOrderPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopPurchaseOrderRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得进货单")
    @Parameter(name = "id", description = "进货单编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:purchase-order:query')")
    public CommonResult<ShopPurchaseOrderRespVO> getPurchaseOrder(@RequestParam("id") Long id) {
        ShopPurchaseOrderDO order = purchaseOrderService.getPurchaseOrder(id);
        ShopPurchaseOrderRespVO respVO = BeanUtils.toBean(order, ShopPurchaseOrderRespVO.class);
        List<ShopPurchaseOrderItemDO> items = purchaseOrderService.getPurchaseOrderItemList(id);
        respVO.setItems(BeanUtils.toBean(items, ShopPurchaseOrderItemRespVO.class));
        return success(respVO);
    }

    @GetMapping("/payment/page")
    @Operation(summary = "获取进货还款分页")
    @PreAuthorize("@ss.hasPermission('shop:purchase-payment:query')")
    public CommonResult<PageResult<ShopPurchasePaymentRespVO>> getPurchasePaymentPage(
            @Validated ShopPurchasePaymentPageReqVO pageReqVO) {
        PageResult<ShopPurchasePaymentRecordDO> pageResult = purchaseOrderService.getPurchasePaymentPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopPurchasePaymentRespVO.class));
    }

}
