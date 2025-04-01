package cn.iocoder.yudao.module.erp.service.stock;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockOutItemsQrDO;
import jakarta.validation.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 其它出库项二维码 Service 接口
 *
 * @author 管理员
 */
public interface ErpStockOutItemsQrService {

    /**
     * 创建ERP 其它出库项二维码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStockOutItemsQr(@Valid ErpStockOutItemsQrSaveReqVO createReqVO);

    /**
     * 更新ERP 其它出库项二维码
     *
     * @param updateReqVO 更新信息
     */
    void updateStockOutItemsQr(@Valid ErpStockOutItemsQrSaveReqVO updateReqVO);

    /**
     * 删除ERP 其它出库项二维码
     *
     * @param id 编号
     */
    void deleteStockOutItemsQr(Long id);

    /**
     * 获得ERP 其它出库项二维码
     *
     * @param id 编号
     * @return ERP 其它出库项二维码
     */
    ErpStockOutItemsQrDO getStockOutItemsQr(Long id);

    /**
     * 获得ERP 其它出库项二维码分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 其它出库项二维码分页
     */
    PageResult<ErpStockOutItemsQrDO> getStockOutItemsQrPage(ErpStockOutItemsQrPageReqVO pageReqVO);

    List<ErpStockOutItemsQrRespVO> getStockOutItemsQrByItemsId(Long itemsId);
}