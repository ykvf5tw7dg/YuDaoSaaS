package cn.iocoder.yudao.module.erp.service.stock;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockQrDO;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockQrMapper;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.STOCK_COUNT_NEGATIVE;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.STOCK_COUNT_NEGATIVE2;

/**
 * ERP 产品库存 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class ErpStockServiceImpl implements ErpStockService {

    /**
     * 允许库存为负数
     *
     * TODO 芋艿：后续做成 db 配置
     */
    private static final Boolean NEGATIVE_STOCK_COUNT_ENABLE = false;

    @Resource
    private ErpProductService productService;
    @Resource
    private ErpWarehouseService warehouseService;

    @Resource
    private ErpStockMapper stockMapper;

    @Resource
    private ErpStockQrMapper stockQrMapper;

    @Override
    public ErpStockDO getStock(Long id) {
        return stockMapper.selectById(id);
    }

    @Override
    public ErpStockDO getStock(Long productId, Long warehouseId) {
        //产品+仓库返回 总数量
        LambdaQueryWrapper<ErpStockDO> erpStockDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpStockDOLambdaQueryWrapper.eq(ErpStockDO::getWarehouseId,warehouseId);
        erpStockDOLambdaQueryWrapper.eq(ErpStockDO::getProductId,productId);
        List<ErpStockDO> erpStockDOS = stockMapper.selectList(erpStockDOLambdaQueryWrapper);
        if (erpStockDOS.isEmpty()){
            return null;
        }

        BigDecimal totalCount = erpStockDOS.stream()
                .map(ErpStockDO::getCount)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        ErpStockDO erpStockDO = erpStockDOS.get(0);//货位号暂时定位第一个数据
        erpStockDO.setCount(totalCount);
        return erpStockDO;
    }


    @Override
    public ErpStockDO getStock(Long productId, Long warehouseId, Long warehouseLocationId) {
        //产品+仓库+货位 返回 总数量
        LambdaQueryWrapper<ErpStockDO> erpStockDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpStockDOLambdaQueryWrapper.eq(ErpStockDO::getWarehouseId,warehouseId);
        erpStockDOLambdaQueryWrapper.eq(ErpStockDO::getProductId,productId);
        erpStockDOLambdaQueryWrapper.eq(ErpStockDO::getWarehouseLocationId,warehouseLocationId);
        List<ErpStockDO> erpStockDOS = stockMapper.selectList(erpStockDOLambdaQueryWrapper);
        if (erpStockDOS.isEmpty()){
            return null;
        }

        BigDecimal totalCount = erpStockDOS.stream()
                .map(ErpStockDO::getCount)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        ErpStockDO erpStockDO = erpStockDOS.get(0);
        erpStockDO.setCount(totalCount);
        return erpStockDO;

    }


    @Override
    public BigDecimal getStockCount(Long productId) {
        BigDecimal count = stockMapper.selectSumByProductId(productId);
        return count != null ? count : BigDecimal.ZERO;
    }

    @Override
    public PageResult<ErpStockDO> getStockPage(ErpStockPageReqVO pageReqVO) {
        return stockMapper.selectPage(pageReqVO);
    }

    @Override
    public BigDecimal updateStockCountIncrement(Long productId, Long warehouseId, Long warehouseLocationId, BigDecimal count, List<String> qrs) {
        // 1.1 查询当前库存
        ErpStockDO stock = stockMapper.selectByProductIdAndWarehouseId(productId, warehouseId,warehouseLocationId);
        if (stock == null) {
            stock = new ErpStockDO().setProductId(productId).setWarehouseId(warehouseId).setWarehouseLocationId(warehouseLocationId).setCount(BigDecimal.ZERO);
            stockMapper.insert(stock);
        }
        // 1.2 校验库存是否充足
        if (!NEGATIVE_STOCK_COUNT_ENABLE && stock.getCount().add(count).compareTo(BigDecimal.ZERO) < 0) {
            throw exception(STOCK_COUNT_NEGATIVE, productService.getProduct(productId).getName(),
                    warehouseService.getWarehouse(warehouseId).getName(), stock.getCount(), count);
        }

        // 2. 库存变更
        int updateCount = stockMapper.updateCountIncrement(stock.getId(), count, NEGATIVE_STOCK_COUNT_ENABLE);
        if (updateCount == 0) {
            // 此时不好去查询最新库存，所以直接抛出该提示，不提供具体库存数字
            throw exception(STOCK_COUNT_NEGATIVE2, productService.getProduct(productId).getName(),
                    warehouseService.getWarehouse(warehouseId).getName());
        }

        // 2.1记录库存二维码
        if(CollUtil.isNotEmpty(qrs) && count.compareTo(BigDecimal.ZERO)>0){
            final ErpStockDO finalStock = stock;
            List<ErpStockQrDO> erpStockQrDOS = qrs.stream().map(qr -> {
                ErpStockQrDO bean = BeanUtil.toBean(finalStock, ErpStockQrDO.class);
                bean.setQr(qr);
                bean.setStockId(finalStock.getId());
                bean.setId(null);
                return bean;
            }).toList();
            stockQrMapper.insertBatch(erpStockQrDOS);
        }else if(CollUtil.isNotEmpty(qrs) && count.compareTo(BigDecimal.ZERO)<0){
            LambdaQueryWrapper<ErpStockQrDO> erpStockQrDOLambdaQueryWrapper = Wrappers.lambdaQuery(ErpStockQrDO.class);
            erpStockQrDOLambdaQueryWrapper.in(ErpStockQrDO::getQr, qrs);
            stockQrMapper.delete(erpStockQrDOLambdaQueryWrapper);
        }

        // 3. 返回最新库存
        return stock.getCount().add(count);
    }

}