package cn.iocoder.yudao.module.erp.service.purchase;

import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns.ErpPurchaseReturnItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns.ErpPurchaseReturnItemsQrSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseReturnItemsQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.purchase.ErpPurchaseReturnItemsQrMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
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

}