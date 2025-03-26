package cn.iocoder.yudao.module.erp.service.sale;

import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns.ErpSaleReturnItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns.ErpSaleReturnItemsQrSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleReturnItemsQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleReturnItemsQrMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.SALE_RETURN_ITEMS_QR_NOT_EXISTS;

/**
 * ERP 销售退货二维码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpSaleReturnItemsQrServiceImpl implements ErpSaleReturnItemsQrService {

    @Resource
    private ErpSaleReturnItemsQrMapper saleReturnItemsQrMapper;

    @Override
    public Long createSaleReturnItemsQr(ErpSaleReturnItemsQrSaveReqVO createReqVO) {
        // 插入
        ErpSaleReturnItemsQrDO saleReturnItemsQr = BeanUtils.toBean(createReqVO, ErpSaleReturnItemsQrDO.class);
        saleReturnItemsQrMapper.insert(saleReturnItemsQr);
        // 返回
        return saleReturnItemsQr.getId();
    }

    @Override
    public void updateSaleReturnItemsQr(ErpSaleReturnItemsQrSaveReqVO updateReqVO) {
        // 校验存在
        validateSaleReturnItemsQrExists(updateReqVO.getId());
        // 更新
        ErpSaleReturnItemsQrDO updateObj = BeanUtils.toBean(updateReqVO, ErpSaleReturnItemsQrDO.class);
        saleReturnItemsQrMapper.updateById(updateObj);
    }

    @Override
    public void deleteSaleReturnItemsQr(Long id) {
        // 校验存在
        validateSaleReturnItemsQrExists(id);
        // 删除
        saleReturnItemsQrMapper.deleteById(id);
    }

    private void validateSaleReturnItemsQrExists(Long id) {
        if (saleReturnItemsQrMapper.selectById(id) == null) {
            throw exception(SALE_RETURN_ITEMS_QR_NOT_EXISTS);
        }
    }

    @Override
    public ErpSaleReturnItemsQrDO getSaleReturnItemsQr(Long id) {
        return saleReturnItemsQrMapper.selectById(id);
    }

    @Override
    public PageResult<ErpSaleReturnItemsQrDO> getSaleReturnItemsQrPage(ErpSaleReturnItemsQrPageReqVO pageReqVO) {
        return saleReturnItemsQrMapper.selectPage(pageReqVO);
    }

}