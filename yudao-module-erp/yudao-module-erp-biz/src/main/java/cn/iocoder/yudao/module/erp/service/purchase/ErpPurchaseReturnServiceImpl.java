package cn.iocoder.yudao.module.erp.service.purchase;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.number.MoneyUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns.ErpPurchaseReturnPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns.ErpPurchaseReturnSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.*;
import cn.iocoder.yudao.module.erp.dal.mysql.purchase.*;
import cn.iocoder.yudao.module.erp.dal.redis.no.ErpNoRedisDAO;
import cn.iocoder.yudao.module.erp.enums.ErpAuditStatus;
import cn.iocoder.yudao.module.erp.enums.stock.ErpStockRecordBizTypeEnum;
import cn.iocoder.yudao.module.erp.service.finance.ErpAccountService;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import cn.iocoder.yudao.module.erp.service.stock.ErpStockRecordService;
import cn.iocoder.yudao.module.erp.service.stock.bo.ErpStockRecordCreateReqBO;
import cn.iocoder.yudao.module.system.service.dict.DictDataService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.*;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

// TODO 芋艿：记录操作日志

/**
 * ERP 采购退货 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ErpPurchaseReturnServiceImpl implements ErpPurchaseReturnService {

    @Resource
    private ErpPurchaseReturnMapper purchaseReturnMapper;
    @Resource
    private ErpPurchaseInMapper purchaseInMapper;
    @Resource
    private ErpPurchaseReturnItemMapper purchaseReturnItemMapper;
    @Resource
    private ErpPurchaseInItemsQrMapper erpPurchaseInItemsQrMapper;

    @Resource
    private ErpPurchaseReturnItemsQrMapper purchaseReturnItemsQrMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;

    @Resource
    private ErpProductService productService;
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private ErpPurchaseOrderService purchaseOrderService;
    @Resource
    private ErpAccountService accountService;
    @Resource
    private ErpStockRecordService stockRecordService;

    @Resource
    private ErpPurchaseInItemsQrMapper purchaseInItemsQrMapper;

    @Resource
    private DictDataService dictDataService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createPurchaseReturn(ErpPurchaseReturnSaveReqVO createReqVO) {
        // 1.1 校验采购订单已审核
        ErpPurchaseOrderDO purchaseOrder = purchaseOrderService.validatePurchaseOrder(createReqVO.getOrderId());
        // 1.2 校验退货项的有效性
        List<ErpPurchaseReturnItemDO> purchaseReturnItems = validatePurchaseReturnItems(createReqVO.getItems());
        // 1.2.1 检验二维码数量与采购退货项数量是否一致
        List<ErpPurchaseReturnSaveReqVO.Item> items = createReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            //判断当前item是否一物一码
            ErpPurchaseReturnSaveReqVO.Item item = items.get(i);
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(PURCHASE_RETURN_ITEMS_QR_COUNT_NOT_EQUAL);
            } else if (item.getIfQr() == 0) {
                String[] qrSplit = item.getQrcodes().split("\\n");
                List<String> list = Arrays.stream(qrSplit).toList();
                qrStrList.addAll(list);
            }
        }
        // 1.2.2 检验二维码是否重复
        int size = qrStrList.size();
        Set<String> set = new HashSet<>(qrStrList);
        if (size != set.size()) {
            throw exception(PURCHASE_RETURN_ITEMS_QR_REPEAT);
        }

        // 1.2.4 检验二维码是否已经存在数据库里
        LambdaQueryWrapper<ErpPurchaseReturnItemsQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpPurchaseReturnItemsQrDO.class).in(ErpPurchaseReturnItemsQrDO::getQr, qrStrList);
        List<ErpPurchaseReturnItemsQrDO> qrDOList = purchaseReturnItemsQrMapper.selectList(lambdaQueryWrapper);
        if (CollUtil.isNotEmpty(qrDOList)) {
            throw exception(PURCHASE_RETURN_ITEMS_QR_EXISTS);
        }
        // 1.2.5 检验二维码是否来着采购入库单
        Long orderId = createReqVO.getOrderId();
        List<ErpPurchaseInDO> erpPurchaseInDOS = purchaseInMapper.selectListByOrderId(orderId);
        if (CollUtil.isEmpty(erpPurchaseInDOS)) {
            throw exception(PURCHASE_IN_NO_EXISTS);
        }
        List<Long> inIds = erpPurchaseInDOS.stream().map(ErpPurchaseInDO::getId).toList();
        LambdaQueryWrapper<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = Wrappers.lambdaQuery(ErpPurchaseInItemsQrDO.class);
        erpPurchaseInItemsQrDOLambdaQueryWrapper.in(ErpPurchaseInItemsQrDO::getInId, inIds);
        List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOS = erpPurchaseInItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
        if (CollUtil.isEmpty(erpPurchaseInItemsQrDOS)) {
            throw exception(PURCHASE_IN_ITEMS_QR_NOT_EXISTS);
        }
        List<String> qrInList = erpPurchaseInItemsQrDOS.stream().map(ErpPurchaseInItemsQrDO::getQr).toList();
        //如果qrInList包含qrStrList中的元素，则说明二维码已经存在于采购入库单中
        if (!CollUtil.containsAll(qrInList, qrStrList)) {
            throw exception(PURCHASE_IN_ITEMS_QR_NOT_EXISTS);
        }
        // 1.3 校验结算账户
        accountService.validateAccount(createReqVO.getAccountId());
        // 1.4 生成退货单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.PURCHASE_RETURN_NO_PREFIX);
        if (purchaseReturnMapper.selectByNo(no) != null) {
            throw exception(PURCHASE_RETURN_NO_EXISTS);
        }

        // 2.1 插入退货
        ErpPurchaseReturnDO purchaseReturn = BeanUtils.toBean(createReqVO, ErpPurchaseReturnDO.class, in -> in
                        .setNo(no).setStatus(ErpAuditStatus.PROCESS.getStatus()))
                .setOrderNo(purchaseOrder.getNo()).setSupplierId(purchaseOrder.getSupplierId());
        calculateTotalPrice(purchaseReturn, purchaseReturnItems);
        purchaseReturnMapper.insert(purchaseReturn);
        // 2.2 插入退货项
        purchaseReturnItems.forEach(o -> o.setReturnId(purchaseReturn.getId()));

        purchaseReturnItemMapper.insertBatch(purchaseReturnItems);
        // 2.3 插入退货项二维码
        List<ErpPurchaseReturnItemsQrDO> qrList = new ArrayList<>();
        for (int i = 0; i < purchaseReturnItems.size(); i++) {
            //判断当前item是否一物一码
            ErpPurchaseReturnSaveReqVO.Item item = items.get(i);
            if (item.getIfQr() == 0) {
                String[] qrs = item.getQrcodes().split("\\n");
                // 2.3.1 构建入库项二维码
                for (String qr : qrs) {
                    ErpPurchaseReturnItemsQrDO erpPurchaseInItemsQrDO = BeanUtil.toBean(purchaseReturnItems.get(i), ErpPurchaseReturnItemsQrDO.class);
                    erpPurchaseInItemsQrDO.setReturnId(purchaseReturn.getId());
                    erpPurchaseInItemsQrDO.setQr(qr);
                    erpPurchaseInItemsQrDO.setOrderReturnItemId(purchaseReturnItems.get(i).getId());
                    erpPurchaseInItemsQrDO.setId(null);
                    qrList.add(erpPurchaseInItemsQrDO);
                }
            }
        }
        purchaseReturnItemsQrMapper.insertBatch(qrList);


        // 3. 更新采购订单的退货数量
        updatePurchaseOrderReturnCount(createReqVO.getOrderId());
        return purchaseReturn.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePurchaseReturn(ErpPurchaseReturnSaveReqVO updateReqVO) {
        // 1.1 校验存在
        ErpPurchaseReturnDO purchaseReturn = validatePurchaseReturnExists(updateReqVO.getId());
        if (ErpAuditStatus.APPROVE.getStatus().equals(purchaseReturn.getStatus())) {
            throw exception(PURCHASE_RETURN_UPDATE_FAIL_APPROVE, purchaseReturn.getNo());
        }
        // 1.2 校验采购订单已审核
        ErpPurchaseOrderDO purchaseOrder = purchaseOrderService.validatePurchaseOrder(updateReqVO.getOrderId());
        // 1.3 校验结算账户
        accountService.validateAccount(updateReqVO.getAccountId());
        // 1.4 校验订单项的有效性
        List<ErpPurchaseReturnItemDO> purchaseReturnItems = validatePurchaseReturnItems(updateReqVO.getItems());
//        1.5修改采购退货单校验
        validateReturnItemsQrInExists(updateReqVO);


        // 2.1 更新退货
        ErpPurchaseReturnDO updateObj = BeanUtils.toBean(updateReqVO, ErpPurchaseReturnDO.class)
                .setOrderNo(purchaseOrder.getNo()).setSupplierId(purchaseOrder.getSupplierId());
        calculateTotalPrice(updateObj, purchaseReturnItems);
        purchaseReturnMapper.updateById(updateObj);
        // 2.2 更新退货项
        updatePurchaseReturnItemList(updateReqVO.getId(), purchaseReturnItems);

        // 3.1 更新采购订单的出库数量
        updatePurchaseOrderReturnCount(updateObj.getOrderId());
        // 3.2 注意：如果采购订单编号变更了，需要更新“老”采购订单的出库数量
        if (ObjectUtil.notEqual(purchaseReturn.getOrderId(), updateObj.getOrderId())) {
            updatePurchaseOrderReturnCount(purchaseReturn.getOrderId());
        }
        deleteOrInsertqr(updateReqVO);
    }

    private void calculateTotalPrice(ErpPurchaseReturnDO purchaseReturn, List<ErpPurchaseReturnItemDO> purchaseReturnItems) {
        purchaseReturn.setTotalCount(getSumValue(purchaseReturnItems, ErpPurchaseReturnItemDO::getCount, BigDecimal::add));
        purchaseReturn.setTotalProductPrice(getSumValue(purchaseReturnItems, ErpPurchaseReturnItemDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO));
        purchaseReturn.setTotalTaxPrice(getSumValue(purchaseReturnItems, ErpPurchaseReturnItemDO::getTaxPrice, BigDecimal::add, BigDecimal.ZERO));
        purchaseReturn.setTotalPrice(purchaseReturn.getTotalProductPrice().add(purchaseReturn.getTotalTaxPrice()));
        // 计算优惠价格
        if (purchaseReturn.getDiscountPercent() == null) {
            purchaseReturn.setDiscountPercent(BigDecimal.ZERO);
        }
        purchaseReturn.setDiscountPrice(MoneyUtils.priceMultiplyPercent(purchaseReturn.getTotalPrice(), purchaseReturn.getDiscountPercent()));
        purchaseReturn.setTotalPrice(purchaseReturn.getTotalPrice().subtract(purchaseReturn.getDiscountPrice()).add(purchaseReturn.getOtherPrice()));
    }

    private void updatePurchaseOrderReturnCount(Long orderId) {
        // 1.1 查询采购订单对应的采购出库单列表
        List<ErpPurchaseReturnDO> purchaseReturns = purchaseReturnMapper.selectListByOrderId(orderId);
        // 1.2 查询对应的采购订单项的退货数量
        Map<Long, BigDecimal> returnCountMap = purchaseReturnItemMapper.selectOrderItemCountSumMapByReturnIds(
                convertList(purchaseReturns, ErpPurchaseReturnDO::getId));
        // 2. 更新采购订单的出库数量
        purchaseOrderService.updatePurchaseOrderReturnCount(orderId, returnCountMap);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePurchaseReturnStatus(Long id, Integer status) {
        boolean approve = ErpAuditStatus.APPROVE.getStatus().equals(status);
        // 1.1 校验存在
        ErpPurchaseReturnDO purchaseReturn = validatePurchaseReturnExists(id);
        // 1.2 校验状态
        if (purchaseReturn.getStatus().equals(status)) {
            throw exception(approve ? PURCHASE_RETURN_APPROVE_FAIL : PURCHASE_RETURN_PROCESS_FAIL);
        }
        // 1.3 校验已退款
        if (!approve && purchaseReturn.getRefundPrice().compareTo(BigDecimal.ZERO) > 0) {
            throw exception(PURCHASE_RETURN_PROCESS_FAIL_EXISTS_REFUND);
        }

        // 2. 更新状态
        int updateCount = purchaseReturnMapper.updateByIdAndStatus(id, purchaseReturn.getStatus(),
                new ErpPurchaseReturnDO().setStatus(status));
        if (updateCount == 0) {
            throw exception(approve ? PURCHASE_RETURN_APPROVE_FAIL : PURCHASE_RETURN_PROCESS_FAIL);
        }

        // 3. 变更库存
        List<ErpPurchaseReturnItemDO> purchaseReturnItems = purchaseReturnItemMapper.selectListByReturnId(id);
        //回去所有的入库项编号
        List<Long> purchaseReturnItemIds = convertList(purchaseReturnItems, ErpPurchaseReturnItemDO::getId);
        //通过入库编号查询所有的二维码
        LambdaQueryWrapper<ErpPurchaseReturnItemsQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpPurchaseReturnItemsQrDO.class).in(ErpPurchaseReturnItemsQrDO::getOrderReturnItemId, purchaseReturnItemIds);
        List<ErpPurchaseReturnItemsQrDO> qrDOList = purchaseReturnItemsQrMapper.selectList(lambdaQueryWrapper);
        //通过入库项编号分组，二维码列表
        Map<Long, List<ErpPurchaseReturnItemsQrDO>> qrDoMap = qrDOList.stream().collect(Collectors.groupingBy(ErpPurchaseReturnItemsQrDO::getOrderReturnItemId));

        Integer bizType = approve ? ErpStockRecordBizTypeEnum.PURCHASE_RETURN.getType()
                : ErpStockRecordBizTypeEnum.PURCHASE_RETURN_CANCEL.getType();
        purchaseReturnItems.forEach(purchaseReturnItem -> {
            BigDecimal count = approve ? purchaseReturnItem.getCount().negate() : purchaseReturnItem.getCount();
            List<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOS = qrDoMap.get(purchaseReturnItem.getId());
            List<String> qrs = new ArrayList<>();
            if (CollUtil.isNotEmpty(erpPurchaseReturnItemsQrDOS)) {
                //获取所有的二维码
                erpPurchaseReturnItemsQrDOS.stream().filter(e -> StrUtil.isNotBlank(e.getQr())).forEach(e -> {
                            List<String> list = Arrays.asList(e.getQr().split("\n"));
                            qrs.addAll(list);
                        }
                );
            }
            stockRecordService.createStockRecord(new ErpStockRecordCreateReqBO(
                    purchaseReturnItem.getProductId(), purchaseReturnItem.getWarehouseId(), purchaseReturnItem.getWarehouseLocationId(), count,
                    bizType, purchaseReturnItem.getReturnId(), purchaseReturnItem.getId(), purchaseReturn.getNo(), qrs));
        });
    }

    @Override
    public void updatePurchaseReturnRefundPrice(Long id, BigDecimal refundPrice) {
        ErpPurchaseReturnDO purchaseReturn = purchaseReturnMapper.selectById(id);
        if (purchaseReturn.getRefundPrice().equals(refundPrice)) {
            return;
        }
        if (refundPrice.compareTo(purchaseReturn.getTotalPrice()) > 0) {
            throw exception(PURCHASE_RETURN_FAIL_REFUND_PRICE_EXCEED, refundPrice, purchaseReturn.getTotalPrice());
        }
        purchaseReturnMapper.updateById(new ErpPurchaseReturnDO().setId(id).setRefundPrice(refundPrice));
    }

    private List<ErpPurchaseReturnItemDO> validatePurchaseReturnItems(List<ErpPurchaseReturnSaveReqVO.Item> list) {
        // 1. 校验产品存在
        List<ErpProductDO> productList = productService.validProductList(
                convertSet(list, ErpPurchaseReturnSaveReqVO.Item::getProductId));
        Map<Long, ErpProductDO> productMap = convertMap(productList, ErpProductDO::getId);
        // 2. 转化为 ErpPurchaseReturnItemDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, ErpPurchaseReturnItemDO.class, item -> {
            item.setProductUnitId(productMap.get(item.getProductId()).getUnitId());
            item.setTotalPrice(MoneyUtils.priceMultiply(item.getProductPrice(), item.getCount()));
            if (item.getTotalPrice() == null) {
                return;
            }
            if (item.getTaxPercent() != null) {
                item.setTaxPrice(MoneyUtils.priceMultiplyPercent(item.getTotalPrice(), item.getTaxPercent()));
            }
        }));
    }

    private void updatePurchaseReturnItemList(Long id, List<ErpPurchaseReturnItemDO> newList) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<ErpPurchaseReturnItemDO> oldList = purchaseReturnItemMapper.selectListByReturnId(id);
        List<List<ErpPurchaseReturnItemDO>> diffList = diffList(oldList, newList, // id 不同，就认为是不同的记录
                (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setReturnId(id));
            purchaseReturnItemMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            purchaseReturnItemMapper.updateBatch(diffList.get(1));
            //同步采购退货qr表
            Set<Long> itemsId = diffList.get(1).stream().map(ErpPurchaseReturnItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpPurchaseReturnItemDOLambdaQueryWrapper.in(ErpPurchaseReturnItemsQrDO::getOrderReturnItemId,itemsId);
            List<ErpPurchaseReturnItemsQrDO> oldErpPurchaseInItemsQrDOS = purchaseReturnItemsQrMapper.selectList(erpPurchaseReturnItemDOLambdaQueryWrapper);
            if (!oldErpPurchaseInItemsQrDOS.isEmpty()){
                HashMap<Long,ErpPurchaseReturnItemDO> erpPurchaseReturnItemDOHashMap = new HashMap<>();//利用HashMap索引更快
                List<ErpPurchaseReturnItemsQrDO> updateErpSaleOutItemsQrDO =new ArrayList<>();
                for (ErpPurchaseReturnItemDO erpPurchaseReturnItemDO : diffList.get(1)) {
                    erpPurchaseReturnItemDOHashMap.put(erpPurchaseReturnItemDO.getId(), erpPurchaseReturnItemDO);
                }

                for (ErpPurchaseReturnItemsQrDO newErpPurchaseReturnItemsQrDO : oldErpPurchaseInItemsQrDOS) {//比对同步qr表
                    if (erpPurchaseReturnItemDOHashMap.containsKey(newErpPurchaseReturnItemsQrDO.getOrderReturnItemId())){

                        //价格，货位方面变动
                        ErpPurchaseReturnItemDO erpPurchaseReturnItemDO = erpPurchaseReturnItemDOHashMap.get(newErpPurchaseReturnItemsQrDO.getOrderReturnItemId());
                        newErpPurchaseReturnItemsQrDO.setWarehouseId(erpPurchaseReturnItemDO.getWarehouseId());
                        newErpPurchaseReturnItemsQrDO.setWarehouseLocationId(erpPurchaseReturnItemDO.getWarehouseLocationId());
                        newErpPurchaseReturnItemsQrDO.setProductPrice(erpPurchaseReturnItemDO.getProductPrice());
                        newErpPurchaseReturnItemsQrDO.setTaxPercent(erpPurchaseReturnItemDO.getTaxPercent());
                        if ( erpPurchaseReturnItemDO.getProductPrice() == null || erpPurchaseReturnItemDO.getTaxPercent() == null) {
                            newErpPurchaseReturnItemsQrDO.setTaxPrice(BigDecimal.ZERO);
                        }else {
                            newErpPurchaseReturnItemsQrDO.setTaxPrice(erpPurchaseReturnItemDO.getProductPrice().multiply(erpPurchaseReturnItemDO.getTaxPercent()));
                        }
                        updateErpSaleOutItemsQrDO.add(newErpPurchaseReturnItemsQrDO);
                    }
                }
                purchaseReturnItemsQrMapper.updateBatch(updateErpSaleOutItemsQrDO);

            }

        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            purchaseReturnItemMapper.deleteBatchIds(convertList(diffList.get(2), ErpPurchaseReturnItemDO::getId));
            //同步删除，采购退货qr表
            Set<Long> itemsId = diffList.get(2).stream().map(ErpPurchaseReturnItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpPurchaseReturnItemsQrDOLambdaQueryWrapper.in(ErpPurchaseReturnItemsQrDO::getOrderReturnItemId,itemsId);
            List<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOS = purchaseReturnItemsQrMapper.selectList(erpPurchaseReturnItemsQrDOLambdaQueryWrapper);
            if (!erpPurchaseReturnItemsQrDOS.isEmpty()){
                purchaseReturnItemsQrMapper.deleteByIds(erpPurchaseReturnItemsQrDOS);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deletePurchaseReturn(List<Long> ids) {
        // 1. 校验不处于已审批
        List<ErpPurchaseReturnDO> purchaseReturns = purchaseReturnMapper.selectBatchIds(ids);
        if (CollUtil.isEmpty(purchaseReturns)) {
            return;
        }
        purchaseReturns.forEach(purchaseReturn -> {
            if (ErpAuditStatus.APPROVE.getStatus().equals(purchaseReturn.getStatus())) {
                throw exception(PURCHASE_RETURN_DELETE_FAIL_APPROVE, purchaseReturn.getNo());
            }
        });

        // 2. 遍历删除，并记录操作日志
        purchaseReturns.forEach(purchaseReturn -> {
            // 2.1 删除订单
            purchaseReturnMapper.deleteById(purchaseReturn.getId());
            // 2.2 删除订单项
            purchaseReturnItemMapper.deleteByReturnId(purchaseReturn.getId());
            // 2.3 删除订单项二维码
            purchaseReturnItemsQrMapper.deleteByReturnId(purchaseReturn.getId());

            // 2.3 更新采购订单的出库数量
            updatePurchaseOrderReturnCount(purchaseReturn.getOrderId());
        });

    }

    private ErpPurchaseReturnDO validatePurchaseReturnExists(Long id) {
        ErpPurchaseReturnDO purchaseReturn = purchaseReturnMapper.selectById(id);
        if (purchaseReturn == null) {
            throw exception(PURCHASE_RETURN_NOT_EXISTS);
        }
        return purchaseReturn;
    }

    //        修改采购退货单
//        a)判断需要扫描数与实际扫描数是否一致
//        b)判断是否扫描的有重复二维码
//        c)判断二维码是否已经存在于数据库（防止重复退货）
//        d)判断二维码是否来自于采购入库单
    private void validateReturnItemsQrInExists(ErpPurchaseReturnSaveReqVO updateReqVO) {

        //a)判断需要扫描数与实际扫描数是否一致
        List<ErpPurchaseReturnSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpPurchaseReturnSaveReqVO.Item item : items) {
            //判断当前item是否一物一码
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(PURCHASE_RETURN_ITEMS_QR_INCONSISTEN_QUANTITY);
            } else if (item.getIfQr() == 0) {
                String[] qrSplit = item.getQrcodes().split("\\n");
                List<String> list = Arrays.stream(qrSplit).toList();
                qrStrList.addAll(list);
            }
        }
        //b)判断是否扫描的有重复二维码
        int size = qrStrList.size();
        Set<String> set = new HashSet<>(qrStrList);
        if(size!=set.size()){
            throw exception(PURCHASE_RETURN_ITEMS_QR_REPEAT_TH);
        }
        //根据字典查询，判断二维码是否规范
        if (qrStrList.isEmpty()){
            return;
        }
        dictDataService.validateQrcodes(qrStrList);

        // 1.5.3 检验二维码是否已经存在数据库里

        //1.5.3.1查询库中设备二维码
        LambdaQueryWrapper<ErpPurchaseReturnItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemsQrDOLambdaQueryWrapper.eq(ErpPurchaseReturnItemsQrDO::getReturnId,updateReqVO.getId());
        List<ErpPurchaseReturnItemsQrDO> erpPurchaseInItemsQrDOS = purchaseReturnItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
        List<String> qrList = erpPurchaseInItemsQrDOS.stream()
                .map(ErpPurchaseReturnItemsQrDO::getQr)
                .toList();

        Set<String> set2 = new HashSet<>(qrList);
        List<String> result = new ArrayList<>();
        // 找出 传递参数 中不在根据 采购退货id 获取数据库 里的元素
        for (String str : qrStrList) {
            if (!set2.contains(str)) {
                result.add(str);
            }
        }

//        //查询数据库有无此二维码
        if(CollUtil.isNotEmpty(result)){
            LambdaQueryWrapper<ErpPurchaseReturnItemsQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpPurchaseReturnItemsQrDO.class).in(ErpPurchaseReturnItemsQrDO::getQr, result);
            List<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOS = purchaseReturnItemsQrMapper.selectList(lambdaQueryWrapper);
            if(CollUtil.isNotEmpty(erpPurchaseReturnItemsQrDOS)){
                throw exception(PURCHASE_RETURN_ITEMS_QR_EXISTS_TH);
            }
        }
       //获取in_id
        LambdaQueryWrapper<ErpPurchaseInDO> erpPurchaseInDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInDOLambdaQueryWrapper.eq(ErpPurchaseInDO::getOrderId,updateReqVO.getOrderId());
        List<ErpPurchaseInDO> erpPurchaseInDOS = purchaseInMapper.selectList(erpPurchaseInDOLambdaQueryWrapper);
        Set<Long> inIds = erpPurchaseInDOS.stream().map(ErpPurchaseInDO::getId).collect(Collectors.toSet());

        //        d)判断二维码是否来自于采购入库单
        LambdaQueryWrapper<ErpPurchaseInItemsQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpPurchaseInItemsQrDO.class)
                .in(ErpPurchaseInItemsQrDO::getInId,inIds)
                .in(ErpPurchaseInItemsQrDO::getQr, qrStrList);

        List<ErpPurchaseInItemsQrDO> purchaseInItemsQrDOList = purchaseInItemsQrMapper.selectList(lambdaQueryWrapper);
        List<String> qrInList = purchaseInItemsQrDOList.stream()
                .map(ErpPurchaseInItemsQrDO::getQr)
                .toList();
        Set<String> set3 = new HashSet<>(qrInList);
        List<String> qrNotExists = new ArrayList<>();
        for (String str : qrStrList) {
            if (!set3.contains(str)) {
                qrNotExists.add(str);
            }
        }
        if(CollUtil.isNotEmpty(qrNotExists)) {
            throw exception(PURCHASE_IN_ITEMS_QR_NOT_EXISTS);
        }

    }

    @Override
    public ErpPurchaseReturnDO getPurchaseReturn(Long id) {
        return purchaseReturnMapper.selectById(id);
    }

    @Override
    public ErpPurchaseReturnDO validatePurchaseReturn(Long id) {
        ErpPurchaseReturnDO purchaseReturn = getPurchaseReturn(id);
        if (ObjectUtil.notEqual(purchaseReturn.getStatus(), ErpAuditStatus.APPROVE.getStatus())) {
            throw exception(PURCHASE_RETURN_NOT_APPROVE);
        }
        return purchaseReturn;
    }

    @Override
    public PageResult<ErpPurchaseReturnDO> getPurchaseReturnPage(ErpPurchaseReturnPageReqVO pageReqVO) {
        return purchaseReturnMapper.selectPage(pageReqVO);
    }

    // ==================== 采购退货项 ====================

    @Override
    public List<ErpPurchaseReturnItemDO> getPurchaseReturnItemListByReturnId(Long returnId) {
        return purchaseReturnItemMapper.selectListByReturnId(returnId);
    }

    @Override
    public List<ErpPurchaseReturnItemDO> getPurchaseReturnItemListByReturnIds(Collection<Long> returnIds) {
        if (CollUtil.isEmpty(returnIds)) {
            return Collections.emptyList();
        }
        return purchaseReturnItemMapper.selectListByReturnIds(returnIds);
    }

    // ==================== 采购退货二维码 ====================
    private void deleteOrInsertqr(ErpPurchaseReturnSaveReqVO updateReqVO){
        List<String> insertQrList = new ArrayList<>();
        List<String> deleteQrList = new ArrayList<>();
        List<ErpPurchaseReturnItemsQrDO> inesertErpPurchaseReturnItemsQrDOS = new ArrayList<>();

        for (ErpPurchaseReturnSaveReqVO.Item item : updateReqVO.getItems()) {
            if (item.getInsertQrList() !=null &&!item.getInsertQrList().isEmpty()){//新增qr
                insertQrList.addAll(item.getInsertQrList());
                for (String qr : item.getInsertQrList()) {
                    ErpPurchaseReturnItemsQrDO erpSaleReturnItemsQrDO = BeanUtil.toBean(item, ErpPurchaseReturnItemsQrDO.class);
                    erpSaleReturnItemsQrDO.setReturnId(updateReqVO.getId());
                    erpSaleReturnItemsQrDO.setQr(qr);
                    erpSaleReturnItemsQrDO.setOrderReturnItemId(item.getId());

                    if (item.getTaxPrice() == null || item.getCount() == null || item.getCount().compareTo(BigDecimal.ZERO) == 0) {
                        erpSaleReturnItemsQrDO.setTaxPrice(BigDecimal.ZERO);
                    }else {
                        erpSaleReturnItemsQrDO.setTaxPercent(item.getTaxPrice().divide(item.getCount(), 5, RoundingMode.HALF_UP));
                    }
                    erpSaleReturnItemsQrDO.setId(null);
                    inesertErpPurchaseReturnItemsQrDOS.add(erpSaleReturnItemsQrDO);
                }
            }
            if (item.getInsertQrList() !=null && !item.getDeleteQrList().isEmpty()){//删除qr
                deleteQrList.addAll(item.getDeleteQrList());

            }
        }


        if (!insertQrList.isEmpty()) {//新增操作
            LambdaQueryWrapper<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpPurchaseReturnItemsQrDOLambdaQueryWrapper.in(ErpPurchaseReturnItemsQrDO::getQr, inesertErpPurchaseReturnItemsQrDOS);

            List<ErpPurchaseReturnItemsQrDO> erpSaleReturnItemsQrDOList = purchaseReturnItemsQrMapper.selectList(erpPurchaseReturnItemsQrDOLambdaQueryWrapper);
            if (erpSaleReturnItemsQrDOList.isEmpty()) {
                purchaseReturnItemsQrMapper.insertBatch(inesertErpPurchaseReturnItemsQrDOS);
            }
            else {
                throw exception(PURCHASE_RETURN_ITEMS_QR_EXISTS_TH);
            }
        }

        if (!deleteQrList.isEmpty()){//删除操作
            LambdaQueryWrapper<ErpPurchaseReturnItemsQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
            doLambdaQueryWrapper.in(ErpPurchaseReturnItemsQrDO::getQr,deleteQrList);
            List<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOList = purchaseReturnItemsQrMapper.selectList(doLambdaQueryWrapper);

            if (!erpPurchaseReturnItemsQrDOList.isEmpty()){
                Set<Long> deleteIds = erpPurchaseReturnItemsQrDOList.stream().map(ErpPurchaseReturnItemsQrDO::getId).collect(Collectors.toSet());
                purchaseReturnItemsQrMapper.deleteByIds(deleteIds);
            }

        }

    }

}