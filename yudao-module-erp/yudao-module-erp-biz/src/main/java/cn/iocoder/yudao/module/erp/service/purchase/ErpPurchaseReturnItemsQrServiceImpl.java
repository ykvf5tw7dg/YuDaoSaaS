package cn.iocoder.yudao.module.erp.service.purchase;

import cn.hutool.core.bean.BeanUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.module.erp.controller.admin.classannotation.DictdateEnum;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns.*;

import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrCheckQrReqVo;
import cn.iocoder.yudao.module.erp.dal.dataobject.product.ErpProductDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseInItemDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseInItemsQrDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseReturnItemDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpWarehouseDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.warehouse.WarehouseLocationDO;
import cn.iocoder.yudao.module.erp.dal.mysql.product.ErpProductMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseInItemMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseInItemsQrMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseReturnItemMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpWarehouseMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.warehouse.WarehouseLocationMapper;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import cn.iocoder.yudao.module.system.dal.dataobject.dict.DictDataDO;
import cn.iocoder.yudao.module.system.service.dict.DictDataService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;


import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseReturnItemsQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseReturnItemsQrMapper;
import org.springframework.validation.annotation.Validated;



import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 销售退货项二维码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpPurchaseReturnItemsQrServiceImpl implements ErpPurchaseReturnItemsQrService {

    @Resource
    private ErpPurchaseReturnItemsQrMapper purchaseReturnItemsQrMapper;

    @Resource
    private ErpPurchaseReturnItemMapper erpPurchaseReturnItemMapper;
//    @Resource
//    private Validator validator;
    @Resource
    private DictDataService dictDataService;
    @Resource
    private ErpProductMapper erpProductMapper;

    @Resource
    private ErpPurchaseInItemMapper erpPurchaseInItemMapper;

    @Resource
    private ErpPurchaseInItemsQrMapper erpPurchaseInItemsQrMapper;
    @Resource
    private ErpProductService erpProductService;
    @Resource
    private ErpStockMapper erpStockMapper;
    @Resource
    private WarehouseLocationMapper warehouseLocationMapper;
    @Resource
    private ErpWarehouseMapper warehouseMapper;


    @Override
    public Long createPurchaseReturnItemsQr(ErpPurchaseReturnItemsQrSaveReqVO createReqVO) {
        // 插入
        ErpPurchaseReturnItemsQrDO purchaseReturnItemsQr = BeanUtils.toBean(createReqVO, ErpPurchaseReturnItemsQrDO.class);
        purchaseReturnItemsQrMapper.insert(purchaseReturnItemsQr);
        // 返回
        return purchaseReturnItemsQr.getId();
    }

    @Override
    public void updatePurchaseReturnItemsQr(ErpPurchaseReturnItemsQrSaveReqVO updateReqVO) {
        // 校验存在
        validatePurchaseReturnItemsQrExists(updateReqVO.getId());

        //校验二维码存在
        //校验qr码是否存在
        LambdaQueryWrapper<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseReturnItemsQrDOLambdaQueryWrapper.eq(ErpPurchaseReturnItemsQrDO::getQr,updateReqVO.getQr());
        List<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOS = purchaseReturnItemsQrMapper.selectList(erpPurchaseReturnItemsQrDOLambdaQueryWrapper);
        if (!erpPurchaseReturnItemsQrDOS.isEmpty()){
            throw exception(PURCHASE_RETURN_ITEMS_QR_EXISTS_TH);
        }
        // 更新
        ErpPurchaseReturnItemsQrDO updateObj = BeanUtils.toBean(updateReqVO, ErpPurchaseReturnItemsQrDO.class);
        purchaseReturnItemsQrMapper.updateById(updateObj);
    }

    @Override
    public void deletePurchaseReturnItemsQr(Long id) {
        // 校验存在
        validatePurchaseReturnItemsQrExists(id);
        // 删除
        purchaseReturnItemsQrMapper.deleteById(id);
    }

    private void validatePurchaseReturnItemsQrExists(Long id) {
        if (purchaseReturnItemsQrMapper.selectById(id) == null) {
            throw exception(PURCHASE_RETURN_ITEMS_QR_NOT_EXISTS);
        }
    }

    @Override
    public ErpPurchaseReturnItemsQrDO getPurchaseReturnItemsQr(Long id) {
        return purchaseReturnItemsQrMapper.selectById(id);
    }

    @Override
    public PageResult<ErpPurchaseReturnItemsQrDO> getPurchaseReturnItemsQrPage(ErpPurchaseReturnItemsQrPageReqVO pageReqVO) {
        return purchaseReturnItemsQrMapper.selectPage(pageReqVO);
    }

    @Override
    public ErpPurchaseReturnItemsScanCodeVO getScanCode(ErpPurchaseInScanCodeVO vo) {
        ErpPurchaseReturnItemsScanCodeVO erpPurchaseReturnItemsScanCodeVO = new ErpPurchaseReturnItemsScanCodeVO();
//        Set<ConstraintViolation<ErpPurchaseReturnItemsScanCodeVO>> constraintViolations = validator.validate(vo);
       //1.1判断输入码是二维码还是条形码
        List<String> qrHeadNameLengths = new ArrayList<>();
        List<String> barHeadNameLengths = new ArrayList<>();

        List<DictDataDO> qrDictDataList = dictDataService.getDictDataList
                (CommonStatusEnum.ENABLE.getStatus(), DictdateEnum.QRMATCH.getCode());

        List<DictDataDO> barList = dictDataService.getDictDataList
                (CommonStatusEnum.ENABLE.getStatus(), DictdateEnum.BARCODEMATCH.getCode());
            //二维码前缀
        for (DictDataDO dictDataDO : qrDictDataList) {
            if (dictDataDO.getValue() != null && dictDataDO.getValue().equals(DictdateEnum.HEAD.getCode())) {
                String QRhead = dictDataDO.getLabel();//CINO-R,CINO-IC
                if (QRhead != null && !QRhead.isEmpty()) {
                    qrHeadNameLengths = Arrays.stream(QRhead.split(","))
                            .toList();
                }
            }
        }
        //条形码前缀
        for (DictDataDO dictDataDO : barList) {
            if (dictDataDO.getValue() != null && dictDataDO.getValue().equals(DictdateEnum.HEAD.getCode())) {
                String QRhead = dictDataDO.getLabel();//
                if (QRhead != null && !QRhead.isEmpty()) {
                    barHeadNameLengths = Arrays.stream(QRhead.split(","))
                            .toList();
                }
            }
        }

       if (qrHeadNameLengths.stream().anyMatch(vo.getScanCode()::contains)){//二维码相关逻辑
           erpPurchaseReturnItemsScanCodeVO.setQr(vo.getScanCode());
//           Set<ConstraintViolation<ErpPurchaseReturnItemsScanCodeVO>> check = validator.validateProperty(erpPurchaseReturnItemsScanCodeVO, "qr");
//           if (!check.isEmpty()) {
//               System.out.println("二维码未通过");
//           } else {
//               System.out.println("二维码验证通过");
//           }

       }else if (barHeadNameLengths.stream().anyMatch(vo.getScanCode()::contains)){//条形码相关逻辑
           erpPurchaseReturnItemsScanCodeVO.setBarCode(vo.getScanCode());
//           Set<ConstraintViolation<ErpPurchaseReturnItemsScanCodeVO>> check = validator.validateProperty(erpPurchaseReturnItemsScanCodeVO, "barCode");
//           if (!check.isEmpty()) {
//               System.out.println("条形码未通过");
//           } else {
//               System.out.println("条形码验证通过");
//           }
       }else {
           throw exception(PURCHASE_RETURN_ITEMS_QR_OR_BAR_ERROR);
       }

        if (erpPurchaseReturnItemsScanCodeVO.getBarCode()!=null){
            LambdaQueryWrapper<ErpProductDO> erpProductDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpProductDOLambdaQueryWrapper.eq(ErpProductDO::getBarCode,erpPurchaseReturnItemsScanCodeVO.getBarCode());
            List<ErpProductDO> erpProductDOS = erpProductMapper.selectList(erpProductDOLambdaQueryWrapper);
            if (!erpProductDOS.isEmpty()){

                LambdaQueryWrapper<ErpPurchaseInItemDO> erpPurchaseReturnItemDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
                erpPurchaseReturnItemDOLambdaQueryWrapper.eq(ErpPurchaseInItemDO::getProductId,erpProductDOS.get(0).getId());
                erpPurchaseReturnItemDOLambdaQueryWrapper.eq(ErpPurchaseInItemDO::getOrderItemId,vo.getOrderId());
                List<ErpPurchaseInItemDO> erpPurchaseInItemDOS = erpPurchaseInItemMapper.selectList(erpPurchaseReturnItemDOLambdaQueryWrapper);
                BigDecimal sum = erpPurchaseInItemDOS.stream()
                        .map(ErpPurchaseInItemDO::getCount)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                if (!erpPurchaseInItemDOS.isEmpty()){
                    ErpPurchaseInItemDO erpPurchaseInItemDO = erpPurchaseInItemDOS.get(0);
                    erpPurchaseInItemDO.setCount(sum);
                    erpPurchaseReturnItemsScanCodeVO = BeanUtils.toBean(erpPurchaseInItemDO, ErpPurchaseReturnItemsScanCodeVO.class);
                }else {
                    throw exception(PURCHASE_RETURN_ITEMS_QR_OR_BAR_NOT_EXISTS);
                }
            }
        }else if (erpPurchaseReturnItemsScanCodeVO.getQr()!=null){
            LambdaQueryWrapper<ErpPurchaseInItemsQrDO> erpPurchaseReturnItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
            erpPurchaseReturnItemsQrDOLambdaQueryWrapper.eq(ErpPurchaseInItemsQrDO::getQr,erpPurchaseReturnItemsScanCodeVO.getQr());
            erpPurchaseReturnItemsQrDOLambdaQueryWrapper.eq(ErpPurchaseInItemsQrDO::getOrderItemId,vo.getOrderId());
            List<ErpPurchaseInItemsQrDO> erpPurchaseInItemsQrDOS = erpPurchaseInItemsQrMapper.selectList(erpPurchaseReturnItemsQrDOLambdaQueryWrapper);
            if (!erpPurchaseInItemsQrDOS.isEmpty()){
                ErpPurchaseInItemsQrDO erpPurchaseInItemsQrDO = erpPurchaseInItemsQrDOS.get(0);
                erpPurchaseReturnItemsScanCodeVO= BeanUtils.toBean(erpPurchaseInItemsQrDO, ErpPurchaseReturnItemsScanCodeVO.class);
                erpPurchaseReturnItemsScanCodeVO.setCount(BigDecimal.ONE);
            }else {
                throw exception(PURCHASE_RETURN_ITEMS_QR_OR_BAR_NOT_EXISTS);
            }

        }
        Collection<Long> ids = new ArrayList<>();
        ids.add(erpPurchaseReturnItemsScanCodeVO.getProductId());
        List<ErpProductRespVO> productVOList = erpProductService.getProductVOList(ids);
        ErpProductRespVO erpProductRespVO = productVOList.get(0);
        erpPurchaseReturnItemsScanCodeVO.setProductName(erpProductRespVO.getName());
        erpPurchaseReturnItemsScanCodeVO.setProductBarCode(erpProductRespVO.getBarCode());
        erpPurchaseReturnItemsScanCodeVO.setProductUnitId(erpProductRespVO.getUnitId());
        erpPurchaseReturnItemsScanCodeVO.setProductUnitName(erpProductRespVO.getUnitName());
        erpPurchaseReturnItemsScanCodeVO.setIfQr(erpProductRespVO.getIfQr());
        return erpPurchaseReturnItemsScanCodeVO;
    }

    @Override
    public List<ErpPurchaseReturnItemsQrRespVO> getErpPurchaseReturnItemsQrRespVOByItemsId(Long itemsId) {
        LambdaQueryWrapper<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseReturnItemsQrDOLambdaQueryWrapper.in(ErpPurchaseReturnItemsQrDO::getOrderReturnItemId,itemsId);
        List<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOS = purchaseReturnItemsQrMapper.selectList(erpPurchaseReturnItemsQrDOLambdaQueryWrapper);
        if (!erpPurchaseReturnItemsQrDOS.isEmpty()){
            List<ErpPurchaseReturnItemsQrRespVO> erpPurchaseReturnItemsQrRespVOS = new ArrayList<>();
            Set<Long> productIdList = erpPurchaseReturnItemsQrDOS.stream().map(ErpPurchaseReturnItemsQrDO::getProductId).collect(Collectors.toSet());
            List<ErpProductRespVO> productVOList = erpProductService.getProductVOList(productIdList);
            Set<Long> warehouseLocationId = erpPurchaseReturnItemsQrDOS.stream().map(ErpPurchaseReturnItemsQrDO::getWarehouseLocationId).collect(Collectors.toSet());
            Set<Long> WarehouseId = erpPurchaseReturnItemsQrDOS.stream().map(ErpPurchaseReturnItemsQrDO::getWarehouseId).collect(Collectors.toSet());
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

            for (ErpPurchaseReturnItemsQrDO erpPurchaseReturnItemsQrDO : erpPurchaseReturnItemsQrDOS) {
                ErpPurchaseReturnItemsQrRespVO erpSaleOutItemsQrRespVO = BeanUtils.toBean(erpPurchaseReturnItemsQrDO, ErpPurchaseReturnItemsQrRespVO.class);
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

                erpPurchaseReturnItemsQrRespVOS.add(erpSaleOutItemsQrRespVO);
            }
            return erpPurchaseReturnItemsQrRespVOS;

        }else {
            return null;
        }
    }

    @Override
    public Long createPurchaseReturnItemsQrByitems(ErpSaleOutItemsQrCheckQrReqVo createReqVO) {

        ErpPurchaseReturnItemDO erpPurchaseReturnItemDO = erpPurchaseReturnItemMapper.selectById(createReqVO.getItemsId());
        if (erpPurchaseReturnItemDO==null){
            throw exception(PURCHASE_RETURN_ITEMS_ID_NOT_EXISTS);
        }

        LambdaQueryWrapper<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpPurchaseReturnItemsQrDOLambdaQueryWrapper.in(ErpPurchaseReturnItemsQrDO::getQr,createReqVO.getQr());
        List<ErpPurchaseReturnItemsQrDO> erpPurchaseReturnItemsQrDOS = purchaseReturnItemsQrMapper.selectList(erpPurchaseReturnItemsQrDOLambdaQueryWrapper);
        if (!erpPurchaseReturnItemsQrDOS.isEmpty()){
            throw exception(PURCHASE_RETURN_ITEMS_QR_EXISTS_TH);
        }

        ErpPurchaseReturnItemsQrDO erpPurchaseReturnItemsQrDO = BeanUtil.toBean(erpPurchaseReturnItemDO, ErpPurchaseReturnItemsQrDO.class);
        erpPurchaseReturnItemsQrDO.setReturnId(erpPurchaseReturnItemDO.getReturnId());
        erpPurchaseReturnItemsQrDO.setQr(createReqVO.getQr());
        erpPurchaseReturnItemsQrDO.setOrderReturnItemId(createReqVO.getItemsId());
        erpPurchaseReturnItemsQrDO.setId(null);
        purchaseReturnItemsQrMapper.insert(erpPurchaseReturnItemsQrDO);
        return erpPurchaseReturnItemsQrDO.getId();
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