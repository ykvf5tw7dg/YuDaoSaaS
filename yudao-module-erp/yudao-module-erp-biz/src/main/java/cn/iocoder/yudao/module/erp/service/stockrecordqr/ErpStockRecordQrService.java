package cn.iocoder.yudao.module.erp.service.stockrecordqr;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockRecordQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockRecordQrSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.stockrecordqr.ErpStockRecordQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 产品库存明细二维码 Service 接口
 *
 * @author 管理员
 */
public interface ErpStockRecordQrService {

    /**
     * 创建ERP 产品库存明细二维码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStockRecordQr(@Valid ErpStockRecordQrSaveReqVO createReqVO);

    /**
     * 更新ERP 产品库存明细二维码
     *
     * @param updateReqVO 更新信息
     */
    void updateStockRecordQr(@Valid ErpStockRecordQrSaveReqVO updateReqVO);

    /**
     * 删除ERP 产品库存明细二维码
     *
     * @param id 编号
     */
    void deleteStockRecordQr(Long id);

    /**
     * 获得ERP 产品库存明细二维码
     *
     * @param id 编号
     * @return ERP 产品库存明细二维码
     */
    ErpStockRecordQrDO getStockRecordQr(Long id);

    /**
     * 获得ERP 产品库存明细二维码分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 产品库存明细二维码分页
     */
    PageResult<ErpStockRecordQrDO> getStockRecordQrPage(ErpStockRecordQrPageReqVO pageReqVO);

}