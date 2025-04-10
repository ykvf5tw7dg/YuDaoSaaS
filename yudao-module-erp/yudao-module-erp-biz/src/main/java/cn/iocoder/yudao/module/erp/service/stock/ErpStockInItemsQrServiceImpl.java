package cn.iocoder.yudao.module.erp.service.stock;

import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockInItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockInItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockInItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockInItemsQrDO;
import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpStockInItemsQrMapper;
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
 * ERP 其它入库项二维码 Service 实现类
 *
 * @author 管理员
 */
@Service
@Validated
public class ErpStockInItemsQrServiceImpl implements ErpStockInItemsQrService {

    @Resource
    private ErpStockInItemsQrMapper stockInItemsQrMapper;
    @Resource
    private ErpProductService erpProductService;


    @Override
    public Long createStockInItemsQr(ErpStockInItemsQrSaveReqVO createReqVO) {
        // 插入
        ErpStockInItemsQrDO stockInItemsQr = BeanUtils.toBean(createReqVO, ErpStockInItemsQrDO.class);
        stockInItemsQrMapper.insert(stockInItemsQr);
        // 返回
        return stockInItemsQr.getId();
    }

    @Override
    public void updateStockInItemsQr(ErpStockInItemsQrSaveReqVO updateReqVO) {
        // 校验存在
        validateStockInItemsQrExists(updateReqVO.getId());
        // 更新
        ErpStockInItemsQrDO updateObj = BeanUtils.toBean(updateReqVO, ErpStockInItemsQrDO.class);
        stockInItemsQrMapper.updateById(updateObj);
    }

    @Override
    public void deleteStockInItemsQr(Long id) {
        // 校验存在
        validateStockInItemsQrExists(id);
        // 删除
        stockInItemsQrMapper.deleteById(id);
    }

    private void validateStockInItemsQrExists(Long id) {
        if (stockInItemsQrMapper.selectById(id) == null) {
            throw exception(STOCK_IN_ITEMS_QR_NOT_EXISTS);
        }
    }

    @Override
    public ErpStockInItemsQrDO getStockInItemsQr(Long id) {
        return stockInItemsQrMapper.selectById(id);
    }

    @Override
    public PageResult<ErpStockInItemsQrDO> getStockInItemsQrPage(ErpStockInItemsQrPageReqVO pageReqVO) {
        return stockInItemsQrMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ErpStockInItemsQrRespVO> getStockInItemsQrByItemsId(Long itemsId) {

        LambdaQueryWrapper<ErpStockInItemsQrDO> doLambdaQueryWrapper = new LambdaQueryWrapper<>();
        doLambdaQueryWrapper.in(ErpStockInItemsQrDO::getOrderInItemId, itemsId);
        List<ErpStockInItemsQrDO> erpSaleOutItemsQrDOS = stockInItemsQrMapper.selectList(doLambdaQueryWrapper);
        if (!erpSaleOutItemsQrDOS.isEmpty()){
            List<ErpStockInItemsQrRespVO> erpStockInItemsQrRespVOS = new ArrayList<>();
            Set<Long> productIdList = erpSaleOutItemsQrDOS.stream().map(ErpStockInItemsQrDO::getProductId).collect(Collectors.toSet());
            List<ErpProductRespVO> productVOList = erpProductService.getProductVOList(productIdList);
            if (productVOList.isEmpty()){
                throw exception(PRODUCT_NOT_EXISTS);
            }
            HashMap<Long,ErpProductRespVO> erpProductRespVOHashMap = new HashMap<>();
            for (ErpProductRespVO erpProductRespVO : productVOList) {
                erpProductRespVOHashMap.put(erpProductRespVO.getId(),erpProductRespVO);
            }

            for (ErpStockInItemsQrDO erpStockInItemsQrDO : erpSaleOutItemsQrDOS) {
                ErpStockInItemsQrRespVO erpSaleOutItemsQrRespVO = BeanUtils.toBean(erpStockInItemsQrDO, ErpStockInItemsQrRespVO.class);
                if (erpProductRespVOHashMap.containsKey(erpSaleOutItemsQrRespVO.getProductId())){
                    erpSaleOutItemsQrRespVO.setProductName(erpProductRespVOHashMap.get(erpSaleOutItemsQrRespVO.getProductId()).getName());
                    erpSaleOutItemsQrRespVO.setProductUnitName(erpProductRespVOHashMap.get(erpSaleOutItemsQrRespVO.getProductId()).getUnitName());
                }
                erpStockInItemsQrRespVOS.add(erpSaleOutItemsQrRespVO);
            }
            return erpStockInItemsQrRespVOS;

        }else {
            return null;
        }
    }
}