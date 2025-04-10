package cn.iocoder.yudao.module.erp.service.purchase;

import cn.hutool.core.bean.BeanUtil;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.totalvo.EepPurchaseInitmesByqrReturnVo;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.totalvo.ErpPurchaseInitmesByqrVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrCheckQrReqVo;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseInItemDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpWarehouseDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.warehouse.WarehouseLocationDO;
import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseInItemMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpWarehouseMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.warehouse.WarehouseLocationMapper;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseInItemsQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseInItemsQrMapper;

import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 采购入库设备二维码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpPurchaseInItemsQrServiceImpl implements ErpPurchaseInItemsQrService {

    @Resource
    private ErpPurchaseInItemsQrMapper purchaseInItemsQrMapper;
    @Resource
    private ErpPurchaseInItemMapper erpPurchaseInItemMapper;
    @Resource
    private ErpProductService erpProductService;
    @Resource
    private WarehouseLocationMapper warehouseLocationMapper;
    @Resource
    private ErpWarehouseMapper warehouseMapper;

    @Override
    public Long createPurchaseInItemsQr(ErpPurchaseInItemsQrSaveReqVO createReqVO) {
        // 插入
        ErpPurchaseInItemsQrDO purchaseInItemsQr = BeanUtils.toBean(createReqVO, ErpPurchaseInItemsQrDO.class);
        purchaseInItemsQrMapper.insert(purchaseInItemsQr);
        // 返回
        return purchaseInItemsQr.getId();
    }

    @Override
    public void updatePurchaseInItemsQr(ErpPurchaseInItemsQrSaveReqVO updateReqVO) {
        // 校验存在
        validatePurchaseInItemsQrExists(updateReqVO.getId());

        //校验qr码是否存在
        LambdaQueryWrapper<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemsQrDOLambdaQueryWrapper.eq(ErpPurchaseInItemsQrDO::getQr,updateReqVO.getQr());
        List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOS = purchaseInItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
        if (!erpPurchaseInItemsQrDOS.isEmpty()){
            throw exception(PURCHASE_IN_ITEMS_QR_REPEAT);
        }
        // 更新
        ErpPurchaseInItemsQrDO updateObj = BeanUtils.toBean(updateReqVO, ErpPurchaseInItemsQrDO.class);
        purchaseInItemsQrMapper.updateById(updateObj);
    }

    @Override
    public void deletePurchaseInItemsQr(Long id) {
        // 校验存在
        validatePurchaseInItemsQrExists(id);
        // 删除
        purchaseInItemsQrMapper.deleteById(id);
    }

    private void validatePurchaseInItemsQrExists(Long id) {
        if (purchaseInItemsQrMapper.selectById(id) == null) {
            throw exception(PURCHASE_IN_ITEMS_QR_NOT_EXISTS);
        }
    }

    @Override
    public ErpPurchaseInItemsQrDO getPurchaseInItemsQr(Long id) {
        return purchaseInItemsQrMapper.selectById(id);
    }

    @Override
    public PageResult<ErpPurchaseInItemsQrDO> getPurchaseInItemsQrPage(ErpPurchaseInItemsQrPageReqVO pageReqVO) {
        return purchaseInItemsQrMapper.selectPage(pageReqVO);
    }

    @Override
    public EepPurchaseInitmesByqrReturnVo getErpPurchaseInItemsQrByQr(ErpPurchaseInitmesByqrVO vo) {
//        ErpPurchaseInItemDO erpPurchaseInItemDO = erpPurchaseInItemMapper.selectById(vo.getId());
//        if (erpPurchaseInItemDO==null){
//            throw exception(PURCHASE_IN_ITEMS_ID_NOT_EXISTS);
//        }
        LambdaQueryWrapper<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemsQrDOLambdaQueryWrapper.eq(ErpPurchaseInItemsQrDO::getQr,vo.getQr());
//        erpPurchaseInItemsQrDOLambdaQueryWrapper.eq(ErpPurchaseInItemsQrDO::getOrderItemId,vo.getId());
        List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOS = purchaseInItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
        if (erpPurchaseInItemsQrDOS.isEmpty()){
            throw exception(PURCHASE_IN_ITEMS_QR_NOT_EXISTS);
        }
        ErpPurchaseInItemsQrDO erpPurchaseInItemsQrDO = erpPurchaseInItemsQrDOS.get(0);
        Collection<Long> itmeId = new ArrayList<>();
        itmeId.add(erpPurchaseInItemsQrDO.getProductId());
        List<ErpProductRespVO> productVOList = erpProductService.getProductVOList(itmeId);
        if (productVOList.isEmpty()){
            throw exception(PRODUCT_NOT_EXISTS);
        }
        ErpProductRespVO erpProductRespVO = productVOList.get(0);
        EepPurchaseInitmesByqrReturnVo returnVo = new EepPurchaseInitmesByqrReturnVo();
        returnVo.setQr(vo.getQr());
        returnVo.setWarehouseId(erpPurchaseInItemsQrDO.getWarehouseId());
        returnVo.setWarehouseLocationId(erpPurchaseInItemsQrDO.getWarehouseLocationId());
        returnVo.setProductName(erpProductRespVO.getName());
        returnVo.setProductUnitName(erpProductRespVO.getUnitName());

        return returnVo;
    }

    @Override
    public Long createPurchaseInItemsQrByitems(ErpSaleOutItemsQrCheckQrReqVo createReqVO) {
        ErpPurchaseInItemDO erpPurchaseInItemDO = erpPurchaseInItemMapper.selectById(createReqVO.getItemsId());
        if (erpPurchaseInItemDO==null){
            throw exception(PURCHASE_RETURN_ITEMS_ID_NOT_EXISTS);
        }

        LambdaQueryWrapper<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemsQrDOLambdaQueryWrapper.in(ErpPurchaseInItemsQrDO::getQr,createReqVO.getQr());
        List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOS = purchaseInItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
        if (!erpPurchaseInItemsQrDOS.isEmpty()){
            throw exception(PURCHASE_RETURN_ITEMS_QR_EXISTS_TH);
        }

        ErpPurchaseInItemsQrDO erpPurchaseInItemsQrDO = BeanUtil.toBean(erpPurchaseInItemDO, ErpPurchaseInItemsQrDO.class);
        erpPurchaseInItemsQrDO.setInId(erpPurchaseInItemsQrDO.getInId());
        erpPurchaseInItemsQrDO.setQr(createReqVO.getQr());
        erpPurchaseInItemsQrDO.setOrderInItemId(createReqVO.getItemsId());
        erpPurchaseInItemsQrDO.setId(null);
        purchaseInItemsQrMapper.insert(erpPurchaseInItemsQrDO);
        return erpPurchaseInItemsQrDO.getId();
    }

    @Override
    public List<ErpPurchaseInItemsQrRespVO> getErpPurchaseReturnItemsQrRespVOByItemsId(Long itemsId) {

        LambdaQueryWrapper<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseInItemsQrDOLambdaQueryWrapper.in(ErpPurchaseInItemsQrDO::getOrderInItemId,itemsId);
        List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOS = purchaseInItemsQrMapper.selectList(erpPurchaseInItemsQrDOLambdaQueryWrapper);
        if (!erpPurchaseInItemsQrDOS.isEmpty()){
            List<ErpPurchaseInItemsQrRespVO> epPurchaseInitmesByqrReturnVos = new ArrayList<>();
            Set<Long> productIdList = erpPurchaseInItemsQrDOS.stream().map(ErpPurchaseInItemsQrDO::getProductId).collect(Collectors.toSet());
            List<ErpProductRespVO> productVOList = erpProductService.getProductVOList(productIdList);
            Set<Long> warehouseLocationId = erpPurchaseInItemsQrDOS.stream().map(ErpPurchaseInItemsQrDO::getWarehouseLocationId).collect(Collectors.toSet());
            Set<Long> WarehouseId = erpPurchaseInItemsQrDOS.stream().map(ErpPurchaseInItemsQrDO::getWarehouseId).collect(Collectors.toSet());
            List<ErpWarehouseDO> erpWarehouseDOS = warehouseMapper.selectBatchIds(WarehouseId);
            List<WarehouseLocationDO> warehouseLocationDOS = warehouseLocationMapper.selectBatchIds(warehouseLocationId);

            Map<Long, ErpWarehouseDO> erpWarehouseMap = convertListToMap(erpWarehouseDOS);
            Map<Long, WarehouseLocationDO> warehouseLocationMap = convertListToMap(warehouseLocationDOS);
            if (productVOList.isEmpty()){
                throw exception(PRODUCT_NOT_EXISTS);
            }
            HashMap<Long,ErpProductRespVO> erpProductRespVOHashMap = new HashMap<>();
            for (ErpProductRespVO erpProductRespVO : productVOList) {
                erpProductRespVOHashMap.put(erpProductRespVO.getId(),erpProductRespVO);
            }

            for (ErpPurchaseInItemsQrDO erpPurchaseInItemsQrDO : erpPurchaseInItemsQrDOS) {
                ErpPurchaseInItemsQrRespVO erpSaleOutItemsQrRespVO = BeanUtils.toBean(erpPurchaseInItemsQrDO, ErpPurchaseInItemsQrRespVO.class);
                if (erpProductRespVOHashMap.containsKey(erpSaleOutItemsQrRespVO.getProductId())){
                    erpSaleOutItemsQrRespVO.setProductName(erpProductRespVOHashMap.get(erpSaleOutItemsQrRespVO.getProductId()).getName());
                    erpSaleOutItemsQrRespVO.setProductUnitName(erpProductRespVOHashMap.get(erpSaleOutItemsQrRespVO.getProductId()).getUnitName());
                }
                if (erpWarehouseMap.containsKey(erpSaleOutItemsQrRespVO.getWarehouseId())){
                    erpSaleOutItemsQrRespVO.setWarehouseName(erpWarehouseMap.get(erpSaleOutItemsQrRespVO.getWarehouseId()).getName());
                }
                if (warehouseLocationMap.containsKey(erpSaleOutItemsQrRespVO.getWarehouseLocationId())){
                    erpSaleOutItemsQrRespVO.setWarehouseLocationName(warehouseLocationMap.get(erpSaleOutItemsQrRespVO.getWarehouseLocationId()).getName());
                }

                epPurchaseInitmesByqrReturnVos.add(erpSaleOutItemsQrRespVO);
            }
            return epPurchaseInitmesByqrReturnVos;

        }else {
            return null;
        }

    }

    public static <T> Map<Long, T> convertListToMap(List<T> list) {
        Map<Long, T> map = new HashMap<>();
        for (T item : list) {
            // 假设类中有 getId 方法
            if (item instanceof ErpWarehouseDO) {
                map.put(((ErpWarehouseDO) item).getId(), item);
            } else if (item instanceof WarehouseLocationDO) {
                map.put(((WarehouseLocationDO) item).getId(), item);
            }
        }
        return map;
    }
}