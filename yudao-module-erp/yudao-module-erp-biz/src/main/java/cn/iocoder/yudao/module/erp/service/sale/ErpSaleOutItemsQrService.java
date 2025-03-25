package cn.iocoder.yudao.module.erp.service.sale;

import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrCheckQrReqVo;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out.ErpSaleOutItemsQrSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.sale.ErpSaleOutItemsQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import java.util.List;

/**
 * ERP 销售出库项二维码 Service 接口
 *
 * @author 管理员
 */
public interface ErpSaleOutItemsQrService {

    /**
     * 创建ERP 销售出库项二维码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSaleOutItemsQr(@Valid ErpSaleOutItemsQrSaveReqVO createReqVO);

    /**
     * 更新ERP 销售出库项二维码
     *
     * @param updateReqVO 更新信息
     */
    void updateSaleOutItemsQr(@Valid ErpSaleOutItemsQrSaveReqVO updateReqVO);

    /**
     * 删除ERP 销售出库项二维码
     *
     * @param id 编号
     */
    void deleteSaleOutItemsQr(Long id);

    /**
     * 获得ERP 销售出库项二维码
     *
     * @param id 编号
     * @return ERP 销售出库项二维码
     */
    ErpSaleOutItemsQrDO getSaleOutItemsQr(Long id);

    /**
     * 获得ERP 销售出库项二维码分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 销售出库项二维码分页
     */
    PageResult<ErpSaleOutItemsQrDO> getSaleOutItemsQrPage(ErpSaleOutItemsQrPageReqVO pageReqVO);

    /**
     * 通过销售出库项编号获得ERP 销售出库项二维码列表
     *
     * @param List<Long> saleOutOrderIds 销售出库项编号
     * @return ERP 销售出库项二维码列表
     */
    List<ErpSaleOutItemsQrRespVO> getSaleOutItemsQrListBySaleOutIds(List<Long> saleOutOrderIds);

    /**
     * 通过销售出库项编号获得ERP 销售出库项二维码列表
     *
     * @param List<Long> saleOutOrderIds 销售出库项编号
     * @return ERP 销售出库项二维码列表
     */
    List<ErpSaleOutItemsQrRespVO> getSaleOutItemsQrListBySaleOutItemIds(List<Long> saleOutItemIds);

    /**
     * 根据itemsId查询二维码
     *
     * @param itemesId
     * @return
     */
    List<ErpSaleOutItemsQrRespVO> getSaleOutItemsQrByBo(Long itemesId);

    Long createSaleOutItemsQrByitems(@Valid ErpSaleOutItemsQrCheckQrReqVo createReqVO);
}