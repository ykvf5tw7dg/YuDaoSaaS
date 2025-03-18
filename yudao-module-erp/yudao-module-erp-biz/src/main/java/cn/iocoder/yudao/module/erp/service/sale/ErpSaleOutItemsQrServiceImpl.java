package cn.iocoder.yudao.module.erp.service.sale;

import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrSaveReqVO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleOutItemsQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleOutItemsQrMapper;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 销售出库项二维码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpSaleOutItemsQrServiceImpl implements ErpSaleOutItemsQrService {

    @Resource
    private ErpSaleOutItemsQrMapper saleOutItemsQrMapper;

    @Override
    public Long createSaleOutItemsQr(ErpSaleOutItemsQrSaveReqVO createReqVO) {
        // 插入
        ErpSaleOutItemsQrDO saleOutItemsQr = BeanUtils.toBean(createReqVO, ErpSaleOutItemsQrDO.class);
        saleOutItemsQrMapper.insert(saleOutItemsQr);
        // 返回
        return saleOutItemsQr.getId();
    }

    @Override
    public void updateSaleOutItemsQr(ErpSaleOutItemsQrSaveReqVO updateReqVO) {
        // 校验存在
        validateSaleOutItemsQrExists(updateReqVO.getId());
        // 更新
        ErpSaleOutItemsQrDO updateObj = BeanUtils.toBean(updateReqVO, ErpSaleOutItemsQrDO.class);
        saleOutItemsQrMapper.updateById(updateObj);
    }

    @Override
    public void deleteSaleOutItemsQr(Long id) {
        // 校验存在
        validateSaleOutItemsQrExists(id);
        // 删除
        saleOutItemsQrMapper.deleteById(id);
    }

    private void validateSaleOutItemsQrExists(Long id) {
        if (saleOutItemsQrMapper.selectById(id) == null) {
            throw exception(SALE_OUT_ITEMS_QR_NOT_EXISTS);
        }
    }

    @Override
    public ErpSaleOutItemsQrDO getSaleOutItemsQr(Long id) {
        return saleOutItemsQrMapper.selectById(id);
    }

    @Override
    public PageResult<ErpSaleOutItemsQrDO> getSaleOutItemsQrPage(ErpSaleOutItemsQrPageReqVO pageReqVO) {
        return saleOutItemsQrMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ErpSaleOutItemsQrRespVO> getSaleOutItemsQrListBySaleOutIds(List<Long> saleOutOrderIds) {

        LambdaQueryWrapper<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = Wrappers.lambdaQuery(ErpSaleOutItemsQrDO.class);
        erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpSaleOutItemsQrDO::getOutId,saleOutOrderIds);
        List<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
        return BeanUtils.toBean(erpSaleOutItemsQrDOS,ErpSaleOutItemsQrRespVO.class);
    }

    @Override
    public List<ErpSaleOutItemsQrRespVO> getSaleOutItemsQrListBySaleOutItemIds(List<Long> saleOutItemIds) {
        LambdaQueryWrapper<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = Wrappers.lambdaQuery(ErpSaleOutItemsQrDO.class);
        erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpSaleOutItemsQrDO::getOutItemId, saleOutItemIds);
        List<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
        return BeanUtils.toBean(erpSaleOutItemsQrDOS,ErpSaleOutItemsQrRespVO.class);
    }

}