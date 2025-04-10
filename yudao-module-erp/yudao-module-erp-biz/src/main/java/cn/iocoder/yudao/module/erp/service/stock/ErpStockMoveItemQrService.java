package cn.iocoder.yudao.module.erp.service.stock;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move.ErpStockMoveItemQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move.ErpStockMoveItemQrSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockMoveItemQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 库存调拨项二维码 Service 接口
 *
 * @author 管理员
 */
public interface ErpStockMoveItemQrService {

    /**
     * 创建ERP 库存调拨项二维码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStockMoveItemQr(@Valid ErpStockMoveItemQrSaveReqVO createReqVO);

    /**
     * 更新ERP 库存调拨项二维码
     *
     * @param updateReqVO 更新信息
     */
    void updateStockMoveItemQr(@Valid ErpStockMoveItemQrSaveReqVO updateReqVO);

    /**
     * 删除ERP 库存调拨项二维码
     *
     * @param id 编号
     */
    void deleteStockMoveItemQr(Long id);

    /**
     * 获得ERP 库存调拨项二维码
     *
     * @param id 编号
     * @return ERP 库存调拨项二维码
     */
    ErpStockMoveItemQrDO getStockMoveItemQr(Long id);

    /**
     * 获得ERP 库存调拨项二维码分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 库存调拨项二维码分页
     */
    PageResult<ErpStockMoveItemQrDO> getStockMoveItemQrPage(ErpStockMoveItemQrPageReqVO pageReqVO);

}