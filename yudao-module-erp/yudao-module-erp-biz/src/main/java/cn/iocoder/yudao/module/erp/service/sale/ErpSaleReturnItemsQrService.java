package cn.iocoder.yudao.module.erp.service.sale;

import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns.ErpSaleReturnItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns.ErpSaleReturnItemsQrSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleReturnItemsQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 销售退货二维码 Service 接口
 *
 * @author 管理员
 */
public interface ErpSaleReturnItemsQrService {

    /**
     * 创建ERP 销售退货二维码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSaleReturnItemsQr(@Valid ErpSaleReturnItemsQrSaveReqVO createReqVO);

    /**
     * 更新ERP 销售退货二维码
     *
     * @param updateReqVO 更新信息
     */
    void updateSaleReturnItemsQr(@Valid ErpSaleReturnItemsQrSaveReqVO updateReqVO);

    /**
     * 删除ERP 销售退货二维码
     *
     * @param id 编号
     */
    void deleteSaleReturnItemsQr(Long id);

    /**
     * 获得ERP 销售退货二维码
     *
     * @param id 编号
     * @return ERP 销售退货二维码
     */
    ErpSaleReturnItemsQrDO getSaleReturnItemsQr(Long id);

    /**
     * 获得ERP 销售退货二维码分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 销售退货二维码分页
     */
    PageResult<ErpSaleReturnItemsQrDO> getSaleReturnItemsQrPage(ErpSaleReturnItemsQrPageReqVO pageReqVO);

}