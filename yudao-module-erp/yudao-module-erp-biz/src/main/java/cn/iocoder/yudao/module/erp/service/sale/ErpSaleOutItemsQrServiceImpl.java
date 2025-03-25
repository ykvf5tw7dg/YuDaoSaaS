package cn.iocoder.yudao.module.erp.service.sale;

import cn.hutool.core.bean.BeanUtil;
import cn.iocoder.yudao.module.erp.controller.admin.product.vo.product.ErpProductRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrCheckQrReqVo;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleOrderItemDO;
import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleOrderItemMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.warehouse.WarehouseLocationMapper;
import cn.iocoder.yudao.module.erp.service.product.ErpProductService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleOutItemsQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.sale.ErpSaleOutItemsQrMapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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
    @Resource
    private ErpProductService erpProductService;

    @Resource
    private ErpSaleOrderItemMapper erpSaleOrderItemMapper;




    @Override
    public Long createSaleOutItemsQr(ErpSaleOutItemsQrSaveReqVO createReqVO) {
        // 插入
        ErpSaleOutItemsQrDO saleOutItemsQr = BeanUtils.toBean(createReqVO, ErpSaleOutItemsQrDO.class);
        LambdaQueryWrapper<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpSaleOutItemsQrDO::getQr,createReqVO.getQr());
        List<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
        if (!erpSaleOutItemsQrDOS.isEmpty()){
            throw exception(SALE_OUT_ITEMS_QR_EXISTS);
        }

        saleOutItemsQrMapper.insert(saleOutItemsQr);


        // 返回
        return saleOutItemsQr.getId();
    }

    @Override
    public void updateSaleOutItemsQr(ErpSaleOutItemsQrSaveReqVO updateReqVO) {
        // 校验存在
        validateSaleOutItemsQrExists(updateReqVO.getId());
        LambdaQueryWrapper<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpSaleOutItemsQrDO::getQr,updateReqVO.getQr());
        List<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
        if (!erpSaleOutItemsQrDOS.isEmpty()){
            throw exception(SALE_OUT_ITEMS_QR_EXISTS);
        }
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

    @Override
    public List<ErpSaleOutItemsQrRespVO> getSaleOutItemsQrByBo(Long itemesId) {
        LambdaQueryWrapper<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpSaleOutItemsQrDO::getOutItemId, itemesId);
        List<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
        if (!erpSaleOutItemsQrDOS.isEmpty()){
            List<ErpSaleOutItemsQrRespVO>  erpSaleOutItemsQrRespVOS = new ArrayList<>();
            Set<Long> productIdList = erpSaleOutItemsQrDOS.stream().map(ErpSaleOutItemsQrDO::getProductId).collect(Collectors.toSet());
            List<ErpProductRespVO> productVOList = erpProductService.getProductVOList(productIdList);
            if (productVOList.isEmpty()){
                throw exception(PRODUCT_NOT_EXISTS);
            }
            HashMap<Long,ErpProductRespVO> erpProductRespVOHashMap = new HashMap<>();
            for (ErpProductRespVO erpProductRespVO : productVOList) {
                erpProductRespVOHashMap.put(erpProductRespVO.getId(),erpProductRespVO);
            }

            for (ErpSaleOutItemsQrDO erpSaleOutItemsQrDO : erpSaleOutItemsQrDOS) {
                ErpSaleOutItemsQrRespVO erpSaleOutItemsQrRespVO = BeanUtils.toBean(erpSaleOutItemsQrDO, ErpSaleOutItemsQrRespVO.class);
                if (erpProductRespVOHashMap.containsKey(erpSaleOutItemsQrRespVO.getProductId())){
                    erpSaleOutItemsQrRespVO.setProductName(erpProductRespVOHashMap.get(erpSaleOutItemsQrRespVO.getProductId()).getName());
                    erpSaleOutItemsQrRespVO.setProductUnitName(erpProductRespVOHashMap.get(erpSaleOutItemsQrRespVO.getProductId()).getUnitName());
                }
                erpSaleOutItemsQrRespVOS.add(erpSaleOutItemsQrRespVO);
            }
            return erpSaleOutItemsQrRespVOS;

        }else {
            return null;
        }
    }

    @Override
    public Long createSaleOutItemsQrByitems(ErpSaleOutItemsQrCheckQrReqVo createReqVO) {
        ErpSaleOrderItemDO erpSaleOrderItemDO = erpSaleOrderItemMapper.selectById(createReqVO.getOutItemId());
        if (erpSaleOrderItemDO==null){
            throw exception(SALE_OUT_ITEMS_QR_NOT_EXISTS);
        }

        LambdaQueryWrapper<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOLambdaQueryWrapper = new LambdaQueryWrapper<>();
        erpSaleOutItemsQrDOLambdaQueryWrapper.in(ErpSaleOutItemsQrDO::getQr,createReqVO.getQr());
        List<ErpSaleOutItemsQrDO> erpSaleOutItemsQrDOS = saleOutItemsQrMapper.selectList(erpSaleOutItemsQrDOLambdaQueryWrapper);
        if (!erpSaleOutItemsQrDOS.isEmpty()){
            throw exception(SALE_OUT_ITEMS_QR_EXISTS);
        }

        ErpSaleOutItemsQrDO erpSaleOutItemsQrDO = BeanUtil.toBean(erpSaleOrderItemDO, ErpSaleOutItemsQrDO.class);
        erpSaleOutItemsQrDO.setOutId(erpSaleOrderItemDO.getId());
        erpSaleOutItemsQrDO.setQr(createReqVO.getQr());
        erpSaleOutItemsQrDO.setOutItemId(createReqVO.getOutItemId());
        erpSaleOutItemsQrDO.setId(null);
        saleOutItemsQrMapper.insert(erpSaleOutItemsQrDO);
        return erpSaleOutItemsQrDO.getId();
    }
}