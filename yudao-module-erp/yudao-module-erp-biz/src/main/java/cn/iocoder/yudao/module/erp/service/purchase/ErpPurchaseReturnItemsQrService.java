package cn.iocoder.yudao.module.erp.service.purchase;

import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns.ErpPurchaseInScanCodeVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns.ErpPurchaseReturnItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns.ErpPurchaseReturnItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns.ErpPurchaseReturnItemsScanCodeVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.purchase.ErpPurchaseReturnItemsQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 销售退货项二维码 Service 接口
 *
 * @author 管理员
 */
public interface ErpPurchaseReturnItemsQrService {

    /**
     * 创建ERP 销售退货项二维码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createPurchaseReturnItemsQr(@Valid ErpPurchaseReturnItemsQrSaveReqVO createReqVO);

    /**
     * 更新ERP 销售退货项二维码
     *
     * @param updateReqVO 更新信息
     */
    void updatePurchaseReturnItemsQr(@Valid ErpPurchaseReturnItemsQrSaveReqVO updateReqVO);

    /**
     * 删除ERP 销售退货项二维码
     *
     * @param id 编号
     */
    void deletePurchaseReturnItemsQr(Long id);

    /**
     * 获得ERP 销售退货项二维码
     *
     * @param id 编号
     * @return ERP 销售退货项二维码
     */
    ErpPurchaseReturnItemsQrDO getPurchaseReturnItemsQr(Long id);

    /**
     * 获得ERP 销售退货项二维码分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 销售退货项二维码分页
     */
    PageResult<ErpPurchaseReturnItemsQrDO> getPurchaseReturnItemsQrPage(ErpPurchaseReturnItemsQrPageReqVO pageReqVO);

    ErpPurchaseReturnItemsScanCodeVO getScanCode(ErpPurchaseInScanCodeVO vo);
}