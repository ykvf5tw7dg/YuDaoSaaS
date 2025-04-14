package cn.iocoder.yudao.module.erp.service.stock;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.number.MoneyUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.in.ErpStockInPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.in.ErpStockInSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockInDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockInItemDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockInItemsQrDO;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockInItemMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockInItemsQrMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockInMapper;
import cn.iocoder.yudao.module.erp.dal.redis.no.ErpNoRedisDAO;
import cn.iocoder.yudao.module.erp.enums.ErpAuditStatus;
import cn.iocoder.yudao.module.erp.enums.stock.ErpStockRecordBizTypeEnum;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import cn.iocoder.yudao.module.erp.service.purchase.ErpSupplierService;
import cn.iocoder.yudao.module.erp.service.stock.bo.ErpStockRecordCreateReqBO;
import cn.iocoder.yudao.module.system.service.dict.DictDataService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.annotation.Resource;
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
 * ERP 其它入库单 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ErpStockInServiceImpl implements ErpStockInService {

    @Resource
    private ErpStockInMapper stockInMapper;
    @Resource
    private ErpStockInItemMapper stockInItemMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;

    @Resource
    private ErpProductService productService;
    @Resource
    private ErpWarehouseService warehouseService;
    @Resource
    private ErpSupplierService supplierService;
    @Resource
    private ErpStockRecordService stockRecordService;
    @Resource
    private DictDataService dictDataService;
    @Resource
    private ErpStockInItemsQrMapper stockInItemsQrMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createStockIn(ErpStockInSaveReqVO createReqVO) {
        // 1.1 校验入库项的有效性
        List<ErpStockInItemDO> stockInItems = validateStockInItems(createReqVO.getItems());
        // 1.2 校验供应商
        supplierService.validateSupplier(createReqVO.getSupplierId());
        // 1.3 生成入库单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.STOCK_IN_NO_PREFIX);
        if (stockInMapper.selectByNo(no) != null) {
            throw exception(STOCK_IN_NO_EXISTS);
        }
        //1.6 校验二维码
        validateCreateItemsQrInExists(createReqVO);

        // 2.1 插入入库单
        ErpStockInDO stockIn = BeanUtils.toBean(createReqVO, ErpStockInDO.class, in -> in
                .setNo(no).setStatus(ErpAuditStatus.PROCESS.getStatus())
                .setTotalCount(getSumValue(stockInItems, ErpStockInItemDO::getCount, BigDecimal::add))
                .setTotalPrice(getSumValue(stockInItems, ErpStockInItemDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO)));
        stockInMapper.insert(stockIn);
        // 2.2 插入入库单项
        stockInItems.forEach(o -> o.setInId(stockIn.getId()));
        stockInItemMapper.insertBatch(stockInItems);

        //2.3 插入入库二维码
        List<ErpStockInItemsQrDO> qrList = new ArrayList<>();
        for (int i = 0; i < stockInItems.size(); i++) {
            //判断当前item是否一物一码
            ErpStockInSaveReqVO.Item item = createReqVO.getItems().get(i);
            if (item.getIfQr() == 0) {
                String[] qrs = item.getQrcodes().split("\\n");
                // 2.3.1 构建入库项二维码
                for (String qr : qrs) {
                    ErpStockInItemsQrDO erpStockInItemsQrDO = BeanUtil.toBean(stockInItems.get(i), ErpStockInItemsQrDO.class);
                    erpStockInItemsQrDO.setInId(stockIn.getId());
                    erpStockInItemsQrDO.setQr(qr);
                    erpStockInItemsQrDO.setOrderInItemId(stockInItems.get(i).getId());
                    erpStockInItemsQrDO.setId(null);
                    qrList.add(erpStockInItemsQrDO);
                }
            }
        }
        stockInItemsQrMapper.insertBatch(qrList);
        return stockIn.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStockIn(ErpStockInSaveReqVO updateReqVO) {
        // 1.1 校验存在
        ErpStockInDO stockIn = validateStockInExists(updateReqVO.getId());
        if (ErpAuditStatus.APPROVE.getStatus().equals(stockIn.getStatus())) {
            throw exception(STOCK_IN_UPDATE_FAIL_APPROVE, stockIn.getNo());
        }
        // 1.2 校验供应商
        supplierService.validateSupplier(updateReqVO.getSupplierId());
        // 1.3 校验入库项的有效性
        List<ErpStockInItemDO> stockInItems = validateStockInItems(updateReqVO.getItems());

        //1.4 校验码的有效性
        validateUpdateItemsQrInExists(updateReqVO);

        // 2.1 更新入库单
        ErpStockInDO updateObj = BeanUtils.toBean(updateReqVO, ErpStockInDO.class, in -> in
                .setTotalCount(getSumValue(stockInItems, ErpStockInItemDO::getCount, BigDecimal::add))
                .setTotalPrice(getSumValue(stockInItems, ErpStockInItemDO::getTotalPrice, BigDecimal::add)));
        stockInMapper.updateById(updateObj);
        // 2.2 更新入库单项
        updateStockInItemList(updateReqVO.getId(), stockInItems);
        //4.1 二维码删除或增加
        deleteOrInsertqr(updateReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStockInStatus(Long id, Integer status) {
        boolean approve = ErpAuditStatus.APPROVE.getStatus().equals(status);
        // 1.1 校验存在
        ErpStockInDO stockIn = validateStockInExists(id);
        // 1.2 校验状态
        if (stockIn.getStatus().equals(status)) {
            throw exception(approve ? STOCK_IN_APPROVE_FAIL : STOCK_IN_PROCESS_FAIL);
        }

        // 2. 更新状态
        int updateCount = stockInMapper.updateByIdAndStatus(id, stockIn.getStatus(),
                new ErpStockInDO().setStatus(status));
        if (updateCount == 0) {
            throw exception(approve ? STOCK_IN_APPROVE_FAIL : STOCK_IN_PROCESS_FAIL);
        }

        // 3. 变更库存
        List<ErpStockInItemDO> stockInItems = stockInItemMapper.selectListByInId(id);
        Integer bizType = approve ? ErpStockRecordBizTypeEnum.OTHER_IN.getType()
                : ErpStockRecordBizTypeEnum.OTHER_IN_CANCEL.getType();
        stockInItems.forEach(stockInItem -> {
            BigDecimal count = approve ? stockInItem.getCount() : stockInItem.getCount().negate();
            stockRecordService.createStockRecord(new ErpStockRecordCreateReqBO(
                    stockInItem.getProductId(), stockInItem.getWarehouseId(),stockInItem.getWarehouseLocationId(), count,
                    bizType, stockInItem.getInId(), stockInItem.getId(), stockIn.getNo()));
        });
    }

    private List<ErpStockInItemDO> validateStockInItems(List<ErpStockInSaveReqVO.Item> list) {
        // 1.1 校验产品存在
        List<ErpProductDO> productList = productService.validProductList(
                convertSet(list, ErpStockInSaveReqVO.Item::getProductId));
        Map<Long, ErpProductDO> productMap = convertMap(productList, ErpProductDO::getId);
        // 1.2 校验仓库存在
        warehouseService.validWarehouseList(convertSet(
                list, ErpStockInSaveReqVO.Item::getWarehouseId));
        // 2. 转化为 ErpStockInItemDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, ErpStockInItemDO.class, item -> item
                .setProductUnitId(productMap.get(item.getProductId()).getUnitId())
                .setTotalPrice(MoneyUtils.priceMultiply(item.getProductPrice(), item.getCount()))));
    }

    private void updateStockInItemList(Long id, List<ErpStockInItemDO> newList) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<ErpStockInItemDO> oldList = stockInItemMapper.selectListByInId(id);
        List<List<ErpStockInItemDO>> diffList = diffList(oldList, newList, // id 不同，就认为是不同的记录
                (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setInId(id));
            stockInItemMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            stockInItemMapper.updateBatch(diffList.get(1));
            //同步qr表
            Set<Long> itemsId = diffList.get(1).stream().map(ErpStockInItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpStockInItemsQrDO> erpStockInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpStockInItemsQrDOLambdaQueryWrapper.in(ErpStockInItemsQrDO::getOrderInItemId,itemsId);
            List<ErpStockInItemsQrDO> oldErpSaleOutItemsQrDOS = stockInItemsQrMapper.selectList(erpStockInItemsQrDOLambdaQueryWrapper);
            if (!oldErpSaleOutItemsQrDOS.isEmpty()){
                HashMap<Long,ErpStockInItemDO> erpStockInItemsQrDOHashMap = new HashMap<>();//利用HashMap索引更快
                List<ErpStockInItemsQrDO> updateDos =new ArrayList<>();
                for (ErpStockInItemDO erpStockInItemDO : diffList.get(1)) {
                    erpStockInItemsQrDOHashMap.put(erpStockInItemDO.getId(), erpStockInItemDO);
                }

                for (ErpStockInItemsQrDO erpStockInItemsQrDO : oldErpSaleOutItemsQrDOS) {//比对同步qr表
                    if (erpStockInItemsQrDOHashMap.containsKey(erpStockInItemsQrDO.getOrderInItemId())){

                        //价格，货位方面变动
                        ErpStockInItemDO erpStockInItemDO = erpStockInItemsQrDOHashMap.get(erpStockInItemsQrDO.getOrderInItemId());
                        erpStockInItemsQrDO.setWarehouseId(erpStockInItemDO.getWarehouseId());
                        erpStockInItemsQrDO.setWarehouseLocationId(erpStockInItemDO.getWarehouseLocationId());
                        erpStockInItemsQrDO.setProductPrice(erpStockInItemDO.getProductPrice());
//                        erpStockInItemsQrDO.setTaxPercent(erpStockInItemDO.getTaxPercent());
//                        erpStockInItemsQrDO.setTotalPrice(erpStockInItemDO.getProductPrice());//二维码总价对应单价
//                        if ( erpStockInItemDO.getProductPrice() == null || erpStockInItemDO.getTaxPercent() == null) {
//                            erpStockInItemsQrDO.setTaxPrice(BigDecimal.ZERO);
//                        }else {
//                            erpStockInItemsQrDO.setTaxPrice(erpStockInItemDO.getProductPrice().multiply(erpStockInItemDO.getTaxPercent()));
//                        }
                        updateDos.add(erpStockInItemsQrDO);
                    }
                }
                stockInItemsQrMapper.updateBatch(updateDos);

            }
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            stockInItemMapper.deleteBatchIds(convertList(diffList.get(2), ErpStockInItemDO::getId));
            //同步删除，qr表
            Set<Long> itemsId = diffList.get(2).stream().map(ErpStockInItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpStockInItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpStockInItemsQrDO::getOrderInItemId,itemsId);
            List<ErpStockInItemsQrDO> erpStockInItemsQrDOS = stockInItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
            if (!erpStockInItemsQrDOS.isEmpty()){
                stockInItemsQrMapper.deleteByIds(erpStockInItemsQrDOS);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteStockIn(List<Long> ids) {
        // 1. 校验不处于已审批
        List<ErpStockInDO> stockIns = stockInMapper.selectBatchIds(ids);
        if (CollUtil.isEmpty(stockIns)) {
            return;
        }
        stockIns.forEach(stockIn -> {
            if (ErpAuditStatus.APPROVE.getStatus().equals(stockIn.getStatus())) {
                throw exception(STOCK_IN_DELETE_FAIL_APPROVE, stockIn.getNo());
            }
        });

        // 2. 遍历删除，并记录操作日志
        stockIns.forEach(stockIn -> {
            // 2.1 删除入库单
            stockInMapper.deleteById(stockIn.getId());
            // 2.2 删除入库单项
            stockInItemMapper.deleteByInId(stockIn.getId());
        });
    }

    private ErpStockInDO validateStockInExists(Long id) {
        ErpStockInDO stockIn = stockInMapper.selectById(id);
        if (stockIn == null) {
            throw exception(STOCK_IN_NOT_EXISTS);
        }
        return stockIn;
    }

    /*        二维码新增校验
        a)判断需要扫描数与实际扫描数是否一致
        b)判断是否扫描的有重复二维码
        c)判断二维码是否已经存在于数据库
        d)判断二维码命名是否规范
        */
    private void validateCreateItemsQrInExists(ErpStockInSaveReqVO updateReqVO) {

        //a)判断需要扫描数与实际扫描数是否一致
        List<ErpStockInSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpStockInSaveReqVO.Item item : items) {
            //判断当前item是否一物一码
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(ITEMS_QR_INCONSISTEN_QUANTITY);
            } else if (item.getIfQr() == 0) {
                String[] qrSplit = item.getQrcodes().split("\\n");
                List<String> list = Arrays.stream(qrSplit).toList();
                qrStrList.addAll(list);
            }
        }
        if (qrStrList.isEmpty()){
            return;
        }
        //b)判断是否扫描的有重复二维码
        int size = qrStrList.size();
        Set<String> set = new HashSet<>(qrStrList);
        if(size!=set.size()){
            throw exception(ITEMS_QR_REPEAT);
        }
        //根据字典查询，判断二维码是否规范
        dictDataService.validateQrcodes(qrStrList);

        // c)判断二维码是否已经存在于数据库

        LambdaQueryWrapper<ErpStockInItemsQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
        doLambdaQueryWrapper.in(ErpStockInItemsQrDO::getQr,qrStrList);
        List<ErpStockInItemsQrDO> erpSaleOutItemsQrDOS = stockInItemsQrMapper.selectList(doLambdaQueryWrapper);

        //查询数据库有无此二维码
        if(CollUtil.isNotEmpty(erpSaleOutItemsQrDOS)) {
            throw exception(ITEMS_QR_EXISTS);
        }
    }

    private void validateUpdateItemsQrInExists(ErpStockInSaveReqVO updateReqVO) {

        //a)判断需要扫描数与实际扫描数是否一致
        List<ErpStockInSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpStockInSaveReqVO.Item item : items) {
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
        LambdaQueryWrapper<ErpStockInItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemsQrDOLambdaQueryWrapper.eq(ErpStockInItemsQrDO::getInId, updateReqVO.getId());
        List<ErpStockInItemsQrDO> erpStockInItemsQrDOS = stockInItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
        List<String> qrList = erpStockInItemsQrDOS.stream()
                .map(ErpStockInItemsQrDO::getQr)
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
            LambdaQueryWrapper<ErpStockInItemsQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpStockInItemsQrDO.class).in(ErpStockInItemsQrDO::getQr, result);
            List<ErpStockInItemsQrDO> erpPurchaseReturnItemsQrDOS = stockInItemsQrMapper.selectList(lambdaQueryWrapper);
            if (CollUtil.isNotEmpty(erpPurchaseReturnItemsQrDOS)) {
                throw exception(ITEMS_QR_EXISTS);
            }
        }

    }

    @Override
    public ErpStockInDO getStockIn(Long id) {
        return stockInMapper.selectById(id);
    }

    @Override
    public PageResult<ErpStockInDO> getStockInPage(ErpStockInPageReqVO pageReqVO) {
        return stockInMapper.selectPage(pageReqVO);
    }

    // ==================== 入库项 ====================

    @Override
    public List<ErpStockInItemDO> getStockInItemListByInId(Long inId) {
        return stockInItemMapper.selectListByInId(inId);
    }

    @Override
    public List<ErpStockInItemDO> getStockInItemListByInIds(Collection<Long> inIds) {
        if (CollUtil.isEmpty(inIds)) {
            return Collections.emptyList();
        }
        return stockInItemMapper.selectListByInIds(inIds);
    }
    // ==================== 销售出库二维码 ====================
    private void deleteOrInsertqr(ErpStockInSaveReqVO updateReqVO){
        List<String> insertQrList = new ArrayList<>();
        List<String> deleteQrList = new ArrayList<>();
        List<ErpStockInItemsQrDO> insertErpSaleReturnItemsQrDOList = new ArrayList<>();

        for (ErpStockInSaveReqVO.Item item : updateReqVO.getItems()) {
            if (item.getInsertQrList() !=null &&!item.getInsertQrList().isEmpty()){//新增qr
                insertQrList.addAll(item.getInsertQrList());
                for (String qr : item.getInsertQrList()) {
                    ErpStockInItemsQrDO erpStockInItemsQrDO = BeanUtil.toBean(item, ErpStockInItemsQrDO.class);
                    erpStockInItemsQrDO.setInId(updateReqVO.getId());
                    erpStockInItemsQrDO.setQr(qr);
                    erpStockInItemsQrDO.setOrderInItemId(item.getId());
//                    erpStockInItemsQrDO.setCount(BigDecimal.ONE);
//                    erpStockInItemsQrDO.setTotalPrice(erpStockInItemsQrDO.getProductPrice());
//                    if (item.getTaxPrice() == null || item.getCount() == null || item.getCount().compareTo(BigDecimal.ZERO) == 0) {
//                        erpStockInItemsQrDO.setTaxPrice(BigDecimal.ZERO);
//                    }else {
//                        erpStockInItemsQrDO.setTaxPercent(item.getTaxPrice().divide(item.getCount(), 5, RoundingMode.HALF_UP));
//                    }
                    erpStockInItemsQrDO.setId(null);
                    insertErpSaleReturnItemsQrDOList.add(erpStockInItemsQrDO);
                }
            }
            if (item.getInsertQrList() !=null && !item.getDeleteQrList().isEmpty()){//删除qr
                deleteQrList.addAll(item.getDeleteQrList());

            }
        }


        if (!insertQrList.isEmpty()) {//新增操作
            LambdaQueryWrapper<ErpStockInItemsQrDO> erpStockInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpStockInItemsQrDOLambdaQueryWrapper.in(ErpStockInItemsQrDO::getQr, insertErpSaleReturnItemsQrDOList);

            List<ErpStockInItemsQrDO> erpSaleReturnItemsQrDOList = stockInItemsQrMapper.selectList(erpStockInItemsQrDOLambdaQueryWrapper);
            if (erpSaleReturnItemsQrDOList.isEmpty()) {
                stockInItemsQrMapper.insertBatch(insertErpSaleReturnItemsQrDOList);
            }
            else {
                throw exception(ITEMS_QR_EXISTS);
            }
        }

        if (!deleteQrList.isEmpty()){//删除操作
            LambdaQueryWrapper<ErpStockInItemsQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
            doLambdaQueryWrapper.in(ErpStockInItemsQrDO::getQr,deleteQrList);
            List<ErpStockInItemsQrDO> erpStockInItemsQrDOS = stockInItemsQrMapper.selectList(doLambdaQueryWrapper);

            if (!erpStockInItemsQrDOS.isEmpty() ){
                Set<Long> deleteIds = erpStockInItemsQrDOS.stream().map(ErpStockInItemsQrDO::getId).collect(Collectors.toSet());
                stockInItemsQrMapper.deleteByIds(deleteIds);
            }

        }

    }

}