package cn.iocoder.yudao.module.erp.service.purchase;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.totalvo.EepPurchaseInitmesByqrReturnVo;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.totalvo.ErpPurchaseInitmesByqrVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseInItemDO;
import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseInItemMapper;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseInItemsQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseInItemsQrMapper;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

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
}