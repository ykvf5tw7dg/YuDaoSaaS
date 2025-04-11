package cn.iocoder.yudao.module.erp.service.stock;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.number.MoneyUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move.ErpStockMovePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move.ErpStockMoveSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;

import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockMoveDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockMoveItemDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockMoveItemQrDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockQrDO;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockMoveItemMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockMoveItemQrMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockMoveMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockQrMapper;
import cn.iocoder.yudao.module.erp.dal.redis.no.ErpNoRedisDAO;
import cn.iocoder.yudao.module.erp.enums.ErpAuditStatus;
import cn.iocoder.yudao.module.erp.enums.stock.ErpStockRecordBizTypeEnum;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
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
import java.util.stream.Stream;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.*;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

// TODO 芋艿：记录操作日志

/**
 * ERP 库存调拨单 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ErpStockMoveServiceImpl implements ErpStockMoveService {

    @Resource
    private ErpStockMoveMapper stockMoveMapper;
    @Resource
    private ErpStockMoveItemMapper stockMoveItemMapper;
    @Resource
    private ErpStockMoveItemQrMapper stockMoveItemQrMapper;

    @Resource
    private ErpNoRedisDAO noRedisDAO;

    @Resource
    private ErpProductService productService;
    @Resource
    private ErpWarehouseService warehouseService;
    @Resource
    private ErpStockRecordService stockRecordService;
    @Resource
    DictDataService dictDataService;
    @Resource
    private ErpStockQrMapper stockQrMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createStockMove(ErpStockMoveSaveReqVO createReqVO) {
        // 1.1 校验出库项的有效性
        List<ErpStockMoveItemDO> stockMoveItems = validateStockMoveItems(createReqVO.getItems());
        // 1.2 生成调拨单号，并校验唯一性
        String no = noRedisDAO.generate(ErpNoRedisDAO.STOCK_MOVE_NO_PREFIX);
        if (stockMoveMapper.selectByNo(no) != null) {
            throw exception(STOCK_MOVE_NO_EXISTS);
        }
        //1.6二维码相关校验
        validateCreateItemsQrInExists(createReqVO);

        // 2.1 插入出库单
        ErpStockMoveDO stockMove = BeanUtils.toBean(createReqVO, ErpStockMoveDO.class, in -> in
                .setNo(no).setStatus(ErpAuditStatus.PROCESS.getStatus())
                .setTotalCount(getSumValue(stockMoveItems, ErpStockMoveItemDO::getCount, BigDecimal::add))
                .setTotalPrice(getSumValue(stockMoveItems, ErpStockMoveItemDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO)));
        stockMoveMapper.insert(stockMove);
        // 2.2 插入出库单项
        stockMoveItems.forEach(o -> o.setMoveId(stockMove.getId()));
        stockMoveItemMapper.insertBatch(stockMoveItems);

        //2.3 插入二维码
        List<ErpStockMoveItemQrDO> qrList = new ArrayList<>();
        for (int i = 0; i < stockMoveItems.size(); i++) {
            //判断当前item是否一物一码
            ErpStockMoveSaveReqVO.Item item = createReqVO.getItems().get(i);
            if (item.getIfQr() == 0) {
                String[] qrs = item.getQrcodes().split("\\n");
                // 2.3.1 构建入库项二维码
                for (String qr : qrs) {
                    ErpStockMoveItemQrDO ErpStockMoveItemQrDO = BeanUtil.toBean(stockMoveItems.get(i), ErpStockMoveItemQrDO.class);
                    ErpStockMoveItemQrDO.setMoveId(stockMove.getId());
                    ErpStockMoveItemQrDO.setQr(qr);
                    ErpStockMoveItemQrDO.setMoveItemId(stockMoveItems.get(i).getId());
                    ErpStockMoveItemQrDO.setId(null);
                    qrList.add(ErpStockMoveItemQrDO);
                }
            }
        }

        stockMoveItemQrMapper.insertBatch(qrList);
        
        return stockMove.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStockMove(ErpStockMoveSaveReqVO updateReqVO) {
        // 1.1 校验存在
        ErpStockMoveDO stockMove = validateStockMoveExists(updateReqVO.getId());
        if (ErpAuditStatus.APPROVE.getStatus().equals(stockMove.getStatus())) {
            throw exception(STOCK_MOVE_UPDATE_FAIL_APPROVE, stockMove.getNo());
        }
        // 1.2 校验出库项的有效性
        List<ErpStockMoveItemDO> stockMoveItems = validateStockMoveItems(updateReqVO.getItems());
        //1.6二维码校验
        validateUpdateItemsQrInExists(updateReqVO);
        // 2.1 更新出库单
        ErpStockMoveDO updateObj = BeanUtils.toBean(updateReqVO, ErpStockMoveDO.class, in -> in
                .setTotalCount(getSumValue(stockMoveItems, ErpStockMoveItemDO::getCount, BigDecimal::add))
                .setTotalPrice(getSumValue(stockMoveItems, ErpStockMoveItemDO::getTotalPrice, BigDecimal::add)));
        stockMoveMapper.updateById(updateObj);
        // 2.2 更新出库单项
        updateStockMoveItemList(updateReqVO.getId(), stockMoveItems);
        //3.1 退货二维码删除或增加
        deleteOrInsertqr(updateReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStockMoveStatus(Long id, Integer status) {
        boolean approve = ErpAuditStatus.APPROVE.getStatus().equals(status);
        // 1.1 校验存在
        ErpStockMoveDO stockMove = validateStockMoveExists(id);
        // 1.2 校验状态
        if (stockMove.getStatus().equals(status)) {
            throw exception(approve ? STOCK_MOVE_APPROVE_FAIL : STOCK_MOVE_PROCESS_FAIL);
        }

        // 2. 更新状态
        int updateCount = stockMoveMapper.updateByIdAndStatus(id, stockMove.getStatus(),
                new ErpStockMoveDO().setStatus(status));
        if (updateCount == 0) {
            throw exception(approve ? STOCK_MOVE_APPROVE_FAIL : STOCK_MOVE_PROCESS_FAIL);
        }

        // 3. 变更库存
        List<ErpStockMoveItemDO> stockMoveItems = stockMoveItemMapper.selectListByMoveId(id);
        Integer fromBizType = approve ? ErpStockRecordBizTypeEnum.MOVE_OUT.getType()
                : ErpStockRecordBizTypeEnum.MOVE_OUT_CANCEL.getType();
        Integer toBizType = approve ? ErpStockRecordBizTypeEnum.MOVE_IN.getType()
                : ErpStockRecordBizTypeEnum.MOVE_IN_CANCEL.getType();
        stockMoveItems.forEach(stockMoveItem -> {
            BigDecimal fromCount = approve ? stockMoveItem.getCount().negate() : stockMoveItem.getCount();
            BigDecimal toCount = approve ? stockMoveItem.getCount() : stockMoveItem.getCount().negate();
            stockRecordService.createStockRecord(new ErpStockRecordCreateReqBO(
                    stockMoveItem.getProductId(), stockMoveItem.getFromWarehouseId(),stockMoveItem.getFromWarehouseId(), fromCount,
                    fromBizType, stockMoveItem.getMoveId(), stockMoveItem.getId(), stockMove.getNo()));
            stockRecordService.createStockRecord(new ErpStockRecordCreateReqBO(
                    stockMoveItem.getProductId(), stockMoveItem.getToWarehouseId(),stockMoveItem.getToWarehouseId(), toCount,
                    toBizType, stockMoveItem.getMoveId(), stockMoveItem.getId(), stockMove.getNo()));
        });
    }

    private List<ErpStockMoveItemDO> validateStockMoveItems(List<ErpStockMoveSaveReqVO.Item> list) {
        // 1.1 校验产品存在
        List<ErpProductDO> productList = productService.validProductList(
                convertSet(list, ErpStockMoveSaveReqVO.Item::getProductId));
        Map<Long, ErpProductDO> productMap = convertMap(productList, ErpProductDO::getId);
        // 1.2 校验仓库存在
        warehouseService.validWarehouseList(convertSetByFlatMap(list,
                item -> Stream.of(item.getFromWarehouseId(),  item.getToWarehouseId())));
        // 2. 转化为 ErpStockMoveItemDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, ErpStockMoveItemDO.class, item -> item
                .setProductUnitId(productMap.get(item.getProductId()).getUnitId())
                .setTotalPrice(MoneyUtils.priceMultiply(item.getProductPrice(), item.getCount()))));
    }

    private void updateStockMoveItemList(Long id, List<ErpStockMoveItemDO> newList) {
        // 第一步，对比新老数据，获得添加、修改、删除的列表
        List<ErpStockMoveItemDO> oldList = stockMoveItemMapper.selectListByMoveId(id);
        List<List<ErpStockMoveItemDO>> diffList = diffList(oldList, newList, // id 不同，就认为是不同的记录
                (oldVal, newVal) -> oldVal.getId().equals(newVal.getId()));

        // 第二步，批量添加、修改、删除
        if (CollUtil.isNotEmpty(diffList.get(0))) {
            diffList.get(0).forEach(o -> o.setMoveId(id));
            stockMoveItemMapper.insertBatch(diffList.get(0));
        }
        if (CollUtil.isNotEmpty(diffList.get(1))) {
            stockMoveItemMapper.updateBatch(diffList.get(1));
            //同步销售出库qr表
            Set<Long> itemsId = diffList.get(1).stream().map(ErpStockMoveItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpStockMoveItemQrDO> ErpStockMoveItemQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            ErpStockMoveItemQrDOLambdaQueryWrapper.in(ErpStockMoveItemQrDO::getMoveItemId,itemsId);
            List<ErpStockMoveItemQrDO> oldErpStockMoveItemQrDOS = stockMoveItemQrMapper.selectList(ErpStockMoveItemQrDOLambdaQueryWrapper);
            if (!oldErpStockMoveItemQrDOS.isEmpty()){
                HashMap<Long,ErpStockMoveItemDO> ErpStockMoveItemQrDOHashMap = new HashMap<>();//利用HashMap索引更快
                List<ErpStockMoveItemQrDO> updateErpStockMoveItemQrDO =new ArrayList<>();
                for (ErpStockMoveItemDO erpStockMoveItemDO : diffList.get(1)) {
                    ErpStockMoveItemQrDOHashMap.put(erpStockMoveItemDO.getId(),erpStockMoveItemDO);
                }

                for (ErpStockMoveItemQrDO newErpStockMoveItemQrDO : oldErpStockMoveItemQrDOS) {//比对同步qr表
                    if (ErpStockMoveItemQrDOHashMap.containsKey(newErpStockMoveItemQrDO.getMoveItemId())){

                        //价格，货位方面变动
                        ErpStockMoveItemDO erpStockMoveItemDO = ErpStockMoveItemQrDOHashMap.get(newErpStockMoveItemQrDO.getMoveItemId());
                        newErpStockMoveItemQrDO.setFromWarehouseId(erpStockMoveItemDO.getFromWarehouseId());
                        newErpStockMoveItemQrDO.setFromWarehouseLocationId(erpStockMoveItemDO.getFromWarehouseLocationId());
                        newErpStockMoveItemQrDO.setToWarehouseId(erpStockMoveItemDO.getToWarehouseId());
                        newErpStockMoveItemQrDO.setToWarehouseLocationId(erpStockMoveItemDO.getToWarehouseLocationId());
                        newErpStockMoveItemQrDO.setProductPrice(erpStockMoveItemDO.getProductPrice());
                        newErpStockMoveItemQrDO.setTotalPrice(erpStockMoveItemDO.getProductPrice());//二维码总价对应单价
                        updateErpStockMoveItemQrDO.add(newErpStockMoveItemQrDO);
                    }
                }
                stockMoveItemQrMapper.updateBatch(updateErpStockMoveItemQrDO);

            }
        }
        if (CollUtil.isNotEmpty(diffList.get(2))) {
            stockMoveItemMapper.deleteBatchIds(convertList(diffList.get(2), ErpStockMoveItemDO::getId));
            //同步删除，qr表
            Set<Long> itemsId = diffList.get(2).stream().map(ErpStockMoveItemDO::getId).collect(Collectors.toSet());
            LambdaQueryWrapper<ErpStockMoveItemQrDO> ErpStockMoveItemQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            ErpStockMoveItemQrDOLambdaQueryWrapper.in(ErpStockMoveItemQrDO::getMoveItemId,itemsId);
            List<ErpStockMoveItemQrDO> oldErpStockMoveItemQrDOS = stockMoveItemQrMapper.selectList(ErpStockMoveItemQrDOLambdaQueryWrapper);
            if (!oldErpStockMoveItemQrDOS.isEmpty()){
                stockMoveItemQrMapper.deleteByIds(oldErpStockMoveItemQrDOS);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteStockMove(List<Long> ids) {
        // 1. 校验不处于已审批
        List<ErpStockMoveDO> stockMoves = stockMoveMapper.selectBatchIds(ids);
        if (CollUtil.isEmpty(stockMoves)) {
            return;
        }
        stockMoves.forEach(stockMove -> {
            if (ErpAuditStatus.APPROVE.getStatus().equals(stockMove.getStatus())) {
                throw exception(STOCK_MOVE_DELETE_FAIL_APPROVE, stockMove.getNo());
            }
        });

        // 2. 遍历删除，并记录操作日志
        stockMoves.forEach(stockMove -> {
            // 2.1 删除出库单
            stockMoveMapper.deleteById(stockMove.getId());
            // 2.2 删除出库单项
            stockMoveItemMapper.deleteByMoveId(stockMove.getId());
        });
    }

    private ErpStockMoveDO validateStockMoveExists(Long id) {
        ErpStockMoveDO stockMove = stockMoveMapper.selectById(id);
        if (stockMove == null) {
            throw exception(STOCK_MOVE_NOT_EXISTS);
        }
        return stockMove;
    }

    /*            新增二维码校验
        a)判断需要扫描数与实际扫描数是否一致
        b)判断是否扫描的有重复二维码
        判断二维码规范
        c)判断二维码是否已经存在于数据库
        d)判断二维码是否来自于库存表
        */
    private void validateCreateItemsQrInExists(ErpStockMoveSaveReqVO updateReqVO) {

        //a)判断需要扫描数与实际扫描数是否一致
        List<ErpStockMoveSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpStockMoveSaveReqVO.Item item : items) {
            //判断当前item是否一物一码
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(STOCK_MOVE_ITEMS_QR_INCONSISTEN_QUANTITY);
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
            throw exception(STOCK_MOVE_ITEMS_QR_REPEAT);
        }
        //根据字典查询，判断二维码是否规范
        if (qrStrList.isEmpty()){
            return;
        }
        dictDataService.validateQrcodes(qrStrList);

        // c)判断二维码是否已经存在于数据库

        LambdaQueryWrapper<ErpStockMoveItemQrDO> ErpStockMoveItemQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        ErpStockMoveItemQrDOLambdaQueryWrapper.in(ErpStockMoveItemQrDO::getQr,qrStrList);
        List<ErpStockMoveItemQrDO> ErpStockMoveItemQrDOS = stockMoveItemQrMapper.selectList(ErpStockMoveItemQrDOLambdaQueryWrapper);

        //查询数据库有无此二维码
        if(CollUtil.isNotEmpty(ErpStockMoveItemQrDOS)) {
            throw exception(STOCK_MOVE_ITEMS_QR_EXISTS);
        }
        //d）判断二维码是否来自于库存表
        LambdaQueryWrapper<ErpStockQrDO> stockQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        stockQrDOLambdaQueryWrapper.in(ErpStockQrDO::getQr,qrStrList);
        List<ErpStockQrDO> erpStockQrDOS = stockQrMapper.selectList(stockQrDOLambdaQueryWrapper);
        if(erpStockQrDOS==null || erpStockQrDOS.size()!=qrStrList.size()){
            throw exception(STOCK_ITEMS_QR_NOT_EXISTS);
        }

    }

    private void validateUpdateItemsQrInExists(ErpStockMoveSaveReqVO updateReqVO) {

        //a)判断需要扫描数与实际扫描数是否一致
        List<ErpStockMoveSaveReqVO.Item> items = updateReqVO.getItems();
        List<String> qrStrList = new ArrayList<>();
        for (ErpStockMoveSaveReqVO.Item item : items) {
            //判断当前item是否一物一码
            if (item.getIfQr() == 0 && (double) item.getQrcodes().split("\\n").length != item.getCount().doubleValue()) {
                throw exception(STOCK_MOVE_ITEMS_QR_INCONSISTEN_QUANTITY);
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
            throw exception(STOCK_MOVE_ITEMS_QR_REPEAT);
        }
        //根据字典查询，判断二维码是否规范
        if (qrStrList.isEmpty()){
            return;
        }
        dictDataService.validateQrcodes(qrStrList);

//         1.5.3 检验二维码是否已经存在数据库里
//
//        1.5.3.1查询库中设备二维码
        LambdaQueryWrapper<ErpStockMoveItemQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemsQrDOLambdaQueryWrapper.eq(ErpStockMoveItemQrDO::getMoveId, updateReqVO.getId());
        List<ErpStockMoveItemQrDO> ErpStockMoveItemQrDOS = stockMoveItemQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
        List<String> qrList = ErpStockMoveItemQrDOS.stream()
                .map(ErpStockMoveItemQrDO::getQr)
                .toList();

        Set<String> set2 = new HashSet<>(qrList);
        List<String> result = new ArrayList<>();
        // 找出 传递参数 中不在根据 id 获取数据库 里的元素
        for (String str : qrStrList) {
            if (!set2.contains(str)) {
                result.add(str);//修改后不在库存的
            }
        }
        //查询数据库有无此二维码
        if (CollUtil.isNotEmpty(result)) {
            LambdaQueryWrapper<ErpStockMoveItemQrDO> lambdaQueryWrapper = Wrappers.lambdaQuery(ErpStockMoveItemQrDO.class).in(ErpStockMoveItemQrDO::getQr, result);
            List<ErpStockMoveItemQrDO> erpPurchaseReturnItemsQrDOS = stockMoveItemQrMapper.selectList(lambdaQueryWrapper);
            if (CollUtil.isNotEmpty(erpPurchaseReturnItemsQrDOS)) {
                throw exception(STOCK_MOVE_ITEMS_QR_EXISTS);
            }
        }

    }

    @Override
    public ErpStockMoveDO getStockMove(Long id) {
        return stockMoveMapper.selectById(id);
    }

    @Override
    public PageResult<ErpStockMoveDO> getStockMovePage(ErpStockMovePageReqVO pageReqVO) {
        return stockMoveMapper.selectPage(pageReqVO);
    }

    // ==================== 出库项 ====================

    @Override
    public List<ErpStockMoveItemDO> getStockMoveItemListByMoveId(Long moveId) {
        return stockMoveItemMapper.selectListByMoveId(moveId);
    }

    @Override
    public List<ErpStockMoveItemDO> getStockMoveItemListByMoveIds(Collection<Long> moveIds) {
        if (CollUtil.isEmpty(moveIds)) {
            return Collections.emptyList();
        }
        return stockMoveItemMapper.selectListByMoveIds(moveIds);
    }

    // ==================== 二维码 ====================
    private void deleteOrInsertqr(ErpStockMoveSaveReqVO updateReqVO){
        List<String> insertQrList = new ArrayList<>();
        List<String> deleteQrList = new ArrayList<>();
        List<ErpStockMoveItemQrDO> insertErpStockMoveItemQrDOList = new ArrayList<>();

        for (ErpStockMoveSaveReqVO.Item item : updateReqVO.getItems()) {
            if (item.getInsertQrList() !=null &&!item.getInsertQrList().isEmpty()){//新增qr
                insertQrList.addAll(item.getInsertQrList());
                for (String qr : item.getInsertQrList()) {
                    ErpStockMoveItemQrDO ErpStockMoveItemQrDO = BeanUtil.toBean(item, ErpStockMoveItemQrDO.class);
                    ErpStockMoveItemQrDO.setMoveId(updateReqVO.getId());
                    ErpStockMoveItemQrDO.setQr(qr);
                    ErpStockMoveItemQrDO.setMoveItemId(item.getId());
                    ErpStockMoveItemQrDO.setCount(BigDecimal.ONE);
                    ErpStockMoveItemQrDO.setTotalPrice(ErpStockMoveItemQrDO.getProductPrice());
                    ErpStockMoveItemQrDO.setId(null);
                    insertErpStockMoveItemQrDOList.add(ErpStockMoveItemQrDO);
                }
            }
            if (item.getInsertQrList() !=null && !item.getDeleteQrList().isEmpty()){//删除qr
                deleteQrList.addAll(item.getDeleteQrList());

            }
        }


        if (!insertQrList.isEmpty()) {//新增操作
            LambdaQueryWrapper<ErpStockMoveItemQrDO> ErpStockMoveItemQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            ErpStockMoveItemQrDOLambdaQueryWrapper.in(ErpStockMoveItemQrDO::getQr, insertErpStockMoveItemQrDOList);

            List<ErpStockMoveItemQrDO> ErpStockMoveItemQrDOList = stockMoveItemQrMapper.selectList(ErpStockMoveItemQrDOLambdaQueryWrapper);
            if (ErpStockMoveItemQrDOList.isEmpty()) {
                stockMoveItemQrMapper.insertBatch(insertErpStockMoveItemQrDOList);
            }
            else {
                throw exception(STOCK_MOVE_ITEMS_QR_EXISTS);
            }
        }

        if (!deleteQrList.isEmpty()){//删除操作
            LambdaQueryWrapper<ErpStockMoveItemQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
            doLambdaQueryWrapper.in(ErpStockMoveItemQrDO::getQr,deleteQrList);
            List<ErpStockMoveItemQrDO> ErpStockMoveItemQrDOList = stockMoveItemQrMapper.selectList(doLambdaQueryWrapper);

            if (!ErpStockMoveItemQrDOList.isEmpty()){
                Set<Long> deleteIds = ErpStockMoveItemQrDOList.stream().map(ErpStockMoveItemQrDO::getId).collect(Collectors.toSet());
                stockMoveItemQrMapper.deleteByIds(deleteIds);
            }

        }

    }

}