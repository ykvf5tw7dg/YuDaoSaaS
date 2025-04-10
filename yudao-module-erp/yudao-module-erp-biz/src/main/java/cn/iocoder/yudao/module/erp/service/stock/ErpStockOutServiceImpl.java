package cn.iocoder.yudao.module.erp.service.stock;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.number.MoneyUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.in.ErpStockInSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.out.ErpStockOutPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.out.ErpStockOutSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.*;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockOutItemMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockOutItemsQrMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockOutMapper;
import cn.iocoder.yudao.module.erp.dal.redis.no.ErpNoRedisDAO;
import cn.iocoder.yudao.module.erp.enums.ErpAuditStatus;
import cn.iocoder.yudao.module.erp.enums.stock.ErpStockRecordBizTypeEnum;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import cn.iocoder.yudao.module.erp.service.sale.ErpCustomerService;
import cn.iocoder.yudao.module.erp.service.stock.bo.ErpStockRecordCreateReqBO;
import cn.iocoder.yudao.module.system.service.dict.DictDataService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.*;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

// TODO 芋艿：记录操作日志

/**
 * ERP 其它出库单 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ErpStockOutServiceImpl implements ErpStockOutService {

    @Resource
    private ErpStockOutMapper stockOutMapper;
    @Resource
    private ErpStockOutItemMapper stockOutItemMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;

    @Resource
    private ErpProductService productService;
    @Resource
    private ErpWarehouseService warehouseService;
    @Resource
    private ErpCustomerService customerService;
    @Resource
    private ErpStockRecordService stockRecordService;
    @Resource
    private DictDataService dictDataService;
    @Resource
    private ErpStockOutItemsQrMapper stockOutItemsQrMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createStockOut(ErpStockOutSaveReqVO createReqVO) {
        // 1.1 校验出库项的有效性
        List<ErpStockOutItemDO> stockOutItems = validateStockOutItems(createReqVO.getItems());
        // 1.2 校验客户
        customerService.validateCustomer(createReqVO.getCustomerId());
        // 1.3 生成出库单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.STOCK_OUT_NO_PREFIX);
        if (stockOutMapper.selectByNo(no) != null) {
            throw exception(STOCK_OUT_NO_EXISTS);
        }
        //1.4 校验二维码
        validateCreateItemsQrInExists(createReqVO);

        // 2.1 插入出库单
        ErpStockOutDO stockOut = BeanUtils.toBean(createReqVO, ErpStockOutDO.class, in -> in
                .setNo(no).setStatus(ErpAuditStatus.PROCESS.getStatus())
                .setTotalCount(getSumValue(stockOutItems, ErpStockOutItemDO::getCount, BigDecimal::add))
                .setTotalPrice(getSumValue(stockOutItems, ErpStockOutItemDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO)));
        stockOutMapper.insert(stockOut);
        // 2.2 插入出库单项
        stockOutItems.forEach(o -> o.setOutId(stockOut.getId()));
        stockOutItemMapper.insertBatch(stockOutItems);

        //2.3 插入入库二维码
        List<ErpStockOutItemsQrDO> qrList = new ArrayList<>();
        for (int i = 0; i < stockOutItems.size(); i++) {
            //判断当前item是否一物一码
            ErpStockOutSaveReqVO.Item item = createReqVO.getItems().get(i);
            if (item.getIfQr() == 0) {
                String[] qrs = item.getQrcodes().split("\\n");
                // 2.3.1 构建入库项二维码
                for (String qr : qrs) {
                    ErpStockOutItemsQrDO erpStockInItemsQrDO = BeanUtil.toBean(stockOutItems.get(i), ErpStockOutItemsQrDO.class);
                    erpStockInItemsQrDO.setOutId(stockOut.getId());
                    erpStockInItemsQrDO.setQr(qr);
                    erpStockInItemsQrDO.setOutItemId(stockOutItems.get(i).getId());
                    erpStockInItemsQrDO.setId(null);
                    qrList.add(erpStockInItemsQrDO);
                }
            }
        }
        stockOutItemsQrMapper.insertBatch(qrList);
        return stockOut.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStockOut(ErpStockOutSaveReqVO updateReqVO) {
        // 1.1 校验存在
        ErpStockOutDO stockOut = validateStockOutExists(updateReqVO.getId());
        if (ErpAuditStatus.APPROVE.getStatus().equals(stockOut.getStatus())) {
            throw exception(STOCK_OUT_UPDATE_FAIL_APPROVE, stockOut.getNo());
        }
        // 1.2 校验客户
        customerService.validateCustomer(updateReqVO.getCustomerId());
        // 1.3 校验出库项的有效性
        List<ErpStockOutItemDO> stockOutItems = validateStockOutItems(updateReqVO.getItems());
        //1.4 校验码的有效性
        validateUpdateItemsQrInExists(updateReqVO);

        // 2.1 更新出库单
        ErpStockOutDO updateObj = BeanUtils.toBean(updateReqVO, ErpStockOutDO.class, in -> in
                .setTotalCount(getSumValue(stockOutItems, ErpStockOutItemDO::getCount, BigDecimal::add))
                .setTotalPrice(getSumValue(stockOutItems, ErpStockOutItemDO::getTotalPrice, BigDecimal::add)));
        stockOutMapper.updateById(updateObj);
        // 2.2 更新出库单项
        updateStockOutItemList(updateReqVO.getId(), stockOutItems);
        //4.1 二维码删除或增加
        deleteOrInsertqr(updateReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStockOutStatus(Long id, Integer status) {
        boolean approve = ErpAuditStatus.APPROVE.getStatus().equals(status);
        // 1.1 校验存在
        ErpStockOutDO stockOut = validateStockOutExists(id);
        // 1.2 校验状态
        if (stockOut.getStatus().equals(status)) {
            throw exception(approve ? STOCK_OUT_APPROVE_FAIL : STOCK_OUT_PROCESS_FAIL);
        }

        // 2. 更新状态
        int updateCount = stockOutMapper.updateByIdAndStatus(id, stockOut.getStatus(),
                new ErpStockOutDO().setStatus(status));
        if (updateCount == 0) {
            throw exception(approve ? STOCK_OUT_APPROVE_FAIL : STOCK_OUT_PROCESS_FAIL);
        }

        // 3. 变更库存
        List<ErpStockOutItemDO> stockOutItems = stockOutItemMapper.selectListByOutId(id);
        Integer bizType = approve ? ErpStockRecordBizTypeEnum.OTHER_OUT.getType()
                : ErpStockRecordBizTypeEnum.OTHER_OUT_CANCEL.getType();
        stockOutItems.forEach(stockOutItem -> {
            //todo 其他出库等待添加货位编号
            BigDecimal count = approve ? stockOutItem.getCount().negate() : stockOutItem.getCount();
            stockRecordService.createStockRecord(new ErpStockRecordCreateReqBO(
                    stockOutItem.getProductId(), stockOutItem.getWarehouseId(),0L, count,
                    bizType, stockOutItem.getOutId(), stockOutItem.getId(), stockOut.getNo()));
        });
    }

    private List<ErpStockOutItemDO> validateStockOutItems(List<ErpStockOutSaveReqVO.Item> list) {
        // 1.1 校验产品存在
        List<ErpProductDO> productList = productService.validProductList(
                convertSet(list, ErpStockOutSaveReqVO.Item::getProductId));
        Map<Long, ErpProductDO> productMap = convertMap(productList, ErpProductDO::getId);
        // 1.2 校验仓库存在
        warehouseService.validWarehouseList(convertSet(list, ErpStockOutSaveReqVO.Item::getWarehouseId));
        // 2. 转化为 ErpStockOutItemDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, ErpStockOutItemDO.class, item -> item
                .setProductUnitId(productMap.get(item.getProductId()).getUnitId())
                .setTotalPrice(MoneyUtils.priceMultiply(item.getProductPrice(), item.getCount()))));
    }
    /*        二维码新增校验
    a)判断需要扫描数与实际扫描数是否一致
    b)判断是否扫描的有重复二维码
    c)判断二维码是否已经存在于数据库
    d)判断二维码命名是否规范
    */
    private void validateCreateItemsQrInExists(ErpStockOutSaveReqVO updateReqVO) {

        //a)判断需要扫描数与实际扫描数是否一致
        List<ErpStockOutSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpStockOutSaveReqVO.Item item : items) {
            //判断当前item是否一物一码
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(ITEMS_QR_INCONSISTEN_QUANTITY);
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
            throw exception(ITEMS_QR_REPEAT);
        }
        //根据字典查询，判断二维码是否规范
        if (qrStrList.isEmpty()){
            return;
        }
        dictDataService.validateQrcodes(qrStrList);

        // c)判断二维码是否已经存在于数据库

        LambdaQueryWrapper<ErpStockOutItemsQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
        doLambdaQueryWrapper.in(ErpStockOutItemsQrDO::getQr,qrStrList);
        List<ErpStockOutItemsQrDO> erpSaleOutItemsQrDOS = stockOutItemsQrMapper.selectList(doLambdaQueryWrapper);

        //查询数据库有无此二维码
        if(CollUtil.isNotEmpty(erpSaleOutItemsQrDOS)) {
            throw exception(ITEMS_QR_EXISTS);
        }
    }

    private void validateUpdateItemsQrInExists(ErpStockOutSaveReqVO updateReqVO) {

        //a)判断需要扫描数与实际扫描数是否一致
        List<ErpStockOutSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpStockOutSaveReqVO.Item item : items) {
            //判断当前item是否一物一码
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(ITEMS_QR_INCONSISTEN_QUANTITY);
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
            throw exception(ITEMS_QR_REPEAT);
        }
        //根据字典查询，判断二维码是否规范
        if (qrStrList.isEmpty()){
            return;
        }
        dictDataService.validateQrcodes(qrStrList);

        // 1.5.3 检验二维码是否已经存在数据库里

        //1.5.3.1查询库中设备二维码
        LambdaQueryWrapper<ErpStockOutItemsQrDO> erpStockOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpStockOutItemsQrDOLambdaQueryWrapper.eq(ErpStockOutItemsQrDO::getOutId, updateReqVO.getId());
        List<ErpStockOutItemsQrDO> erpStockInItemsQrDOS = stockOutItemsQrMapper.selectList(erpStockOutItemsQrDOLambdaQueryWrapper);
        List<String> qrList = erpStockInItemsQrDOS.stream()
                .map(ErpStockOutItemsQrDO::getQr)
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
            LambdaQueryWrapper<ErpStockOutItemsQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpStockOutItemsQrDO.class).in(ErpStockOutItemsQrDO::getQr, result);
            List<ErpStockOutItemsQrDO> erpPurchaseReturnItemsQrDOS = stockOutItemsQrMapper.selectList(lambdaQueryWrapper);
            if (CollUtil.isNotEmpty(erpPurchaseReturnItemsQrDOS)) {
                throw exception(ITEMS_QR_EXISTS);
            }
        }

    }

    private void updateStockOutItemList(Long id, List<ErpStockOutItemDO> newList) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<ErpStockOutItemDO> oldList = stockOutItemMapper.selectListByOutId(id);
        List<List<ErpStockOutItemDO>> diffList = diffList(oldList, newList, // id 不同，就认为是不同的记录
                (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setOutId(id));
            stockOutItemMapper.insertBatch(diffList.get(0));

        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            stockOutItemMapper.updateBatch(diffList.get(1));
            //同步qr表
            Set<Long> itemsId = diffList.get(1).stream().map(ErpStockOutItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpStockOutItemsQrDO> erpStockOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpStockOutItemsQrDOLambdaQueryWrapper.in(ErpStockOutItemsQrDO::getOutItemId,itemsId);
            List<ErpStockOutItemsQrDO> oldErpSaleOutItemsQrDOS = stockOutItemsQrMapper.selectList(erpStockOutItemsQrDOLambdaQueryWrapper);
            if (!oldErpSaleOutItemsQrDOS.isEmpty()){
                HashMap<Long,ErpStockOutItemDO> stockOutItemDOHashMap = new HashMap<>();//利用HashMap索引更快
                List<ErpStockOutItemsQrDO> updateDos =new ArrayList<>();
                for (ErpStockOutItemDO erpStockInItemDO : diffList.get(1)) {
                    stockOutItemDOHashMap.put(erpStockInItemDO.getId(), erpStockInItemDO);
                }

                for (ErpStockOutItemsQrDO erpStockOutItemsQrDO : oldErpSaleOutItemsQrDOS) {//比对同步qr表
                    if (stockOutItemDOHashMap.containsKey(erpStockOutItemsQrDO.getOutItemId())){

                        //价格，货位方面变动
                        ErpStockOutItemDO erpStockOutItemDO = stockOutItemDOHashMap.get(erpStockOutItemsQrDO.getOutItemId());
                        erpStockOutItemsQrDO.setWarehouseId(erpStockOutItemDO.getWarehouseId());
                        erpStockOutItemsQrDO.setWarehouseLocationId(erpStockOutItemDO.getWarehouseLocationId());
                        erpStockOutItemsQrDO.setProductPrice(erpStockOutItemDO.getProductPrice());
//                        erpStockInItemsQrDO.setTaxPercent(erpStockInItemDO.getTaxPercent());
//                        erpStockInItemsQrDO.setTotalPrice(erpStockInItemDO.getProductPrice());//二维码总价对应单价
//                        if ( erpStockInItemDO.getProductPrice() == null || erpStockInItemDO.getTaxPercent() == null) {
//                            erpStockInItemsQrDO.setTaxPrice(BigDecimal.ZERO);
//                        }else {
//                            erpStockInItemsQrDO.setTaxPrice(erpStockInItemDO.getProductPrice().multiply(erpStockInItemDO.getTaxPercent()));
//                        }
                        updateDos.add(erpStockOutItemsQrDO);
                    }
                }
                stockOutItemsQrMapper.updateBatch(updateDos);

            }
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            stockOutItemMapper.deleteBatchIds(convertList(diffList.get(2), ErpStockOutItemDO::getId));
            //同步删除，qr表
            Set<Long> itemsId = diffList.get(2).stream().map(ErpStockOutItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpStockOutItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpStockOutItemsQrDO::getOutItemId,itemsId);
            List<ErpStockOutItemsQrDO> erpStockInItemsQrDOS = stockOutItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
            if (!erpStockInItemsQrDOS.isEmpty()){
                stockOutItemsQrMapper.deleteByIds(erpStockInItemsQrDOS);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteStockOut(List<Long> ids) {
        // 1. 校验不处于已审批
        List<ErpStockOutDO> stockOuts = stockOutMapper.selectBatchIds(ids);
        if (CollUtil.isEmpty(stockOuts)) {
            return;
        }
        stockOuts.forEach(stockOut -> {
            if (ErpAuditStatus.APPROVE.getStatus().equals(stockOut.getStatus())) {
                throw exception(STOCK_OUT_DELETE_FAIL_APPROVE, stockOut.getNo());
            }
        });

        // 2. 遍历删除，并记录操作日志
        stockOuts.forEach(stockOut -> {
            // 2.1 删除出库单
            stockOutMapper.deleteById(stockOut.getId());
            // 2.2 删除出库单项
            stockOutItemMapper.deleteByOutId(stockOut.getId());
        });
    }

    private ErpStockOutDO validateStockOutExists(Long id) {
        ErpStockOutDO stockOut = stockOutMapper.selectById(id);
        if (stockOut == null) {
            throw exception(STOCK_OUT_NOT_EXISTS);
        }
        return stockOut;
    }

    @Override
    public ErpStockOutDO getStockOut(Long id) {
        return stockOutMapper.selectById(id);
    }

    @Override
    public PageResult<ErpStockOutDO> getStockOutPage(ErpStockOutPageReqVO pageReqVO) {
        return stockOutMapper.selectPage(pageReqVO);
    }

    // ==================== 出库项 ====================

    @Override
    public List<ErpStockOutItemDO> getStockOutItemListByOutId(Long outId) {
        return stockOutItemMapper.selectListByOutId(outId);
    }

    @Override
    public List<ErpStockOutItemDO> getStockOutItemListByOutIds(Collection<Long> outIds) {
        if (CollUtil.isEmpty(outIds)) {
            return Collections.emptyList();
        }
        return stockOutItemMapper.selectListByOutIds(outIds);
    }
    // ==================== 销售出库二维码 ====================
    private void deleteOrInsertqr(ErpStockOutSaveReqVO updateReqVO){
        List<String> insertQrList = new ArrayList<>();
        List<String> deleteQrList = new ArrayList<>();
        List<ErpStockOutItemsQrDO> insertErpSaleReturnItemsQrDOList = new ArrayList<>();

        for (ErpStockOutSaveReqVO.Item item : updateReqVO.getItems()) {
            if (item.getInsertQrList() !=null &&!item.getInsertQrList().isEmpty()){//新增qr
                insertQrList.addAll(item.getInsertQrList());
                for (String qr : item.getInsertQrList()) {
                    ErpStockOutItemsQrDO erpStockOutItemsQrDO = BeanUtil.toBean(item, ErpStockOutItemsQrDO.class);
                    erpStockOutItemsQrDO.setOutId(updateReqVO.getId());
                    erpStockOutItemsQrDO.setQr(qr);
                    erpStockOutItemsQrDO.setOutItemId(item.getId());
                    erpStockOutItemsQrDO.setCount(BigDecimal.ONE);
                    erpStockOutItemsQrDO.setTotalPrice(erpStockOutItemsQrDO.getProductPrice());
                    erpStockOutItemsQrDO.setProductPrice(erpStockOutItemsQrDO.getProductPrice());
//                    if (item.getTaxPrice() == null || item.getCount() == null || item.getCount().compareTo(BigDecimal.ZERO) == 0) {
//                        erpStockOutItemsQrDO.setTaxPrice(BigDecimal.ZERO);
//                    }else {
//                        erpStockOutItemsQrDO.setTaxPercent(item.getTaxPrice().divide(item.getCount(), 5, RoundingMode.HALF_UP));
//                    }
                    erpStockOutItemsQrDO.setId(null);
                    insertErpSaleReturnItemsQrDOList.add(erpStockOutItemsQrDO);
                }
            }
            if (item.getInsertQrList() !=null && !item.getDeleteQrList().isEmpty()){//删除qr
                deleteQrList.addAll(item.getDeleteQrList());

            }
        }


        if (!insertQrList.isEmpty()) {//新增操作
            LambdaQueryWrapper<ErpStockOutItemsQrDO> erpStockOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpStockOutItemsQrDOLambdaQueryWrapper.in(ErpStockOutItemsQrDO::getQr, insertErpSaleReturnItemsQrDOList);

            List<ErpStockOutItemsQrDO> erpSaleReturnItemsQrDOList = stockOutItemsQrMapper.selectList(erpStockOutItemsQrDOLambdaQueryWrapper);
            if (erpSaleReturnItemsQrDOList.isEmpty()) {
                stockOutItemsQrMapper.insertBatch(insertErpSaleReturnItemsQrDOList);
            }
            else {
                throw exception(ITEMS_QR_EXISTS);
            }
        }

        if (!deleteQrList.isEmpty()){//删除操作
            LambdaQueryWrapper<ErpStockOutItemsQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
            doLambdaQueryWrapper.in(ErpStockOutItemsQrDO::getQr,deleteQrList);
            List<ErpStockOutItemsQrDO> erpStockOutItemsQrDOS = stockOutItemsQrMapper.selectList(doLambdaQueryWrapper);

            if (!erpStockOutItemsQrDOS.isEmpty() ){
                Set<Long> deleteIds = erpStockOutItemsQrDOS.stream().map(ErpStockOutItemsQrDO::getId).collect(Collectors.toSet());
                stockOutItemsQrMapper.deleteByIds(deleteIds);
            }

        }

    }

}