package cn.iocoder.yudao.module.erp.service.purchase;

import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.in.ErpPurchaseInItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.totalvo.EepPurchaseInitmesByqrReturnVo;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.totalvo.ErpPurchaseInitmesByqrVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrCheckQrReqVo;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseInItemsQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import java.util.List;

/**
 * ERP 采购入库设备二维码 Service 接口
 *
 * @author 管理员
 */
public interface ErpPurchaseInItemsQrService {

    /**
     * 创建ERP 采购入库设备二维码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPurchaseInItemsQr(@Valid ErpPurchaseInItemsQrSaveReqVO createReqVO);

    /**
     * 更新ERP 采购入库设备二维码
     *
     * @param updateReqVO 更新信息
     */
    void updatePurchaseInItemsQr(@Valid ErpPurchaseInItemsQrSaveReqVO updateReqVO);

    /**
     * 删除ERP 采购入库设备二维码
     *
     * @param id 编号
     */
    void deletePurchaseInItemsQr(Long id);

    /**
     * 获得ERP 采购入库设备二维码
     *
     * @param id 编号
     * @return ERP 采购入库设备二维码
     */
    ErpPurchaseInItemsQrDO getPurchaseInItemsQr(Long id);

    /**
     * 获得ERP 采购入库设备二维码分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 采购入库设备二维码分页
     */
    PageResult<ErpPurchaseInItemsQrDO> getPurchaseInItemsQrPage(ErpPurchaseInItemsQrPageReqVO pageReqVO);

    EepPurchaseInitmesByqrReturnVo getErpPurchaseInItemsQrByQr(ErpPurchaseInitmesByqrVO vo);

    Long createPurchaseInItemsQrByitems(ErpSaleOutItemsQrCheckQrReqVo createReqVO);

    List<ErpPurchaseInItemsQrRespVO> getErpPurchaseReturnItemsQrRespVOByItemsId(Long itemsId);
}