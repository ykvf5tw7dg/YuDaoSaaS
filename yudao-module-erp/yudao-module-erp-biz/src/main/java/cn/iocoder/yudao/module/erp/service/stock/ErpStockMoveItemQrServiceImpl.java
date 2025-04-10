package cn.iocoder.yudao.module.erp.service.stock;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move.ErpStockMoveItemQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move.ErpStockMoveItemQrSaveReqVO;
import cn.iocoder.yudao.module.erp.service.stock.ErpStockMoveItemQrService;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockMoveItemQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockMoveItemQrMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 库存调拨项二维码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpStockMoveItemQrServiceImpl implements ErpStockMoveItemQrService {

    @Resource
    private ErpStockMoveItemQrMapper stockMoveItemQrMapper;

    @Override
    public Long createStockMoveItemQr(ErpStockMoveItemQrSaveReqVO createReqVO) {
        // 插入
        ErpStockMoveItemQrDO stockMoveItemQr = BeanUtils.toBean(createReqVO, ErpStockMoveItemQrDO.class);
        stockMoveItemQrMapper.insert(stockMoveItemQr);
        // 返回
        return stockMoveItemQr.getId();
    }

    @Override
    public void updateStockMoveItemQr(ErpStockMoveItemQrSaveReqVO updateReqVO) {
        // 校验存在
        validateStockMoveItemQrExists(updateReqVO.getId());
        // 更新
        ErpStockMoveItemQrDO updateObj = BeanUtils.toBean(updateReqVO, ErpStockMoveItemQrDO.class);
        stockMoveItemQrMapper.updateById(updateObj);
    }

    @Override
    public void deleteStockMoveItemQr(Long id) {
        // 校验存在
        validateStockMoveItemQrExists(id);
        // 删除
        stockMoveItemQrMapper.deleteById(id);
    }

    private void validateStockMoveItemQrExists(Long id) {
        if (stockMoveItemQrMapper.selectById(id) == null) {
            throw exception(STOCK_MOVE_ITEM_QR_NOT_EXISTS);
        }
    }

    @Override
    public ErpStockMoveItemQrDO getStockMoveItemQr(Long id) {
        return stockMoveItemQrMapper.selectById(id);
    }

    @Override
    public PageResult<ErpStockMoveItemQrDO> getStockMoveItemQrPage(ErpStockMoveItemQrPageReqVO pageReqVO) {
        return stockMoveItemQrMapper.selectPage(pageReqVO);
    }

}