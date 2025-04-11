package cn.iocoder.yudao.module.erp.service.sale;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.number.MoneyUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns.ErpSaleReturnPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns.ErpSaleReturnSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.*;
import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleReturnItemMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleReturnItemsQrMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleReturnMapper;
import cn.iocoder.yudao.module.erp.dal.redis.no.ErpNoRedisDAO;
import cn.iocoder.yudao.module.erp.enums.ErpAuditStatus;
import cn.iocoder.yudao.module.erp.enums.stock.ErpStockRecordBizTypeEnum;
import cn.iocoder.yudao.module.erp.service.finance.ErpAccountService;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import cn.iocoder.yudao.module.erp.service.stock.ErpStockRecordService;
import cn.iocoder.yudao.module.erp.service.stock.bo.ErpStockRecordCreateReqBO;
import cn.iocoder.yudao.module.erp.service.warehouse.WarehouseService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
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
 * ERP 销售退货 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ErpSaleReturnServiceImpl implements ErpSaleReturnService {

    @Resource
    private ErpSaleReturnMapper saleReturnMapper;
    @Resource
    private ErpSaleReturnItemMapper saleReturnItemMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;

    @Resource
    private ErpProductService productService;
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private ErpSaleOrderService saleOrderService;
    @Resource
    private ErpAccountService accountService;
    @Resource
    private ErpStockRecordService stockRecordService;

    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private ErpSaleReturnItemsQrMapper saleReturnItemsQrMapper;
    @Resource DictDataService dictDataService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSaleReturn(ErpSaleReturnSaveReqVO createReqVO) {
        // 1.1 校验销售订单已审核
        ErpSaleOrderDO saleOrder = saleOrderService.validateSaleOrder(createReqVO.getOrderId());
        // 1.2 校验退货项的有效性
        List<ErpSaleReturnItemDO> saleReturnItems = validateSaleReturnItems(createReqVO.getItems());
        // 1.3 校验结算账户
        accountService.validateAccount(createReqVO.getAccountId());
        // 1.4 校验销售人员
        if (createReqVO.getSaleUserId() != null) {
            adminUserApi.validateUser(createReqVO.getSaleUserId());
        }
        // 1.5 生成退货单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.SALE_RETURN_NO_PREFIX);
        if (saleReturnMapper.selectByNo(no) != null) {
            throw exception(SALE_RETURN_NO_EXISTS);
        }
        //1.6二维码相关校验
        validateCreateSaleReturnItemsQrInExists(createReqVO);

        // 2.1 插入退货
        ErpSaleReturnDO saleReturn = BeanUtils.toBean(createReqVO, ErpSaleReturnDO.class, in -> in
                .setNo(no).setStatus(ErpAuditStatus.PROCESS.getStatus()))
                .setOrderNo(saleOrder.getNo()).setCustomerId(saleOrder.getCustomerId());
        calculateTotalPrice(saleReturn, saleReturnItems);
        saleReturnMapper.insert(saleReturn);
        // 2.2 插入退货项
        saleReturnItems.forEach(o -> o.setReturnId(saleReturn.getId()));
        saleReturnItemMapper.insertBatch(saleReturnItems);

        //2.3 插入二维码
        List<ErpSaleReturnItemsQrDO> qrList = new ArrayList<>();
        for (int i = 0; i < saleReturnItems.size(); i++) {
            //判断当前item是否一物一码
            ErpSaleReturnSaveReqVO.Item item = createReqVO.getItems().get(i);
            if (item.getIfQr() == 0) {
                String[] qrs = item.getQrcodes().split("\\n");
                // 2.3.1 构建入库项二维码
                for (String qr : qrs) {
                    ErpSaleReturnItemsQrDO erpSaleReturnItemsQrDO = BeanUtil.toBean(saleReturnItems.get(i), ErpSaleReturnItemsQrDO.class);
                    erpSaleReturnItemsQrDO.setOutId(saleReturn.getId());
                    erpSaleReturnItemsQrDO.setQr(qr);
                    erpSaleReturnItemsQrDO.setReturnItemId(saleReturnItems.get(i).getId());
                    erpSaleReturnItemsQrDO.setId(null);
                    qrList.add(erpSaleReturnItemsQrDO);
                }
            }
        }
        saleReturnItemsQrMapper.insertBatch(qrList);

        // 3. 更新销售订单的退货数量
        updateSaleOrderReturnCount(createReqVO.getOrderId());
        return saleReturn.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleReturn(ErpSaleReturnSaveReqVO updateReqVO) {
        // 1.1 校验存在
        ErpSaleReturnDO saleReturn = validateSaleReturnExists(updateReqVO.getId());
        if (ErpAuditStatus.APPROVE.getStatus().equals(saleReturn.getStatus())) {
            throw exception(SALE_RETURN_UPDATE_FAIL_APPROVE, saleReturn.getNo());
        }
        // 1.2 校验销售订单已审核
        ErpSaleOrderDO saleOrder = saleOrderService.validateSaleOrder(updateReqVO.getOrderId());
        // 1.3 校验结算账户
        accountService.validateAccount(updateReqVO.getAccountId());
        // 1.4 校验销售人员
        if (updateReqVO.getSaleUserId() != null) {
            adminUserApi.validateUser(updateReqVO.getSaleUserId());
        }
        // 1.5 校验订单项的有效性
        List<ErpSaleReturnItemDO> saleReturnItems = validateSaleReturnItems(updateReqVO.getItems());
        //1.6二维码校验
        validateUpdateSaleReturnItemsQrInExists(updateReqVO);

        // 2.1 更新退货
        ErpSaleReturnDO updateObj = BeanUtils.toBean(updateReqVO, ErpSaleReturnDO.class)
                .setOrderNo(saleOrder.getNo()).setCustomerId(saleOrder.getCustomerId());
        calculateTotalPrice(updateObj, saleReturnItems);
        saleReturnMapper.updateById(updateObj);
        // 2.2 更新退货项
        updateSaleReturnItemList(updateReqVO.getId(), saleReturnItems);


        // 3.1 更新销售订单的出库数量
        updateSaleOrderReturnCount(updateObj.getOrderId());
        // 3.2 注意：如果销售订单编号变更了，需要更新“老”销售订单的出库数量
        if (ObjectUtil.notEqual(saleReturn.getOrderId(), updateObj.getOrderId())) {
            updateSaleOrderReturnCount(saleReturn.getOrderId());
        }
        //4.1 退货二维码删除或增加
        deleteOrInsertqr(updateReqVO);
    }

    private void calculateTotalPrice(ErpSaleReturnDO saleReturn, List<ErpSaleReturnItemDO> saleReturnItems) {
        saleReturn.setTotalCount(getSumValue(saleReturnItems, ErpSaleReturnItemDO::getCount, BigDecimal::add));
        saleReturn.setTotalProductPrice(getSumValue(saleReturnItems, ErpSaleReturnItemDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO));
        saleReturn.setTotalTaxPrice(getSumValue(saleReturnItems, ErpSaleReturnItemDO::getTaxPrice, BigDecimal::add, BigDecimal.ZERO));
        saleReturn.setTotalPrice(saleReturn.getTotalProductPrice().add(saleReturn.getTotalTaxPrice()));
        // 计算优惠价格
        if (saleReturn.getDiscountPercent() == null) {
            saleReturn.setDiscountPercent(BigDecimal.ZERO);
        }
        saleReturn.setDiscountPrice(MoneyUtils.priceMultiplyPercent(saleReturn.getTotalPrice(), saleReturn.getDiscountPercent()));
        saleReturn.setTotalPrice(saleReturn.getTotalPrice().subtract(saleReturn.getDiscountPrice().add(saleReturn.getOtherPrice())));
    }

    private void updateSaleOrderReturnCount(Long orderId) {
        // 1.1 查询销售订单对应的销售出库单列表
        List<ErpSaleReturnDO> saleReturns = saleReturnMapper.selectListByOrderId(orderId);
        // 1.2 查询对应的销售订单项的退货数量
        Map<Long, BigDecimal> returnCountMap = saleReturnItemMapper.selectOrderItemCountSumMapByReturnIds(
                convertList(saleReturns, ErpSaleReturnDO::getId));
        // 2. 更新销售订单的出库数量
        saleOrderService.updateSaleOrderReturnCount(orderId, returnCountMap);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleReturnStatus(Long id, Integer status) {
        boolean approve = ErpAuditStatus.APPROVE.getStatus().equals(status);
        // 1.1 校验存在
        ErpSaleReturnDO saleReturn = validateSaleReturnExists(id);
        // 1.2 校验状态
        if (saleReturn.getStatus().equals(status)) {
            throw exception(approve ? SALE_RETURN_APPROVE_FAIL : SALE_RETURN_PROCESS_FAIL);
        }
        // 1.3 校验已退款
        if (!approve && saleReturn.getRefundPrice().compareTo(BigDecimal.ZERO) > 0) {
            throw exception(SALE_RETURN_PROCESS_FAIL_EXISTS_REFUND);
        }

        // 2. 更新状态
        int updateCount = saleReturnMapper.updateByIdAndStatus(id, saleReturn.getStatus(),
                new ErpSaleReturnDO().setStatus(status));
        if (updateCount == 0) {
            throw exception(approve ? SALE_RETURN_APPROVE_FAIL : SALE_RETURN_PROCESS_FAIL);
        }

        // 3. 变更库存
        List<ErpSaleReturnItemDO> saleReturnItems = saleReturnItemMapper.selectListByReturnId(id);
        Integer bizType = approve ? ErpStockRecordBizTypeEnum.SALE_RETURN.getType()
                : ErpStockRecordBizTypeEnum.SALE_RETURN_CANCEL.getType();
        saleReturnItems.forEach(saleReturnItem -> {
            BigDecimal count = approve ? saleReturnItem.getCount() : saleReturnItem.getCount().negate();
            stockRecordService.createStockRecord(new ErpStockRecordCreateReqBO(
                    saleReturnItem.getProductId(), saleReturnItem.getWarehouseId(),saleReturnItem.getWarehouseLocationId(), count,
                    bizType, saleReturnItem.getReturnId(), saleReturnItem.getId(), saleReturn.getNo()));
        });
    }

    @Override
    public void updateSaleReturnRefundPrice(Long id, BigDecimal refundPrice) {
        ErpSaleReturnDO saleReturn = saleReturnMapper.selectById(id);
        if (saleReturn.getRefundPrice().equals(refundPrice)) {
            return;
        }
        if (refundPrice.compareTo(saleReturn.getTotalPrice()) > 0) {
            throw exception(SALE_RETURN_FAIL_REFUND_PRICE_EXCEED, refundPrice, saleReturn.getTotalPrice());
        }
        saleReturnMapper.updateById(new ErpSaleReturnDO().setId(id).setRefundPrice(refundPrice));
    }

    private List<ErpSaleReturnItemDO> validateSaleReturnItems(List<ErpSaleReturnSaveReqVO.Item> list) {
        // 1. 校验产品存在
        List<ErpProductDO> productList = productService.validProductList(
                convertSet(list, ErpSaleReturnSaveReqVO.Item::getProductId));
        Map<Long, ErpProductDO> productMap = convertMap(productList, ErpProductDO::getId);
        // 2. 转化为 ErpSaleReturnItemDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, ErpSaleReturnItemDO.class, item -> {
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

    private void updateSaleReturnItemList(Long id, List<ErpSaleReturnItemDO> newList) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<ErpSaleReturnItemDO> oldList = saleReturnItemMapper.selectListByReturnId(id);
        List<List<ErpSaleReturnItemDO>> diffList = diffList(oldList, newList, // id 不同，就认为是不同的记录
                (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setReturnId(id));
            saleReturnItemMapper.insertBatch(diffList.get(0));
            //新增项
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            saleReturnItemMapper.updateBatch(diffList.get(1));

            //同步销售出库qr表
            Set<Long> itemsId = diffList.get(1).stream().map(ErpSaleReturnItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpSaleReturnItemsQrDO> erpSaleReturnItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpSaleReturnItemsQrDOLambdaQueryWrapper.in(ErpSaleReturnItemsQrDO::getReturnItemId,itemsId);
            List<ErpSaleReturnItemsQrDO> oldErpSaleReturnItemsQrDOS = saleReturnItemsQrMapper.selectList(erpSaleReturnItemsQrDOLambdaQueryWrapper);
            if (!oldErpSaleReturnItemsQrDOS.isEmpty()){
                HashMap<Long,ErpSaleReturnItemDO> erpSaleReturnItemsQrDOHashMap = new HashMap<>();//利用HashMap索引更快
                List<ErpSaleReturnItemsQrDO> updateErpSaleReturnItemsQrDO =new ArrayList<>();
                for (ErpSaleReturnItemDO erpSaleReturnItemDO : diffList.get(1)) {
                    erpSaleReturnItemsQrDOHashMap.put(erpSaleReturnItemDO.getId(),erpSaleReturnItemDO);
                }

                for (ErpSaleReturnItemsQrDO newErpSaleReturnItemsQrDO : oldErpSaleReturnItemsQrDOS) {//比对同步qr表
                    if (erpSaleReturnItemsQrDOHashMap.containsKey(newErpSaleReturnItemsQrDO.getReturnItemId())){

                        //价格，货位方面变动
                        ErpSaleReturnItemDO erpSaleReturnItemDO = erpSaleReturnItemsQrDOHashMap.get(newErpSaleReturnItemsQrDO.getReturnItemId());
                        newErpSaleReturnItemsQrDO.setWarehouseId(erpSaleReturnItemDO.getWarehouseId());
                        newErpSaleReturnItemsQrDO.setWarehouseLocationId(erpSaleReturnItemDO.getWarehouseLocationId());
                        newErpSaleReturnItemsQrDO.setProductPrice(erpSaleReturnItemDO.getProductPrice());
                        newErpSaleReturnItemsQrDO.setTaxPercent(erpSaleReturnItemDO.getTaxPercent());
                        newErpSaleReturnItemsQrDO.setTotalPrice(erpSaleReturnItemDO.getProductPrice());//二维码总价对应单价
                        if ( erpSaleReturnItemDO.getProductPrice() == null || erpSaleReturnItemDO.getTaxPercent() == null) {
                            newErpSaleReturnItemsQrDO.setTaxPrice(BigDecimal.ZERO);
                        }else {
                            newErpSaleReturnItemsQrDO.setTaxPrice(erpSaleReturnItemDO.getProductPrice().multiply(erpSaleReturnItemDO.getTaxPercent()));
                        }
                        updateErpSaleReturnItemsQrDO.add(newErpSaleReturnItemsQrDO);
                    }
                }
                saleReturnItemsQrMapper.updateBatch(updateErpSaleReturnItemsQrDO);

            }
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            saleReturnItemMapper.deleteBatchIds(convertList(diffList.get(2), ErpSaleReturnItemDO::getId));
            //同步删除，qr表
            Set<Long> itemsId = diffList.get(2).stream().map(ErpSaleReturnItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpSaleReturnItemsQrDO> erpSaleReturnItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpSaleReturnItemsQrDOLambdaQueryWrapper.in(ErpSaleReturnItemsQrDO::getReturnItemId,itemsId);
            List<ErpSaleReturnItemsQrDO> oldErpSaleReturnItemsQrDOS = saleReturnItemsQrMapper.selectList(erpSaleReturnItemsQrDOLambdaQueryWrapper);
            if (!oldErpSaleReturnItemsQrDOS.isEmpty()){
                saleReturnItemsQrMapper.deleteByIds(oldErpSaleReturnItemsQrDOS);
            }
        }
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSaleReturn(List<Long> ids) {
        // 1. 校验不处于已审批
        List<ErpSaleReturnDO> saleReturns = saleReturnMapper.selectBatchIds(ids);
        if (CollUtil.isEmpty(saleReturns)) {
            return;
        }
        saleReturns.forEach(saleReturn -> {
            if (ErpAuditStatus.APPROVE.getStatus().equals(saleReturn.getStatus())) {
                throw exception(SALE_RETURN_DELETE_FAIL_APPROVE, saleReturn.getNo());
            }
        });

        // 2. 遍历删除，并记录操作日志
        saleReturns.forEach(saleReturn -> {
            // 2.1 删除订单
            saleReturnMapper.deleteById(saleReturn.getId());
            // 2.2 删除订单项
            saleReturnItemMapper.deleteByReturnId(saleReturn.getId());

            // 2.3 更新销售订单的出库数量
            updateSaleOrderReturnCount(saleReturn.getOrderId());
        });

    }

    private ErpSaleReturnDO validateSaleReturnExists(Long id) {
        ErpSaleReturnDO saleReturn = saleReturnMapper.selectById(id);
        if (saleReturn == null) {
            throw exception(SALE_RETURN_NOT_EXISTS);
        }
        return saleReturn;
    }

    /*            新增销售退货单
        a)判断需要扫描数与实际扫描数是否一致
        b)判断是否扫描的有重复二维码
        判断二维码规范
        c)判断二维码是否已经存在于数据库*/
    private void validateCreateSaleReturnItemsQrInExists(ErpSaleReturnSaveReqVO updateReqVO) {

        //a)判断需要扫描数与实际扫描数是否一致
        List<ErpSaleReturnSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpSaleReturnSaveReqVO.Item item : items) {
            //判断当前item是否一物一码
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(SALE_RETURN_ITEMS_QR_INCONSISTEN_QUANTITY);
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
            throw exception(SALE_RETURN_ITEMS_QR_REPEAT);
        }
        //根据字典查询，判断二维码是否规范
        if (qrStrList.isEmpty()){
            return;
        }
        dictDataService.validateQrcodes(qrStrList);

        // c)判断二维码是否已经存在于数据库

        LambdaQueryWrapper<ErpSaleReturnItemsQrDO> erpSaleReturnItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpSaleReturnItemsQrDOLambdaQueryWrapper.in(ErpSaleReturnItemsQrDO::getQr,qrStrList);
        List<ErpSaleReturnItemsQrDO> erpSaleReturnItemsQrDOS = saleReturnItemsQrMapper.selectList(erpSaleReturnItemsQrDOLambdaQueryWrapper);

        //查询数据库有无此二维码
        if(CollUtil.isNotEmpty(erpSaleReturnItemsQrDOS)) {
            throw exception(SALE_RETURN_ITEMS_QR_EXISTS);
        }
    }


    private void validateUpdateSaleReturnItemsQrInExists(ErpSaleReturnSaveReqVO updateReqVO) {

        //a)判断需要扫描数与实际扫描数是否一致
        List<ErpSaleReturnSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpSaleReturnSaveReqVO.Item item : items) {
            //判断当前item是否一物一码
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(SALE_RETURN_ITEMS_QR_INCONSISTEN_QUANTITY);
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
           throw exception(SALE_RETURN_ITEMS_QR_REPEAT);
        }
        //根据字典查询，判断二维码是否规范
        if (qrStrList.isEmpty()){
            return;
        }
        dictDataService.validateQrcodes(qrStrList);

//         1.5.3 检验二维码是否已经存在数据库里
//
//        1.5.3.1查询库中设备二维码
        LambdaQueryWrapper<ErpSaleReturnItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemsQrDOLambdaQueryWrapper.eq(ErpSaleReturnItemsQrDO::getOutId, updateReqVO.getId());
        List<ErpSaleReturnItemsQrDO> erpSaleReturnItemsQrDOS = saleReturnItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
        List<String> qrList = erpSaleReturnItemsQrDOS.stream()
                .map(ErpSaleReturnItemsQrDO::getQr)
                .toList();

        Set<String> set2 = new HashSet<>(qrList);
        List<String> result = new ArrayList<>();
        // 找出 传递参数 中不在根据 采购退货id 获取数据库 里的元素
        for (String str : qrStrList) {
            if (!set2.contains(str)) {
                result.add(str);//修改后不在库存的
            }
        }
        //查询数据库有无此二维码
        if (CollUtil.isNotEmpty(result)) {
            LambdaQueryWrapper<ErpSaleReturnItemsQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpSaleReturnItemsQrDO.class).in(ErpSaleReturnItemsQrDO::getQr, result);
            List<ErpSaleReturnItemsQrDO> erpPurchaseReturnItemsQrDOS = saleReturnItemsQrMapper.selectList(lambdaQueryWrapper);
            if (CollUtil.isNotEmpty(erpPurchaseReturnItemsQrDOS)) {
                throw exception(SALE_RETURN_ITEMS_QR_EXISTS);
            }
        }

    }




    @Override
    public ErpSaleReturnDO getSaleReturn(Long id) {
        return saleReturnMapper.selectById(id);
    }

    @Override
    public ErpSaleReturnDO validateSaleReturn(Long id) {
        ErpSaleReturnDO saleReturn = validateSaleReturnExists(id);
        if (ObjectUtil.notEqual(saleReturn.getStatus(), ErpAuditStatus.APPROVE.getStatus())) {
            throw exception(SALE_RETURN_NOT_APPROVE);
        }
        return saleReturn;
    }

    @Override
    public PageResult<ErpSaleReturnDO> getSaleReturnPage(ErpSaleReturnPageReqVO pageReqVO) {
        return saleReturnMapper.selectPage(pageReqVO);
    }

    // ==================== 销售退货项 ====================

    @Override
    public List<ErpSaleReturnItemDO> getSaleReturnItemListByReturnId(Long returnId) {
        return saleReturnItemMapper.selectListByReturnId(returnId);
    }

    @Override
    public List<ErpSaleReturnItemDO> getSaleReturnItemListByReturnIds(Collection<Long> returnIds) {
        if (CollUtil.isEmpty(returnIds)) {
            return Collections.emptyList();
        }
        return saleReturnItemMapper.selectListByReturnIds(returnIds);
    }

    // ==================== 销售退货二维码 ====================
    private void deleteOrInsertqr(ErpSaleReturnSaveReqVO updateReqVO){
        List<String> insertQrList = new ArrayList<>();
        List<String> deleteQrList = new ArrayList<>();
        List<ErpSaleReturnItemsQrDO> insertErpSaleReturnItemsQrDOList = new ArrayList<>();

        for (ErpSaleReturnSaveReqVO.Item item : updateReqVO.getItems()) {
            if (item.getInsertQrList() !=null &&!item.getInsertQrList().isEmpty()){//新增qr
                insertQrList.addAll(item.getInsertQrList());
                for (String qr : item.getInsertQrList()) {
                    ErpSaleReturnItemsQrDO erpSaleReturnItemsQrDO = BeanUtil.toBean(item, ErpSaleReturnItemsQrDO.class);
                    erpSaleReturnItemsQrDO.setOutId(updateReqVO.getId());
                    erpSaleReturnItemsQrDO.setQr(qr);
                    erpSaleReturnItemsQrDO.setReturnItemId(item.getId());
                    erpSaleReturnItemsQrDO.setCount(BigDecimal.ONE);
                    erpSaleReturnItemsQrDO.setTotalPrice(erpSaleReturnItemsQrDO.getProductPrice());
                    if (item.getTaxPrice() == null || item.getCount() == null || item.getCount().compareTo(BigDecimal.ZERO) == 0) {
                        erpSaleReturnItemsQrDO.setTaxPrice(BigDecimal.ZERO);
                    }else {
                        erpSaleReturnItemsQrDO.setTaxPercent(item.getTaxPrice().divide(item.getCount(), 5, RoundingMode.HALF_UP));
                    }
                    erpSaleReturnItemsQrDO.setId(null);
                    insertErpSaleReturnItemsQrDOList.add(erpSaleReturnItemsQrDO);
                }
            }
            if (item.getInsertQrList() !=null && !item.getDeleteQrList().isEmpty()){//删除qr
                deleteQrList.addAll(item.getDeleteQrList());

            }
        }


        if (!insertQrList.isEmpty()) {//新增操作
            LambdaQueryWrapper<ErpSaleReturnItemsQrDO> erpSaleReturnItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpSaleReturnItemsQrDOLambdaQueryWrapper.in(ErpSaleReturnItemsQrDO::getQr, insertErpSaleReturnItemsQrDOList);

            List<ErpSaleReturnItemsQrDO> erpSaleReturnItemsQrDOList = saleReturnItemsQrMapper.selectList(erpSaleReturnItemsQrDOLambdaQueryWrapper);
            if (erpSaleReturnItemsQrDOList.isEmpty()) {
                saleReturnItemsQrMapper.insertBatch(insertErpSaleReturnItemsQrDOList);
            }
            else {
                throw exception(SALE_RETURN_ITEMS_QR_EXISTS);
            }
        }

        if (!deleteQrList.isEmpty()){//删除操作
            LambdaQueryWrapper<ErpSaleReturnItemsQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
            doLambdaQueryWrapper.in(ErpSaleReturnItemsQrDO::getQr,deleteQrList);
            List<ErpSaleReturnItemsQrDO> erpSaleReturnItemsQrDOList = saleReturnItemsQrMapper.selectList(doLambdaQueryWrapper);

            if (!erpSaleReturnItemsQrDOList.isEmpty()){
                Set<Long> deleteIds = erpSaleReturnItemsQrDOList.stream().map(ErpSaleReturnItemsQrDO::getId).collect(Collectors.toSet());
                saleReturnItemsQrMapper.deleteByIds(deleteIds);
            }

        }

    }

}