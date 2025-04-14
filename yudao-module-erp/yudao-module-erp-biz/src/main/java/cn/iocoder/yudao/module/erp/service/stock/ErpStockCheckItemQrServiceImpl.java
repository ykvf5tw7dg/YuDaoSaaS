package cn.iocoder.yudao.module.erp.service.stock;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockCheckItemQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockCheckItemQrSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockCheckItemQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockCheckItemQrMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.STOCK_CHECK_ITEM_QR_NOT_EXISTS;

/**
 * ERP 库存盘点项二维码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpStockCheckItemQrServiceImpl implements ErpStockCheckItemQrService {

    @Resource
    private ErpStockCheckItemQrMapper stockCheckItemQrMapper;

    @Override
    public Integer createStockCheckItemQr(ErpStockCheckItemQrSaveReqVO createReqVO) {
        // 插入
        ErpStockCheckItemQrDO stockCheckItemQr = BeanUtils.toBean(createReqVO, ErpStockCheckItemQrDO.class);
        stockCheckItemQrMapper.insert(stockCheckItemQr);
        // 返回
        return stockCheckItemQr.getId();
    }

    @Override
    public void updateStockCheckItemQr(ErpStockCheckItemQrSaveReqVO updateReqVO) {
        // 校验存在
        validateStockCheckItemQrExists(updateReqVO.getId());
        // 更新
        ErpStockCheckItemQrDO updateObj = BeanUtils.toBean(updateReqVO, ErpStockCheckItemQrDO.class);
        stockCheckItemQrMapper.updateById(updateObj);
    }

    @Override
    public void deleteStockCheckItemQr(Integer id) {
        // 校验存在
        validateStockCheckItemQrExists(id);
        // 删除
        stockCheckItemQrMapper.deleteById(id);
    }

    private void validateStockCheckItemQrExists(Integer id) {
        if (stockCheckItemQrMapper.selectById(id) == null) {
            throw exception(STOCK_CHECK_ITEM_QR_NOT_EXISTS);
        }
    }

    @Override
    public ErpStockCheckItemQrDO getStockCheckItemQr(Integer id) {
        return stockCheckItemQrMapper.selectById(id);
    }

    @Override
    public PageResult<ErpStockCheckItemQrDO> getStockCheckItemQrPage(ErpStockCheckItemQrPageReqVO pageReqVO) {
        return stockCheckItemQrMapper.selectPage(pageReqVO);
    }

}