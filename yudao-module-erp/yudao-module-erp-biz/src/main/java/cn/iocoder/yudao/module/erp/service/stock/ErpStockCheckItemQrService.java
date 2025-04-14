package cn.iocoder.yudao.module.erp.service.stock;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockCheckItemQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockCheckItemQrSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockCheckItemQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 库存盘点项二维码 Service 接口
 *
 * @author 管理员
 */
public interface ErpStockCheckItemQrService {

    /**
     * 创建ERP 库存盘点项二维码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createStockCheckItemQr(@Valid ErpStockCheckItemQrSaveReqVO createReqVO);

    /**
     * 更新ERP 库存盘点项二维码
     *
     * @param updateReqVO 更新信息
     */
    void updateStockCheckItemQr(@Valid ErpStockCheckItemQrSaveReqVO updateReqVO);

    /**
     * 删除ERP 库存盘点项二维码
     *
     * @param id 编号
     */
    void deleteStockCheckItemQr(Integer id);

    /**
     * 获得ERP 库存盘点项二维码
     *
     * @param id 编号
     * @return ERP 库存盘点项二维码
     */
    ErpStockCheckItemQrDO getStockCheckItemQr(Integer id);

    /**
     * 获得ERP 库存盘点项二维码分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 库存盘点项二维码分页
     */
    PageResult<ErpStockCheckItemQrDO> getStockCheckItemQrPage(ErpStockCheckItemQrPageReqVO pageReqVO);

}