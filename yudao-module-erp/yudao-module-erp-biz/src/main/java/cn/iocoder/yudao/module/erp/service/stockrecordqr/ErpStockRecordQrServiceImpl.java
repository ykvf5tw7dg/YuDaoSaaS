package cn.iocoder.yudao.module.erp.service.stockrecordqr;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockRecordQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockRecordQrSaveReqVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.stockrecordqr.ErpStockRecordQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.stockrecordqr.ErpStockRecordQrMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 产品库存明细二维码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpStockRecordQrServiceImpl implements ErpStockRecordQrService {

    @Resource
    private ErpStockRecordQrMapper stockRecordQrMapper;

    @Override
    public Long createStockRecordQr(ErpStockRecordQrSaveReqVO createReqVO) {
        // 插入
        ErpStockRecordQrDO stockRecordQr = BeanUtils.toBean(createReqVO, ErpStockRecordQrDO.class);
        stockRecordQrMapper.insert(stockRecordQr);
        // 返回
        return stockRecordQr.getId();
    }

    @Override
    public void updateStockRecordQr(ErpStockRecordQrSaveReqVO updateReqVO) {
        // 校验存在
        validateStockRecordQrExists(updateReqVO.getId());
        // 更新
        ErpStockRecordQrDO updateObj = BeanUtils.toBean(updateReqVO, ErpStockRecordQrDO.class);
        stockRecordQrMapper.updateById(updateObj);
    }

    @Override
    public void deleteStockRecordQr(Long id) {
        // 校验存在
        validateStockRecordQrExists(id);
        // 删除
        stockRecordQrMapper.deleteById(id);
    }

    private void validateStockRecordQrExists(Long id) {
        if (stockRecordQrMapper.selectById(id) == null) {
            throw exception(STOCK_RECORD_QR_NOT_EXISTS);
        }
    }

    @Override
    public ErpStockRecordQrDO getStockRecordQr(Long id) {
        return stockRecordQrMapper.selectById(id);
    }

    @Override
    public PageResult<ErpStockRecordQrDO> getStockRecordQrPage(ErpStockRecordQrPageReqVO pageReqVO) {
        return stockRecordQrMapper.selectPage(pageReqVO);
    }

}