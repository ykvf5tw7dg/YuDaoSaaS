package cn.iocoder.yudao.module.erp.service.sale;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.number.MoneyUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpWarehouseDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.warehouse.WarehouseLocationDO;
import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleOutItemMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleOutItemsQrMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleOutMapper;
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
 * ERP 销售出库 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ErpSaleOutServiceImpl implements ErpSaleOutService {

    @Resource
    private ErpSaleOutMapper saleOutMapper;
    @Resource
    private ErpSaleOutItemMapper saleOutItemMapper;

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
    private ErpSaleOutItemsQrMapper saleOutItemsQrMapper;

    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private DictDataService dictDataService;
    @Resource
    private ErpWarehouseService erpWarehouseService;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createSaleOut(ErpSaleOutSaveReqVO createReqVO) {
        // 1.1 校验销售订单已审核
        ErpSaleOrderDO saleOrder = saleOrderService.validateSaleOrder(createReqVO.getOrderId());
        // 1.2 校验出库项的有效性
        List<ErpSaleOutItemDO> saleOutItems = validateSaleOutItems(createReqVO.getItems());
        // 1.3 校验结算账户
        accountService.validateAccount(createReqVO.getAccountId());
        // 1.4 校验销售人员
        if (createReqVO.getSaleUserId() != null) {
            adminUserApi.validateUser(createReqVO.getSaleUserId());
        }
        // 1.5 生成出库单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.SALE_OUT_NO_PREFIX);
        if (saleOutMapper.selectByNo(no) != null) {
            throw exception(SALE_OUT_NO_EXISTS);
        }
        //1.6 校验销售出库单二维码
        validateCreateSaleOutItemsQrInExists(createReqVO);
        // 2.1 插入出库
        ErpSaleOutDO saleOut = BeanUtils.toBean(createReqVO, ErpSaleOutDO.class, in -> in
                .setNo(no).setStatus(ErpAuditStatus.PROCESS.getStatus()))
                .setOrderNo(saleOrder.getNo()).setCustomerId(saleOrder.getCustomerId());
        calculateTotalPrice(saleOut, saleOutItems);
        saleOutMapper.insert(saleOut);
        // 2.2 插入出库项
        saleOutItems.forEach(o -> o.setOutId(saleOut.getId()));
        saleOutItemMapper.insertBatch(saleOutItems);
        //2.3 插入出库二维码
        List<ErpSaleOutItemsQrDO> qrList = new ArrayList<>();
//        for (ErpSaleOutSaveReqVO.Item item : createReqVO.getItems()) {
//            if (item.getIfQr() == 0) {
//                String[] qrs = item.getQrcodes().split("\\n");
//                // 2.3.1 构建入库项二维码
//                for (String qr : qrs) {
//                    ErpSaleOutItemsQrDO erpSaleOutItemsQrDO = BeanUtil.toBean(item, ErpSaleOutItemsQrDO.class);
//                    erpSaleOutItemsQrDO.setOutId(item.getId());
//                    erpSaleOutItemsQrDO.setQr(qr);
//                    erpSaleOutItemsQrDO.setOutItemId(item.getId());
//                    erpSaleOutItemsQrDO.setId(null);
//                    qrList.add(erpSaleOutItemsQrDO);
//                }
//            }
//        }

        for (int i = 0; i < saleOutItems.size(); i++) {
            //判断当前item是否一物一码
            ErpSaleOutSaveReqVO.Item item = createReqVO.getItems().get(i);
            if (item.getIfQr() == 0) {
                String[] qrs = item.getQrcodes().split("\\n");
                // 2.3.1 构建入库项二维码
                for (String qr : qrs) {
                    ErpSaleOutItemsQrDO erpSaleOutItemsQrDO = BeanUtil.toBean(saleOutItems.get(i), ErpSaleOutItemsQrDO.class);
                    erpSaleOutItemsQrDO.setOutId(saleOut.getId());
                    erpSaleOutItemsQrDO.setQr(qr);
                    erpSaleOutItemsQrDO.setOutItemId(saleOutItems.get(i).getId());
                    erpSaleOutItemsQrDO.setId(null);
                    qrList.add(erpSaleOutItemsQrDO);
                }
            }
        }
        saleOutItemsQrMapper.insertBatch(qrList);

        // 3. 更新销售订单的出库数量
        updateSaleOrderOutCount(createReqVO.getOrderId());
        return saleOut.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOut(ErpSaleOutSaveReqVO updateReqVO) {
        // 1.1 校验存在
        ErpSaleOutDO saleOut = validateSaleOutExists(updateReqVO.getId());
        if (ErpAuditStatus.APPROVE.getStatus().equals(saleOut.getStatus())) {
            throw exception(SALE_OUT_UPDATE_FAIL_APPROVE, saleOut.getNo());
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
        List<ErpSaleOutItemDO> saleOutItems = validateSaleOutItems(updateReqVO.getItems());
        //1.6 更新二维码校验
        validateUpdateSaleOutItemsQrInExists(updateReqVO);

        // 2.1 更新出库
        ErpSaleOutDO updateObj = BeanUtils.toBean(updateReqVO, ErpSaleOutDO.class)
                .setOrderNo(saleOrder.getNo()).setCustomerId(saleOrder.getCustomerId());
        calculateTotalPrice(updateObj, saleOutItems);
        saleOutMapper.updateById(updateObj);
        // 2.2 更新出库项
        updateSaleOutItemList(updateReqVO.getId(), saleOutItems);

        // 3.1 更新销售订单的出库数量
        updateSaleOrderOutCount(updateObj.getOrderId());
        // 3.2 注意：如果销售订单编号变更了，需要更新“老”销售订单的出库数量
        if (ObjectUtil.notEqual(saleOut.getOrderId(), updateObj.getOrderId())) {
            updateSaleOrderOutCount(saleOut.getOrderId());
        }
        //4.1 二维码删除或增加
        deleteOrInsertqr(updateReqVO);

    }

    private void calculateTotalPrice(ErpSaleOutDO saleOut, List<ErpSaleOutItemDO> saleOutItems) {
        saleOut.setTotalCount(getSumValue(saleOutItems, ErpSaleOutItemDO::getCount, BigDecimal::add));
        saleOut.setTotalProductPrice(getSumValue(saleOutItems, ErpSaleOutItemDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO));
        saleOut.setTotalTaxPrice(getSumValue(saleOutItems, ErpSaleOutItemDO::getTaxPrice, BigDecimal::add, BigDecimal.ZERO));
        saleOut.setTotalPrice(saleOut.getTotalProductPrice().add(saleOut.getTotalTaxPrice()));
        // 计算优惠价格
        if (saleOut.getDiscountPercent() == null) {
            saleOut.setDiscountPercent(BigDecimal.ZERO);
        }
        saleOut.setDiscountPrice(MoneyUtils.priceMultiplyPercent(saleOut.getTotalPrice(), saleOut.getDiscountPercent()));
        saleOut.setTotalPrice(saleOut.getTotalPrice().subtract(saleOut.getDiscountPrice().add(saleOut.getOtherPrice())));
    }

    private void updateSaleOrderOutCount(Long orderId) {
        // 1.1 查询销售订单对应的销售出库单列表
        List<ErpSaleOutDO> saleOuts = saleOutMapper.selectListByOrderId(orderId);
        // 1.2 查询对应的销售订单项的出库数量
        Map<Long, BigDecimal> returnCountMap = saleOutItemMapper.selectOrderItemCountSumMapByOutIds(
                convertList(saleOuts, ErpSaleOutDO::getId));
        // 2. 更新销售订单的出库数量
        saleOrderService.updateSaleOrderOutCount(orderId, returnCountMap);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateSaleOutStatus(Long id, Integer status) {
        boolean approve = ErpAuditStatus.APPROVE.getStatus().equals(status);
        // 1.1 校验存在
        ErpSaleOutDO saleOut = validateSaleOutExists(id);
        // 1.2 校验状态
        if (saleOut.getStatus().equals(status)) {
            throw exception(approve ? SALE_OUT_APPROVE_FAIL : SALE_OUT_PROCESS_FAIL);
        }
        // 1.3 校验已退款
        if (!approve && saleOut.getReceiptPrice().compareTo(BigDecimal.ZERO) > 0) {
            throw exception(SALE_OUT_PROCESS_FAIL_EXISTS_RECEIPT);
        }

        // 2. 更新状态
        int updateCount = saleOutMapper.updateByIdAndStatus(id, saleOut.getStatus(),
                new ErpSaleOutDO().setStatus(status));
        if (updateCount == 0) {
            throw exception(approve ? SALE_OUT_APPROVE_FAIL : SALE_OUT_PROCESS_FAIL);
        }

        // 3. 变更库存
        List<ErpSaleOutItemDO> saleOutItems = saleOutItemMapper.selectListByOutId(id);
        Integer bizType = approve ? ErpStockRecordBizTypeEnum.SALE_OUT.getType()
                : ErpStockRecordBizTypeEnum.SALE_OUT_CANCEL.getType();
        saleOutItems.forEach(saleOutItem -> {
            BigDecimal count = approve ? saleOutItem.getCount().negate() : saleOutItem.getCount();
            stockRecordService.createStockRecord(new ErpStockRecordCreateReqBO(
                    saleOutItem.getProductId(), saleOutItem.getWarehouseId(), saleOutItem.getWarehouseLocationId(),count,
                    bizType, saleOutItem.getOutId(), saleOutItem.getId(), saleOut.getNo()));
        });
    }

    @Override
    public void updateSaleInReceiptPrice(Long id, BigDecimal receiptPrice) {
        ErpSaleOutDO saleOut = saleOutMapper.selectById(id);
        if (saleOut.getReceiptPrice().equals(receiptPrice)) {
            return;
        }
        if (receiptPrice.compareTo(saleOut.getTotalPrice()) > 0) {
            throw exception(SALE_OUT_FAIL_RECEIPT_PRICE_EXCEED, receiptPrice,  saleOut.getTotalPrice());
        }
        saleOutMapper.updateById(new ErpSaleOutDO().setId(id).setReceiptPrice(receiptPrice));
    }

    private List<ErpSaleOutItemDO> validateSaleOutItems(List<ErpSaleOutSaveReqVO.Item> list) {
        // 1. 校验产品存在
        List<ErpProductDO> productList = productService.validProductList(
                convertSet(list, ErpSaleOutSaveReqVO.Item::getProductId));
        Map<Long, ErpProductDO> productMap = convertMap(productList, ErpProductDO::getId);
        // 2. 转化为 ErpSaleOutItemDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, ErpSaleOutItemDO.class, item -> {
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


    private void updateSaleOutItemList(Long id, List<ErpSaleOutItemDO> newList) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<ErpSaleOutItemDO> oldList = saleOutItemMapper.selectListByOutId(id);
        List<List<ErpSaleOutItemDO>> diffList = diffList(oldList, newList, // id 不同，就认为是不同的记录
                (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setOutId(id));
            saleOutItemMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            saleOutItemMapper.updateBatch(diffList.get(1));
            //同步销售出库qr表
            Set<Long> itemsId = diffList.get(1).stream().map(ErpSaleOutItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpSaleOutItemsQrDO::getOutItemId,itemsId);
            List<ErpSaleOutItemsQrDO> oldErpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
            if (!oldErpSaleOutItemsQrDOS.isEmpty()){
                HashMap<Long,ErpSaleOutItemDO> erpSaleOutItemsQrDOHashMap = new HashMap<>();//利用HashMap索引更快
                List<ErpSaleOutItemsQrDO> updateErpSaleOutItemsQrDO =new ArrayList<>();
                for (ErpSaleOutItemDO erpSaleOutItemDO : diffList.get(1)) {
                    erpSaleOutItemsQrDOHashMap.put(erpSaleOutItemDO.getId(),erpSaleOutItemDO);
                }

                for (ErpSaleOutItemsQrDO newErpSaleOutItemsQrDO : oldErpSaleOutItemsQrDOS) {//比对同步qr表
                    if (erpSaleOutItemsQrDOHashMap.containsKey(newErpSaleOutItemsQrDO.getOutItemId())){

                        //价格，货位方面变动
                        ErpSaleOutItemDO erpSaleOutItemDO = erpSaleOutItemsQrDOHashMap.get(newErpSaleOutItemsQrDO.getOutItemId());
                        newErpSaleOutItemsQrDO.setWarehouseId(erpSaleOutItemDO.getWarehouseId());
                        newErpSaleOutItemsQrDO.setProductPrice(erpSaleOutItemDO.getProductPrice());
                        newErpSaleOutItemsQrDO.setTaxPercent(erpSaleOutItemDO.getTaxPercent());
                        newErpSaleOutItemsQrDO.setTotalPrice(erpSaleOutItemDO.getProductPrice());//二维码总价对应单价
                        if ( erpSaleOutItemDO.getProductPrice() == null || erpSaleOutItemDO.getTaxPercent() == null) {
                            newErpSaleOutItemsQrDO.setTaxPrice(BigDecimal.ZERO);
                        }else {
                            newErpSaleOutItemsQrDO.setTaxPrice(erpSaleOutItemDO.getProductPrice().multiply(erpSaleOutItemDO.getTaxPercent()));
                        }
                        updateErpSaleOutItemsQrDO.add(newErpSaleOutItemsQrDO);
                    }
                }
                saleOutItemsQrMapper.updateBatch(updateErpSaleOutItemsQrDO);

            }
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            saleOutItemMapper.deleteBatchIds(convertList(diffList.get(2), ErpSaleOutItemDO::getId));
            //同步删除，销售出库qr表
            Set<Long> itemsId = diffList.get(2).stream().map(ErpSaleOutItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpSaleOutItemsQrDO::getOutItemId,itemsId);
            List<ErpSaleOutItemsQrDO> oldErpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
            if (!oldErpSaleOutItemsQrDOS.isEmpty()){
                saleOutItemsQrMapper.deleteByIds(oldErpSaleOutItemsQrDOS);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteSaleOut(List<Long> ids) {
        // 1. 校验不处于已审批
        List<ErpSaleOutDO> saleOuts = saleOutMapper.selectBatchIds(ids);
        if (CollUtil.isEmpty(saleOuts)) {
            return;
        }
        saleOuts.forEach(saleOut -> {
            if (ErpAuditStatus.APPROVE.getStatus().equals(saleOut.getStatus())) {
                throw exception(SALE_OUT_DELETE_FAIL_APPROVE, saleOut.getNo());
            }
        });

        // 2. 遍历删除，并记录操作日志
        saleOuts.forEach(saleOut -> {
            // 2.1 删除订单
            saleOutMapper.deleteById(saleOut.getId());
            // 2.2 删除订单项
            saleOutItemMapper.deleteByOutId(saleOut.getId());
            saleOutItemsQrMapper.deleteByOutId(saleOut.getId());

            // 2.3 更新销售订单的出库数量
            updateSaleOrderOutCount(saleOut.getOrderId());
        });

    }

    private ErpSaleOutDO validateSaleOutExists(Long id) {
        ErpSaleOutDO saleOut = saleOutMapper.selectById(id);
        if (saleOut == null) {
            throw exception(SALE_OUT_NOT_EXISTS);
        }
        return saleOut;
    }

/*            新增销售出库单
        a)判断需要扫描数与实际扫描数是否一致
        b)判断是否扫描的有重复二维码
        c)判断二维码是否已经存在于数据库*/
    private void validateCreateSaleOutItemsQrInExists(ErpSaleOutSaveReqVO updateReqVO) {

        //a)判断需要扫描数与实际扫描数是否一致
        List<ErpSaleOutSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpSaleOutSaveReqVO.Item item : items) {
            //判断当前item是否一物一码
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(SALE_OUT_ITEMS_QR_INCONSISTEN_QUANTITY);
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
            throw exception(SALE_OUT_ITEMS_QR_REPEAT);
        }
        if (qrStrList.isEmpty()){
            return;
        }
        //根据字典查询，判断二维码是否规范
        dictDataService.validateQrcodes(qrStrList);

        // c)判断二维码是否已经存在于数据库

        LambdaQueryWrapper<ErpSaleOutItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemsQrDOLambdaQueryWrapper.in(ErpSaleOutItemsQrDO::getQr,qrStrList);
        List<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);

        //查询数据库有无此二维码
        if(CollUtil.isNotEmpty(erpSaleOutItemsQrDOS)) {
            throw exception(SALE_OUT_ITEMS_QR_EXISTS);
        }
    }

    private void validateUpdateSaleOutItemsQrInExists(ErpSaleOutSaveReqVO updateReqVO) {

        //a)判断需要扫描数与实际扫描数是否一致
        List<ErpSaleOutSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpSaleOutSaveReqVO.Item item : items) {
            //判断当前item是否一物一码
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(SALE_OUT_ITEMS_QR_INCONSISTEN_QUANTITY);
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
            throw exception(SALE_OUT_ITEMS_QR_REPEAT);
        }
        //根据字典查询，判断二维码是否规范
        dictDataService.validateQrcodes(qrStrList);

        // 1.5.3 检验二维码是否已经存在数据库里

        //1.5.3.1查询库中设备二维码
        LambdaQueryWrapper<ErpSaleOutItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemsQrDOLambdaQueryWrapper.eq(ErpSaleOutItemsQrDO::getOutId, updateReqVO.getId());
        List<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
        List<String> qrList = erpSaleOutItemsQrDOS.stream()
                .map(ErpSaleOutItemsQrDO::getQr)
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
            LambdaQueryWrapper<ErpSaleOutItemsQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpSaleOutItemsQrDO.class).in(ErpSaleOutItemsQrDO::getQr, result);
            List<ErpSaleOutItemsQrDO> erpPurchaseReturnItemsQrDOS = saleOutItemsQrMapper.selectList(lambdaQueryWrapper);
            if (CollUtil.isNotEmpty(erpPurchaseReturnItemsQrDOS)) {
                throw exception(SALE_OUT_ITEMS_QR_EXISTS);
            }
        }

    }

        @Override
    public ErpSaleOutDO getSaleOut(Long id) {
        return saleOutMapper.selectById(id);
    }

    @Override
    public ErpSaleOutDO validateSaleOut(Long id) {
        ErpSaleOutDO saleOut = validateSaleOutExists(id);
        if (ObjectUtil.notEqual(saleOut.getStatus(), ErpAuditStatus.APPROVE.getStatus())) {
            throw exception(SALE_OUT_NOT_APPROVE);
        }
        return saleOut;
    }

    @Override
    public PageResult<ErpSaleOutDO> getSaleOutPage(ErpSaleOutPageReqVO pageReqVO) {
        return saleOutMapper.selectPage(pageReqVO);
    }

    // ==================== 销售出库项 ====================

    @Override
    public List<ErpSaleOutItemDO> getSaleOutItemListByOutId(Long outId) {
        return saleOutItemMapper.selectListByOutId(outId);
    }

    @Override
    public List<ErpSaleOutItemDO> getSaleOutItemListByOutIds(Collection<Long> outIds) {
        if (CollUtil.isEmpty(outIds)) {
            return Collections.emptyList();
        }
        return saleOutItemMapper.selectListByOutIds(outIds);
    }

    @Override
    public PageResult<ErpSaleOutRespVO> getSaleOutPageByorderNo(ErpSaleOutPageReqVO pageReqVO) {
        PageResult<ErpSaleOutDO> pageResult = saleOutMapper.selectPage(pageReqVO);

        if (CollUtil.isEmpty(pageResult.getList())) {
            return PageResult.empty(pageResult.getTotal());
        }
        //多个出库单 只用来展示第一条出库单
        ErpSaleOutDO erpSaleOutDO = pageResult.getList().get(0);
        // 1.1 出库项
        Set<Long> outid = convertSet(pageResult.getList(), ErpSaleOutDO::getId);
        LambdaQueryWrapper<ErpSaleOutItemDO> erpSaleOutItemDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpSaleOutItemDOLambdaQueryWrapper.in(ErpSaleOutItemDO::getOutId, outid);
        //查询多个入库单的多个设备
        List<ErpSaleOutItemDO> erpSaleOutItemDOS = saleOutItemMapper.selectList(erpSaleOutItemDOLambdaQueryWrapper);

        // 根据productId进行升序排序 用于规则展示
        List<ErpSaleOutItemDO> sortSaleOutItemDOS = erpSaleOutItemDOS.stream()
                .sorted(Comparator.comparing(ErpSaleOutItemDO::getProductId))
                .collect(Collectors.toList());

        //注意！ 只展示第一条入库单，项全部展示
        List<ErpSaleOutDO> list=new ArrayList<>();
        list.add(erpSaleOutDO);
        pageResult.setList(list);
        Map<Long, List<ErpSaleOutItemDO>> purchaseInItemMap = new HashMap<>();
        purchaseInItemMap.put(erpSaleOutDO.getId(), sortSaleOutItemDOS);


        // 1.2 产品信息
        Map<Long, ErpProductRespVO> productMap = productService.getProductVOMap(
                convertSet(sortSaleOutItemDOS, ErpSaleOutItemDO::getProductId));

        // 1.3 管理员信息
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(
                convertSet(pageResult.getList(), purchaseIn -> Long.parseLong(purchaseIn.getCreator())));

        //使用orderInItemId进行分组,map值为qr
        LambdaQueryWrapper<ErpSaleOutItemsQrDO> qrEq = Wrappers.lambdaQuery(ErpSaleOutItemsQrDO.class)
                .in(ErpSaleOutItemsQrDO::getOutId, outid);
        List<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(qrEq);
        Map<Long, List<String>> qrMap = erpSaleOutItemsQrDOS.stream().collect(Collectors.groupingBy(ErpSaleOutItemsQrDO::getOutItemId, Collectors.mapping(ErpSaleOutItemsQrDO::getQr, Collectors.toList())));

        Map<Long, ErpWarehouseDO> warehouseMap = erpWarehouseService.getWarehouseMap(//仓库信息
                convertSet(sortSaleOutItemDOS, ErpSaleOutItemDO::getWarehouseId)
        );
        Map<Long, WarehouseLocationDO> warehouseLocationMap = erpWarehouseService.getWarehouseLocationMap(
                convertSet(sortSaleOutItemDOS, ErpSaleOutItemDO::getWarehouseLocationId)
        );

        // 2. 开始拼接
        return BeanUtils.toBean(pageResult, ErpSaleOutRespVO.class, saleout -> {
            saleout.setItems(BeanUtils.toBean(purchaseInItemMap.get(saleout.getId()), ErpSaleOutRespVO.Item.class,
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
            saleout.setProductNames(CollUtil.join(saleout.getItems(), "，", ErpSaleOutRespVO.Item::getProductName));
            MapUtils.findAndThen(userMap, Long.parseLong(saleout.getCreator()), user -> saleout.setCreatorName(user.getNickname()));
        });
    }

    // ==================== 销售出库二维码 ====================
    private void deleteOrInsertqr(ErpSaleOutSaveReqVO updateReqVO){
        List<String> insertQrList = new ArrayList<>();
        List<String> deleteQrList = new ArrayList<>();
        List<ErpSaleOutItemsQrDO> insertErpSaleReturnItemsQrDOList = new ArrayList<>();

        for (ErpSaleOutSaveReqVO.Item item : updateReqVO.getItems()) {
            if (item.getInsertQrList() !=null &&!item.getInsertQrList().isEmpty()){//新增qr
                insertQrList.addAll(item.getInsertQrList());
                for (String qr : item.getInsertQrList()) {
                    ErpSaleOutItemsQrDO erpSaleOutSaveReqVO = BeanUtil.toBean(item, ErpSaleOutItemsQrDO.class);
                    erpSaleOutSaveReqVO.setOutId(updateReqVO.getId());
                    erpSaleOutSaveReqVO.setQr(qr);
                    erpSaleOutSaveReqVO.setOrderItemId(item.getId());
                    erpSaleOutSaveReqVO.setCount(BigDecimal.ONE);
                    erpSaleOutSaveReqVO.setTotalPrice(erpSaleOutSaveReqVO.getProductPrice());
                    if (item.getTaxPrice() == null || item.getCount() == null || item.getCount().compareTo(BigDecimal.ZERO) == 0) {
                        erpSaleOutSaveReqVO.setTaxPrice(BigDecimal.ZERO);
                    }else {
                        erpSaleOutSaveReqVO.setTaxPercent(item.getTaxPrice().divide(item.getCount(), 5, RoundingMode.HALF_UP));
                    }
                    erpSaleOutSaveReqVO.setId(null);
                    insertErpSaleReturnItemsQrDOList.add(erpSaleOutSaveReqVO);
                }
            }
            if (item.getInsertQrList() !=null && !item.getDeleteQrList().isEmpty()){//删除qr
                deleteQrList.addAll(item.getDeleteQrList());

            }
        }


        if (!insertQrList.isEmpty()) {//新增操作
            LambdaQueryWrapper<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpSaleOutItemsQrDO::getQr, insertErpSaleReturnItemsQrDOList);

            List<ErpSaleOutItemsQrDO> erpSaleReturnItemsQrDOList = saleOutItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
            if (erpSaleReturnItemsQrDOList.isEmpty()) {
                saleOutItemsQrMapper.insertBatch(insertErpSaleReturnItemsQrDOList);
            }
            else {
                throw exception(SALE_OUT_ITEMS_QR_EXISTS);
            }
        }

        if (!deleteQrList.isEmpty()){//删除操作
            LambdaQueryWrapper<ErpSaleOutItemsQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
            doLambdaQueryWrapper.in(ErpSaleOutItemsQrDO::getQr,deleteQrList);
            List<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(doLambdaQueryWrapper);

            if (!erpSaleOutItemsQrDOS.isEmpty() ){
                Set<Long> deleteIds = erpSaleOutItemsQrDOS.stream().map(ErpSaleOutItemsQrDO::getId).collect(Collectors.toSet());
                saleOutItemsQrMapper.deleteByIds(deleteIds);
            }

        }

    }

}