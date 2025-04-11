package cn.iocoder.yudao.module.erp.service.stock;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockItemQrByProductIdRespVo;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockQrSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockOutItemsQrDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpWarehouseDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.warehouse.WarehouseLocationDO;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockQrMapper;

import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 产品库存二维码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpStockQrServiceImpl implements ErpStockQrService {

    @Resource
    private ErpStockQrMapper stockQrMapper;
    @Resource
    private ErpProductService erpProductService;
    @Resource
    private ErpWarehouseService warehouseService;

    @Override
    public Long createStockQr(ErpStockQrSaveReqVO createReqVO) {
        // 插入
        ErpStockQrDO stockQr = BeanUtils.toBean(createReqVO, ErpStockQrDO.class);
        stockQrMapper.insert(stockQr);
        // 返回
        return stockQr.getId();
    }

    @Override
    public void updateStockQr(ErpStockQrSaveReqVO updateReqVO) {
        // 校验存在
        validateStockQrExists(updateReqVO.getId());
        // 更新
        ErpStockQrDO updateObj = BeanUtils.toBean(updateReqVO, ErpStockQrDO.class);
        stockQrMapper.updateById(updateObj);
    }

    @Override
    public void deleteStockQr(Long id) {
        // 校验存在
        validateStockQrExists(id);
        // 删除
        stockQrMapper.deleteById(id);
    }

    private void validateStockQrExists(Long id) {
        if (stockQrMapper.selectById(id) == null) {
            throw exception(STOCK_QR_NOT_EXISTS);
        }
    }

    @Override
    public ErpStockQrDO getStockQr(Long id) {
        return stockQrMapper.selectById(id);
    }

    @Override
    public PageResult<ErpStockQrDO> getStockQrPage(ErpStockQrPageReqVO pageReqVO) {
        return stockQrMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ErpStockOutItemsQrRespVO> getStockInItemsQrByItemsId(ErpStockItemQrByProductIdRespVo vo) {
        LambdaQueryWrapper<ErpStockQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
        doLambdaQueryWrapper.eq(ErpStockQrDO::getProductId, vo.getProductId());
        doLambdaQueryWrapper.eq(ErpStockQrDO::getWarehouseId,vo.getWarehouseId());
        doLambdaQueryWrapper.eq(ErpStockQrDO::getWarehouseLocationId,vo.getWarehouseLocationId());
        List<ErpStockQrDO> erpStockQrDOS = stockQrMapper.selectList(doLambdaQueryWrapper);
        if (!erpStockQrDOS.isEmpty()){
            List<ErpStockOutItemsQrRespVO> erpStockOutItemsQrDOS = new ArrayList<>();
            Set<Long> productIdList = erpStockQrDOS.stream().map(ErpStockQrDO::getProductId).collect(Collectors.toSet());
            List<ErpProductRespVO> productVOList = erpProductService.getProductVOList(productIdList);
            if (productVOList.isEmpty()){
                throw exception(PRODUCT_NOT_EXISTS);
            }
            Map<Long, ErpWarehouseDO> warehouseMap = warehouseService.getWarehouseMap(
                    convertSet(erpStockQrDOS, ErpStockQrDO::getWarehouseId));
            Map<Long, WarehouseLocationDO> warehouseLocationMap = warehouseService.getWarehouseLocationMap(erpStockQrDOS.stream().map(ErpStockQrDO::getWarehouseLocationId).toList());

            HashMap<Long,ErpProductRespVO> erpProductRespVOHashMap = new HashMap<>();
            for (ErpProductRespVO erpProductRespVO : productVOList) {
                erpProductRespVOHashMap.put(erpProductRespVO.getId(),erpProductRespVO);
            }

            for (ErpStockQrDO erpStockQrDO : erpStockQrDOS) {
                ErpStockOutItemsQrRespVO erpStockOutItemsQrRespVO = BeanUtils.toBean(erpStockQrDO, ErpStockOutItemsQrRespVO.class);
                if (erpProductRespVOHashMap.containsKey(erpStockOutItemsQrRespVO.getProductId())){
                    erpStockOutItemsQrRespVO.setProductName(erpProductRespVOHashMap.get(erpStockOutItemsQrRespVO.getProductId()).getName());
                    erpStockOutItemsQrRespVO.setProductUnitName(erpProductRespVOHashMap.get(erpStockOutItemsQrRespVO.getProductId()).getUnitName());
                    erpStockOutItemsQrRespVO.setWarehouseName(warehouseMap.get(erpStockOutItemsQrRespVO.getWarehouseId()).getName());
                    erpStockOutItemsQrRespVO.setWarehouseLocationName(warehouseLocationMap.get(erpStockOutItemsQrRespVO.getWarehouseLocationId()).getName());
                }
                erpStockOutItemsQrDOS.add(erpStockOutItemsQrRespVO);
            }
            return erpStockOutItemsQrDOS;

        }else {
            return null;
        }
    }


}