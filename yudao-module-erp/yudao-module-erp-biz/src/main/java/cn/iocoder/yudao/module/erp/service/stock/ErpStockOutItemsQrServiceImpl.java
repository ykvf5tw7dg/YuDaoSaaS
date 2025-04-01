package cn.iocoder.yudao.module.erp.service.stock;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockOutItemsQrDO;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockOutItemsQrMapper;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;


import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 其它出库项二维码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpStockOutItemsQrServiceImpl implements ErpStockOutItemsQrService {

    @Resource
    private ErpStockOutItemsQrMapper stockOutItemsQrMapper;

    @Resource
    private ErpProductService erpProductService;

    @Override
    public Long createStockOutItemsQr(ErpStockOutItemsQrSaveReqVO createReqVO) {
        // 插入
        ErpStockOutItemsQrDO stockOutItemsQr = BeanUtils.toBean(createReqVO, ErpStockOutItemsQrDO.class);
        stockOutItemsQrMapper.insert(stockOutItemsQr);
        // 返回
        return stockOutItemsQr.getId();
    }

    @Override
    public void updateStockOutItemsQr(ErpStockOutItemsQrSaveReqVO updateReqVO) {
        // 校验存在
        validateStockOutItemsQrExists(updateReqVO.getId());
        // 更新
        ErpStockOutItemsQrDO updateObj = BeanUtils.toBean(updateReqVO, ErpStockOutItemsQrDO.class);
        stockOutItemsQrMapper.updateById(updateObj);
    }

    @Override
    public void deleteStockOutItemsQr(Long id) {
        // 校验存在
        validateStockOutItemsQrExists(id);
        // 删除
        stockOutItemsQrMapper.deleteById(id);
    }

    private void validateStockOutItemsQrExists(Long id) {
        if (stockOutItemsQrMapper.selectById(id) == null) {
            throw exception(STOCK_OUT_ITEMS_QR_NOT_EXISTS);
        }
    }

    @Override
    public ErpStockOutItemsQrDO getStockOutItemsQr(Long id) {
        return stockOutItemsQrMapper.selectById(id);
    }

    @Override
    public PageResult<ErpStockOutItemsQrDO> getStockOutItemsQrPage(ErpStockOutItemsQrPageReqVO pageReqVO) {
        return stockOutItemsQrMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ErpStockOutItemsQrRespVO> getStockOutItemsQrByItemsId(Long itemsId) {

        LambdaQueryWrapper<ErpStockOutItemsQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
        doLambdaQueryWrapper.in(ErpStockOutItemsQrDO::getOutItemId, itemsId);
        List<ErpStockOutItemsQrDO> erpSaleOutItemsQrDOS = stockOutItemsQrMapper.selectList(doLambdaQueryWrapper);
        if (!erpSaleOutItemsQrDOS.isEmpty()){
            List<ErpStockOutItemsQrRespVO> erpStockOutItemsQrDOS = new ArrayList<>();
            Set<Long> productIdList = erpSaleOutItemsQrDOS.stream().map(ErpStockOutItemsQrDO::getProductId).collect(Collectors.toSet());
            List<ErpProductRespVO> productVOList = erpProductService.getProductVOList(productIdList);
            if (productVOList.isEmpty()){
                throw exception(PRODUCT_NOT_EXISTS);
            }
            HashMap<Long,ErpProductRespVO> erpProductRespVOHashMap = new HashMap<>();
            for (ErpProductRespVO erpProductRespVO : productVOList) {
                erpProductRespVOHashMap.put(erpProductRespVO.getId(),erpProductRespVO);
            }

            for (ErpStockOutItemsQrDO erpStockOutItemsQrDO : erpSaleOutItemsQrDOS) {
                ErpStockOutItemsQrRespVO erpStockOutItemsQrRespVO = BeanUtils.toBean(erpStockOutItemsQrDO, ErpStockOutItemsQrRespVO.class);
                if (erpProductRespVOHashMap.containsKey(erpStockOutItemsQrRespVO.getProductId())){
                    erpStockOutItemsQrRespVO.setProductName(erpProductRespVOHashMap.get(erpStockOutItemsQrRespVO.getProductId()).getName());
                    erpStockOutItemsQrRespVO.setProductUnitName(erpProductRespVOHashMap.get(erpStockOutItemsQrRespVO.getProductId()).getUnitName());
                }
                erpStockOutItemsQrDOS.add(erpStockOutItemsQrRespVO);
            }
            return erpStockOutItemsQrDOS;

        }else {
            return null;
        }
    }

}