package cn.iocoder.yudao.module.erp.service.stock;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockQrSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockQrMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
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

}