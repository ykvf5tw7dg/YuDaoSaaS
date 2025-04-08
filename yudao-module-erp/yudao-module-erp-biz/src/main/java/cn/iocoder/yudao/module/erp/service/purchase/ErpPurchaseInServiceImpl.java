package cn.iocoder.yudao.module.erp.service.purchase;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.number.MoneyUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpWarehouseDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.warehouse.WarehouseLocationDO;
import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseInItemMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseInItemsQrMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseInMapper;
import cn.iocoder.yudao.module.erp.dal.redis.no.ErpNoRedisDAO;
import cn.iocoder.yudao.module.erp.enums.ErpAuditStatus;
import cn.iocoder.yudao.module.erp.enums.stock.ErpStockRecordBizTypeEnum;
import cn.iocoder.yudao.module.erp.service.finance.ErpAccountService;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import cn.iocoder.yudao.module.erp.service.stock.ErpStockRecordService;
import cn.iocoder.yudao.module.erp.service.stock.ErpWarehouseService;
import cn.iocoder.yudao.module.erp.service.stock.bo.ErpStockRecordCreateReqBO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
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
 * ERP 采购入库 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ErpPurchaseInServiceImpl implements ErpPurchaseInService {

    @Resource
    private ErpPurchaseInMapper purchaseInMapper;
    @Resource
    private ErpPurchaseInItemMapper purchaseInItemMapper;
    @Resource
    private ErpPurchaseInItemsQrMapper purchaseInItemsQrMapper;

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
    private AdminUserApi adminUserApi;
    @Resource
    private ErpSupplierService supplierService;
    @Resource
    private DictDataService dictDataService;
    @Resource
    private ErpWarehouseService erpWarehouseService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createPurchaseIn(ErpPurchaseInSaveReqVO createReqVO) {
        // 1.1 校验采购订单已审核
        ErpPurchaseOrderDO purchaseOrder = purchaseOrderService.validatePurchaseOrder(createReqVO.getOrderId());
        // 1.2 校验入库项的有效性
        List<ErpPurchaseInItemDO> purchaseInItems = validatePurchaseInItems(createReqVO.getItems());
        // 1.2.1 检验二维码数量与采购入库项数量是否一致
        List<ErpPurchaseInSaveReqVO.Item> items = createReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            //判断当前item是否一物一码
            ErpPurchaseInSaveReqVO.Item item = items.get(i);
            if(item.getIfQr()==0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()){
                throw exception(PURCHASE_IN_ITEMS_QR_COUNT_NOT_EQUAL);
            }else if(item.getIfQr()==0 ){
                String[] qrSplit = item.getQrcodes().split("\\n");
                List<String> list = Arrays.stream(qrSplit).toList();
                qrStrList.addAll(list);
            }
        }
        // 1.2.2 检验二维码是否重复
        int size = qrStrList.size();
        Set<String> set = new HashSet<>(qrStrList);
        if(size!=set.size()){
            throw exception(PURCHASE_IN_ITEMS_QR_REPEAT);
        }

        // 1.2.4 检验二维码是否已经存在数据库里
        LambdaQueryWrapper<ErpPurchaseInItemsQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpPurchaseInItemsQrDO.class).in(ErpPurchaseInItemsQrDO::getQr, qrStrList);
        List<ErpPurchaseInItemsQrDO> qrDOList = purchaseInItemsQrMapper.selectList(lambdaQueryWrapper);
        if(CollUtil.isNotEmpty(qrDOList)){
            throw exception(PURCHASE_IN_ITEMS_QR_EXISTS);
        }

        // 1.3 校验结算账户
        accountService.validateAccount(createReqVO.getAccountId());
        // 1.4 生成入库单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.PURCHASE_IN_NO_PREFIX);
        if (purchaseInMapper.selectByNo(no) != null) {
            throw exception(PURCHASE_IN_NO_EXISTS);
        }

        // 2.1 插入入库
        ErpPurchaseInDO purchaseIn = BeanUtils.toBean(createReqVO, ErpPurchaseInDO.class, in -> in
                .setNo(no).setStatus(ErpAuditStatus.PROCESS.getStatus()))
                .setOrderNo(purchaseOrder.getNo()).setSupplierId(purchaseOrder.getSupplierId());
        calculateTotalPrice(purchaseIn, purchaseInItems);
        purchaseInMapper.insert(purchaseIn);
        // 2.2 插入入库项
        purchaseInItems.forEach(o -> o.setInId(purchaseIn.getId()));
        purchaseInItemMapper.insertBatch(purchaseInItems);
        // 2.3 插入入库项二维码
        List<ErpPurchaseInItemsQrDO> qrList = new ArrayList<>();
        for (int i = 0; i < purchaseInItems.size(); i++) {
            //判断当前item是否一物一码
            ErpPurchaseInSaveReqVO.Item item = items.get(i);
            if(item.getIfQr()==0){
                String[] qrs = item.getQrcodes().split("\\n");
                // 2.3.1 构建入库项二维码
                for (String qr : qrs) {
                    ErpPurchaseInItemsQrDO erpPurchaseInItemsQrDO = BeanUtil.toBean(purchaseInItems.get(i), ErpPurchaseInItemsQrDO.class);
                    erpPurchaseInItemsQrDO.setInId(purchaseIn.getId());
                    erpPurchaseInItemsQrDO.setQr(qr);
                    erpPurchaseInItemsQrDO.setOrderInItemId(purchaseInItems.get(i).getId());
                    erpPurchaseInItemsQrDO.setId(null);
                    qrList.add(erpPurchaseInItemsQrDO);
                }
            }
        }
        purchaseInItemsQrMapper.insertBatch(qrList);


        // 3. 更新采购订单的入库数量
        updatePurchaseOrderInCount(createReqVO.getOrderId());
        return purchaseIn.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePurchaseIn(ErpPurchaseInSaveReqVO updateReqVO) {
        // 1.1 校验存在
        ErpPurchaseInDO purchaseIn = validatePurchaseInExists(updateReqVO.getId());
        if (ErpAuditStatus.APPROVE.getStatus().equals(purchaseIn.getStatus())) {
            throw exception(PURCHASE_IN_UPDATE_FAIL_APPROVE, purchaseIn.getNo());
        }
        // 1.2 校验采购订单已审核
        ErpPurchaseOrderDO purchaseOrder = purchaseOrderService.validatePurchaseOrder(updateReqVO.getOrderId());
        // 1.3 校验结算账户
        accountService.validateAccount(updateReqVO.getAccountId());
        // 1.4 校验订单项的有效性
        List<ErpPurchaseInItemDO> purchaseInItems = validatePurchaseInItems(updateReqVO.getItems());

        //1.5校验修改采购入库单二维码
        validateItemsQrInExists(updateReqVO);

        // 2.1 更新入库
        ErpPurchaseInDO updateObj = BeanUtils.toBean(updateReqVO, ErpPurchaseInDO.class)
                .setOrderNo(purchaseOrder.getNo()).setSupplierId(purchaseOrder.getSupplierId());
        calculateTotalPrice(updateObj, purchaseInItems);
        purchaseInMapper.updateById(updateObj);
        // 2.2 更新入库项
        updatePurchaseInItemList(updateReqVO.getId(), purchaseInItems);

        // 3.1 更新采购订单的入库数量
        updatePurchaseOrderInCount(updateObj.getOrderId());
        // 3.2 注意：如果采购订单编号变更了，需要更新“老”采购订单的入库数量
        if (ObjectUtil.notEqual(purchaseIn.getOrderId(), updateObj.getOrderId())) {
            updatePurchaseOrderInCount(purchaseIn.getOrderId());
        }
        //4.1 退货二维码删除或增加
        deleteOrInsertqr(updateReqVO);
    }

    private void calculateTotalPrice(ErpPurchaseInDO purchaseIn, List<ErpPurchaseInItemDO> purchaseInItems) {
        purchaseIn.setTotalCount(getSumValue(purchaseInItems, ErpPurchaseInItemDO::getCount, BigDecimal::add));
        purchaseIn.setTotalProductPrice(getSumValue(purchaseInItems, ErpPurchaseInItemDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO));
        purchaseIn.setTotalTaxPrice(getSumValue(purchaseInItems, ErpPurchaseInItemDO::getTaxPrice, BigDecimal::add, BigDecimal.ZERO));
        purchaseIn.setTotalPrice(purchaseIn.getTotalProductPrice().add(purchaseIn.getTotalTaxPrice()));
        // 计算优惠价格
        if (purchaseIn.getDiscountPercent() == null) {
            purchaseIn.setDiscountPercent(BigDecimal.ZERO);
        }
        purchaseIn.setDiscountPrice(MoneyUtils.priceMultiplyPercent(purchaseIn.getTotalPrice(), purchaseIn.getDiscountPercent()));
        purchaseIn.setTotalPrice(purchaseIn.getTotalPrice().subtract(purchaseIn.getDiscountPrice()).add(purchaseIn.getOtherPrice()));
    }

    private void updatePurchaseOrderInCount(Long orderId) {
        // 1.1 查询采购订单对应的采购入库单列表
        List<ErpPurchaseInDO> purchaseIns = purchaseInMapper.selectListByOrderId(orderId);
        // 1.2 查询对应的采购订单项的入库数量
        Map<Long, BigDecimal> returnCountMap = purchaseInItemMapper.selectOrderItemCountSumMapByInIds(
                convertList(purchaseIns, ErpPurchaseInDO::getId));
        // 2. 更新采购订单的入库数量
        purchaseOrderService.updatePurchaseOrderInCount(orderId, returnCountMap);
    }
    private void updateBatchIdemsQr(List<ErpPurchaseInSaveReqVO.Item> items) {
        //判断当前item是否一物一码
        List<ErpPurchaseInItemsQrDO> qrDOList = new ArrayList<>();
        for (ErpPurchaseInSaveReqVO.Item item : items) {
            if(item.getIfQr()==0){
                String[] qrs = item.getQrcodes().split("\\n");
                // 2.3.1 构建入库项二维码
                for (String qr : qrs) {
                    ErpPurchaseInItemsQrDO qrDO = new ErpPurchaseInItemsQrDO();
                    BeanUtils.copyProperties(item, qrDO); // 属性拷贝
                    qrDO.setQr(item.getQrcodes());//qr命名规则不同，手动赋值
                    qrDOList.add(qrDO);
                }
            }
        }
        purchaseInItemsQrMapper.updateBatch(qrDOList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePurchaseInStatus(Long id, Integer status) {
        boolean approve = ErpAuditStatus.APPROVE.getStatus().equals(status);
        // 1.1 校验存在
        ErpPurchaseInDO purchaseIn = validatePurchaseInExists(id);
        // 1.2 校验状态
        if (purchaseIn.getStatus().equals(status)) {
            throw exception(approve ? PURCHASE_IN_APPROVE_FAIL : PURCHASE_IN_PROCESS_FAIL);
        }
        // 1.3 校验已付款
        if (!approve && purchaseIn.getPaymentPrice().compareTo(BigDecimal.ZERO) > 0) {
            throw exception(PURCHASE_IN_PROCESS_FAIL_EXISTS_PAYMENT);
        }

        // 2. 更新状态
        int updateCount = purchaseInMapper.updateByIdAndStatus(id, purchaseIn.getStatus(),
                new ErpPurchaseInDO().setStatus(status));
        if (updateCount == 0) {
            throw exception(approve ? PURCHASE_IN_APPROVE_FAIL : PURCHASE_IN_PROCESS_FAIL);
        }

        // 3. 变更库存
        List<ErpPurchaseInItemDO> purchaseInItems = purchaseInItemMapper.selectListByInId(id);
        //回去所有的入库项编号
        List<Long> purchaseInItemIds = convertList(purchaseInItems, ErpPurchaseInItemDO::getId);
        //通过入库编号查询所有的二维码
        LambdaQueryWrapper<ErpPurchaseInItemsQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpPurchaseInItemsQrDO.class).in(ErpPurchaseInItemsQrDO::getOrderInItemId, purchaseInItemIds);
        List<ErpPurchaseInItemsQrDO> qrDOList = purchaseInItemsQrMapper.selectList(lambdaQueryWrapper);
        //通过入库项编号分组，二维码列表
        Map<Long, List<ErpPurchaseInItemsQrDO>> qrDoMap = qrDOList.stream().collect(Collectors.groupingBy(ErpPurchaseInItemsQrDO::getOrderInItemId));

        Integer bizType = approve ? ErpStockRecordBizTypeEnum.PURCHASE_IN.getType()
                : ErpStockRecordBizTypeEnum.PURCHASE_IN_CANCEL.getType();
        purchaseInItems.forEach(purchaseInItem -> {
            BigDecimal count = approve ? purchaseInItem.getCount() : purchaseInItem.getCount().negate();
            List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOS = qrDoMap.get(purchaseInItem.getId());
            List<String> qrs = new ArrayList<>();
            if (CollUtil.isNotEmpty(erpPurchaseInItemsQrDOS)) {
                 qrs = erpPurchaseInItemsQrDOS.stream().map(ErpPurchaseInItemsQrDO::getQr).toList();
            }

            stockRecordService.createStockRecord(new ErpStockRecordCreateReqBO(
                    purchaseInItem.getProductId(), purchaseInItem.getWarehouseId(),purchaseInItem.getWarehouseLocationId(), count,
                    bizType, purchaseInItem.getInId(), purchaseInItem.getId(), purchaseIn.getNo(),qrs));
        });

    }

    @Override
    public void updatePurchaseInPaymentPrice(Long id, BigDecimal paymentPrice) {
        ErpPurchaseInDO purchaseIn = purchaseInMapper.selectById(id);
        if (purchaseIn.getPaymentPrice().equals(paymentPrice)) {
            return;
        }
        if (paymentPrice.compareTo(purchaseIn.getTotalPrice()) > 0) {
            throw exception(PURCHASE_IN_FAIL_PAYMENT_PRICE_EXCEED, paymentPrice, purchaseIn.getTotalPrice());
        }
        purchaseInMapper.updateById(new ErpPurchaseInDO().setId(id).setPaymentPrice(paymentPrice));
    }

    private List<ErpPurchaseInItemDO> validatePurchaseInItems(List<ErpPurchaseInSaveReqVO.Item> list) {
        // 1. 校验产品存在
        List<ErpProductDO> productList = productService.validProductList(
                convertSet(list, ErpPurchaseInSaveReqVO.Item::getProductId));
        Map<Long, ErpProductDO> productMap = convertMap(productList, ErpProductDO::getId);
        // 2. 转化为 ErpPurchaseInItemDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, ErpPurchaseInItemDO.class, item -> {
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

    private void updatePurchaseInItemList(Long id, List<ErpPurchaseInItemDO> newList) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<ErpPurchaseInItemDO> oldList = purchaseInItemMapper.selectListByInId(id);
        List<List<ErpPurchaseInItemDO>> diffList = diffList(oldList, newList, // id 不同，就认为是不同的记录
                (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setInId(id));
            purchaseInItemMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            purchaseInItemMapper.updateBatch(diffList.get(1));

            //同步采购入库qr表
            Set<Long> itemsId = diffList.get(1).stream().map(ErpPurchaseInItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpPurchaseInItemsQrDOLambdaQueryWrapper.in(ErpPurchaseInItemsQrDO::getOrderInItemId,itemsId);
            List<ErpPurchaseInItemsQrDO> oldErpPurchaseInItemsQrDOS = purchaseInItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
            if (!oldErpPurchaseInItemsQrDOS.isEmpty()){
                HashMap<Long,ErpPurchaseInItemDO> erpErpPurchaseInItemDOHashMap = new HashMap<>();//利用HashMap索引更快
                List<ErpPurchaseInItemsQrDO> updateErpSaleOutItemsQrDO =new ArrayList<>();
                for (ErpPurchaseInItemDO erpSaleOutItemDO : diffList.get(1)) {
                    erpErpPurchaseInItemDOHashMap.put(erpSaleOutItemDO.getId(),erpSaleOutItemDO);
                }

                for (ErpPurchaseInItemsQrDO newErpPurchaseInItemsQrDO : oldErpPurchaseInItemsQrDOS) {//比对同步qr表
                    if (erpErpPurchaseInItemDOHashMap.containsKey(newErpPurchaseInItemsQrDO.getOrderInItemId())){

                        //价格，货位方面变动
                        ErpPurchaseInItemDO erpPurchaseInItemDO = erpErpPurchaseInItemDOHashMap.get(newErpPurchaseInItemsQrDO.getOrderInItemId());
                        newErpPurchaseInItemsQrDO.setWarehouseId(erpPurchaseInItemDO.getWarehouseId());
                        newErpPurchaseInItemsQrDO.setWarehouseLocationId(erpPurchaseInItemDO.getWarehouseLocationId());
                        newErpPurchaseInItemsQrDO.setProductPrice(erpPurchaseInItemDO.getProductPrice());
                        newErpPurchaseInItemsQrDO.setTaxPercent(erpPurchaseInItemDO.getTaxPercent());
                        if ( erpPurchaseInItemDO.getProductPrice() == null || erpPurchaseInItemDO.getTaxPercent() == null) {
                            newErpPurchaseInItemsQrDO.setTaxPrice(BigDecimal.ZERO);
                        }else {
                            newErpPurchaseInItemsQrDO.setTaxPrice(erpPurchaseInItemDO.getProductPrice().multiply(erpPurchaseInItemDO.getTaxPercent()));
                        }
                        updateErpSaleOutItemsQrDO.add(newErpPurchaseInItemsQrDO);
                    }
                }
                purchaseInItemsQrMapper.updateBatch(updateErpSaleOutItemsQrDO);

            }

        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            purchaseInItemMapper.deleteBatchIds(convertList(diffList.get(2), ErpPurchaseInItemDO::getId));
            //同步删除，采购入库qr表
            Set<Long> itemsId = diffList.get(2).stream().map(ErpPurchaseInItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpPurchaseInItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpPurchaseInItemsQrDO::getOrderInItemId,itemsId);
            List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOS = purchaseInItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
            if (!erpPurchaseInItemsQrDOS.isEmpty()){
                purchaseInItemsQrMapper.deleteByIds(erpPurchaseInItemsQrDOS);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deletePurchaseIn(List<Long> ids) {
        // 1. 校验不处于已审批
        List<ErpPurchaseInDO> purchaseIns = purchaseInMapper.selectBatchIds(ids);
        if (CollUtil.isEmpty(purchaseIns)) {
            return;
        }
        purchaseIns.forEach(purchaseIn -> {
            if (ErpAuditStatus.APPROVE.getStatus().equals(purchaseIn.getStatus())) {
                throw exception(PURCHASE_IN_DELETE_FAIL_APPROVE, purchaseIn.getNo());
            }
        });

        // 2. 遍历删除，并记录操作日志
        purchaseIns.forEach(purchaseIn -> {
            // 2.1 删除订单
            purchaseInMapper.deleteById(purchaseIn.getId());
            // 2.2 删除订单项
            purchaseInItemMapper.deleteByInId(purchaseIn.getId());
            // 2.3 删除订单项二维码
            purchaseInItemsQrMapper.deleteByInId(purchaseIn.getId());

            // 2.3 更新采购订单的入库数量
            updatePurchaseOrderInCount(purchaseIn.getOrderId());
        });

    }

    private ErpPurchaseInDO validatePurchaseInExists(Long id) {
        ErpPurchaseInDO purchaseIn = purchaseInMapper.selectById(id);
        if (purchaseIn == null) {
            throw exception(PURCHASE_IN_NOT_EXISTS);
        }
        return purchaseIn;
    }

    private void validateItemsQrInExists(ErpPurchaseInSaveReqVO updateReqVO) {
        //1.5修改采购入库单
        // 1.5.1 判断需要扫描数与实际扫描数是否一致
        List<ErpPurchaseInSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpPurchaseInSaveReqVO.Item item : items) {
            //判断当前item是否一物一码
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(PURCHASE_IN_ITEMS_QR_COUNT_NOT_EQUAL);
            } else if (item.getIfQr() == 0) {
                String[] qrSplit = item.getQrcodes().split("\\n");
                List<String> list = Arrays.stream(qrSplit).toList();
                qrStrList.addAll(list);
            }
        }
        // 1.5.2 检验二维码是否重复
        int size = qrStrList.size();
        Set<String> set = new HashSet<>(qrStrList);
        if(size!=set.size()){
            throw exception(PURCHASE_IN_ITEMS_QR_REPEAT);
        }
        //根据字典查询，判断二维码是否规范
        if (qrStrList.isEmpty()){
            return;
        }
        dictDataService.validateQrcodes(qrStrList);

//        // 1.5.3 检验二维码是否已经存在数据库里
//
//        //1.5.3.1查询库中设备二维码
        LambdaQueryWrapper<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemsQrDOLambdaQueryWrapper.eq(ErpPurchaseInItemsQrDO::getInId,updateReqVO.getId());
        List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOS = purchaseInItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
        List<String> qrList = erpPurchaseInItemsQrDOS.stream()
                .map(ErpPurchaseInItemsQrDO::getQr)
                .toList();

        Set<String> set2 = new HashSet<>(qrList);
        List<String> result = new ArrayList<>();
        // 找出 传递参数 中不在根据 采购id 获取数据库 里的元素
        for (String str : qrStrList) {
            if (!set2.contains(str)) {
                result.add(str);
            }
        }
        //查询数据库有无此二维码
        if(CollUtil.isNotEmpty(result)){
            LambdaQueryWrapper<ErpPurchaseInItemsQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpPurchaseInItemsQrDO.class).in(ErpPurchaseInItemsQrDO::getQr, result);
            List<ErpPurchaseInItemsQrDO> qrDOList = purchaseInItemsQrMapper.selectList(lambdaQueryWrapper);
            if(CollUtil.isNotEmpty(qrDOList)){
                throw exception(PURCHASE_IN_ITEMS_QR_EXISTS);
            }
        }

    }

    @Override
    public ErpPurchaseInDO getPurchaseIn(Long id) {
        return purchaseInMapper.selectById(id);
    }

    @Override
    public ErpPurchaseInDO validatePurchaseIn(Long id) {
        ErpPurchaseInDO purchaseIn = validatePurchaseInExists(id);
        if (ObjectUtil.notEqual(purchaseIn.getStatus(), ErpAuditStatus.APPROVE.getStatus())) {
            throw exception(PURCHASE_IN_NOT_APPROVE);
        }
        return purchaseIn;
    }

    @Override
    public PageResult<ErpPurchaseInDO> getPurchaseInPage(ErpPurchaseInPageReqVO pageReqVO) {
        return purchaseInMapper.selectPage(pageReqVO);
    }

    // ==================== 采购入库项 ====================

    @Override
    public List<ErpPurchaseInItemDO> getPurchaseInItemListByInId(Long inId) {
        return purchaseInItemMapper.selectListByInId(inId);
    }

    @Override
    public List<ErpPurchaseInItemDO> getPurchaseInItemListByInIds(Collection<Long> inIds) {
        if (CollUtil.isEmpty(inIds)) {
            return Collections.emptyList();
        }
        return purchaseInItemMapper.selectListByInIds(inIds);
    }

    @Override
    public PageResult<ErpPurchaseInRespVO> getPurchaseInPageByno(ErpPurchaseInPageReqVO pageReqVO) {
        PageResult<ErpPurchaseInDO> pageResult = purchaseInMapper.selectPage(pageReqVO);

        if (CollUtil.isEmpty(pageResult.getList())) {
            return PageResult.empty(pageResult.getTotal());
        }
        //多个入库单
        ErpPurchaseInDO erpPurchaseInDO = pageResult.getList().get(0);
        // 1.1 入库项
        Set<Long> inids = convertSet(pageResult.getList(), ErpPurchaseInDO::getId);
        LambdaQueryWrapper<ErpPurchaseInItemDO> erpPurchaseInItemDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemDOLambdaQueryWrapper.in(ErpPurchaseInItemDO::getInId, inids);
        //查询多个入库单的多个设备
        List<ErpPurchaseInItemDO> erpPurchaseInItemDOS = purchaseInItemMapper.selectList(erpPurchaseInItemDOLambdaQueryWrapper);

        // 根据productId进行升序排序 用于规则展示
        List<ErpPurchaseInItemDO> sortederpPurchaseInItemList = erpPurchaseInItemDOS.stream()
                .sorted(Comparator.comparing(ErpPurchaseInItemDO::getProductId))
                .collect(Collectors.toList());

        //注意！ 只展示第一条入库单，项全部展示
        List<ErpPurchaseInDO> list=new ArrayList<>();
        list.add(erpPurchaseInDO);
        pageResult.setList(list);
        Map<Long, List<ErpPurchaseInItemDO>> purchaseInItemMap = new HashMap<>();
        purchaseInItemMap.put(erpPurchaseInDO.getId(),sortederpPurchaseInItemList);


        // 1.2 产品信息
        Map<Long, ErpProductRespVO> productMap = productService.getProductVOMap(
                convertSet(sortederpPurchaseInItemList, ErpPurchaseInItemDO::getProductId));
        // 1.3 供应商信息
        Map<Long, ErpSupplierDO> supplierMap = supplierService.getSupplierMap(
                convertSet(pageResult.getList(), ErpPurchaseInDO::getSupplierId));
        // 1.4 管理员信息
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(
                convertSet(pageResult.getList(), purchaseIn -> Long.parseLong(purchaseIn.getCreator())));

        //使用orderInItemId进行分组,map值为qr
        LambdaQueryWrapper<ErpPurchaseInItemsQrDO> qrEq = Wrappers.lambdaQuery(ErpPurchaseInItemsQrDO.class)
                .in(ErpPurchaseInItemsQrDO::getInId, inids);
        List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOS = purchaseInItemsQrMapper.selectList(qrEq);
        Map<Long, List<String>> qrMap = erpPurchaseInItemsQrDOS.stream().collect(Collectors.groupingBy(ErpPurchaseInItemsQrDO::getOrderInItemId, Collectors.mapping(ErpPurchaseInItemsQrDO::getQr, Collectors.toList())));

        Map<Long, ErpWarehouseDO> warehouseMap = erpWarehouseService.getWarehouseMap(//仓库信息
                convertSet(sortederpPurchaseInItemList, ErpPurchaseInItemDO::getWarehouseId)
        );
        Map<Long, WarehouseLocationDO> warehouseLocationMap = erpWarehouseService.getWarehouseLocationMap(
                convertSet(sortederpPurchaseInItemList, ErpPurchaseInItemDO::getWarehouseLocationId)
        );

        // 2. 开始拼接
        PageResult<ErpPurchaseInRespVO> purchaseInRespVOPageResult = BeanUtils.toBean(pageResult, ErpPurchaseInRespVO.class, purchaseIn -> {
            purchaseIn.setItems(BeanUtils.toBean(purchaseInItemMap.get(purchaseIn.getId()), ErpPurchaseInRespVO.Item.class,
                    item -> {
                MapUtils.findAndThen(productMap, item.getProductId(), product -> item.setProductName(product.getName())
                        .setProductBarCode(product.getBarCode()).setProductUnitName(product.getUnitName()).setIfQr(product.getIfQr()));
                MapUtils.findAndThen(productMap, item.getProductId(), product -> item.setProductName(product.getName())
                        .setProductBarCode(product.getBarCode()).setProductUnitName(product.getUnitName()).setIfQr(product.getIfQr()));
                MapUtils.findAndThen(warehouseMap,item.getWarehouseId(),erpWarehouseDO -> item.setWarehouseName(erpWarehouseDO.getName()));
                MapUtils.findAndThen(warehouseLocationMap,item.getWarehouseLocationId(),warehouseLocationDO -> item.setWarehouseLocationName(warehouseLocationDO.getName()));
                if(item.getIfQr() == 0) {
                    item.setQrcodes(String.join("\n", qrMap.get(item.getId())));
                }
            }));
            purchaseIn.setProductNames(CollUtil.join(purchaseIn.getItems(), "，", ErpPurchaseInRespVO.Item::getProductName));
            MapUtils.findAndThen(supplierMap, purchaseIn.getSupplierId(), supplier -> purchaseIn.setSupplierName(supplier.getName()));
            MapUtils.findAndThen(userMap, Long.parseLong(purchaseIn.getCreator()), user -> purchaseIn.setCreatorName(user.getNickname()));
        });
return purchaseInRespVOPageResult;
    }
    // ==================== 采购入库二维码 ====================
    private void deleteOrInsertqr(ErpPurchaseInSaveReqVO updateReqVO){
        List<String> insertQrList = new ArrayList<>();
        List<String> deleteQrList = new ArrayList<>();
        List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOS = new ArrayList<>();

        for (ErpPurchaseInSaveReqVO.Item item : updateReqVO.getItems()) {
            if (item.getInsertQrList() !=null &&!item.getInsertQrList().isEmpty()){//新增qr
                insertQrList.addAll(item.getInsertQrList());
                for (String qr : item.getInsertQrList()) {
                    ErpPurchaseInItemsQrDO erpPurchaseInItemsQrDO = BeanUtil.toBean(item, ErpPurchaseInItemsQrDO.class);
                    erpPurchaseInItemsQrDO.setInId(updateReqVO.getId());
                    erpPurchaseInItemsQrDO.setQr(qr);
                    erpPurchaseInItemsQrDO.setOrderInItemId(item.getId());

                    erpPurchaseInItemsQrDO.setTaxPrice(erpPurchaseInItemsQrDO.getProductPrice());
                    if (item.getTaxPrice() == null || item.getCount() == null || item.getCount().compareTo(BigDecimal.ZERO) == 0) {
                        erpPurchaseInItemsQrDO.setTaxPrice(BigDecimal.ZERO);
                    }else {
                        erpPurchaseInItemsQrDO.setTaxPercent(item.getTaxPrice().divide(item.getCount(), 5, RoundingMode.HALF_UP));
                    }
                    erpPurchaseInItemsQrDO.setId(null);
                    erpPurchaseInItemsQrDOS.add(erpPurchaseInItemsQrDO);
                }
            }
            if (item.getInsertQrList() !=null && !item.getDeleteQrList().isEmpty()){//删除qr
                deleteQrList.addAll(item.getDeleteQrList());

            }
        }


        if (!insertQrList.isEmpty()) {//新增操作
            LambdaQueryWrapper<ErpPurchaseInItemsQrDO> erpSaleReturnItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpSaleReturnItemsQrDOLambdaQueryWrapper.in(ErpPurchaseInItemsQrDO::getQr, erpPurchaseInItemsQrDOS);

            List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOList = purchaseInItemsQrMapper.selectList(erpSaleReturnItemsQrDOLambdaQueryWrapper);
            if (erpPurchaseInItemsQrDOList.isEmpty()) {
                purchaseInItemsQrMapper.insertBatch(erpPurchaseInItemsQrDOS);
            }
            else {
                throw exception(PURCHASE_IN_ITEMS_QR_EXISTS);
            }
        }

        if (!deleteQrList.isEmpty()){//删除操作
            LambdaQueryWrapper<ErpPurchaseInItemsQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
            doLambdaQueryWrapper.in(ErpPurchaseInItemsQrDO::getQr,deleteQrList);
            List<ErpPurchaseInItemsQrDO> erpSaleReturnItemsQrDOList = purchaseInItemsQrMapper.selectList(doLambdaQueryWrapper);

            if (!erpSaleReturnItemsQrDOList.isEmpty()){
                Set<Long> deleteIds = erpSaleReturnItemsQrDOList.stream().map(ErpPurchaseInItemsQrDO::getId).collect(Collectors.toSet());
                purchaseInItemsQrMapper.deleteByIds(deleteIds);
            }

        }

    }



}