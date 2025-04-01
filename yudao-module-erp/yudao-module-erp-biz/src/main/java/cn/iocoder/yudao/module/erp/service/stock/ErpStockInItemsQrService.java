package cn.iocoder.yudao.module.erp.service.stock;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockInItemsQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockInItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockInItemsQrSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockInItemsQrDO;
import jakarta.validation.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * ERP 其它入库项二维码 Service 接口
 *
 * @author 管理员
 */
public interface ErpStockInItemsQrService {

    /**
     * 创建ERP 其它入库项二维码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStockInItemsQr(@Valid ErpStockInItemsQrSaveReqVO createReqVO);

    /**
     * 更新ERP 其它入库项二维码
     *
     * @param updateReqVO 更新信息
     */
    void updateStockInItemsQr(@Valid ErpStockInItemsQrSaveReqVO updateReqVO);

    /**
     * 删除ERP 其它入库项二维码
     *
     * @param id 编号
     */
    void deleteStockInItemsQr(Long id);

    /**
     * 获得ERP 其它入库项二维码
     *
     * @param id 编号
     * @return ERP 其它入库项二维码
     */
    ErpStockInItemsQrDO getStockInItemsQr(Long id);

    /**
     * 获得ERP 其它入库项二维码分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 其它入库项二维码分页
     */
    PageResult<ErpStockInItemsQrDO> getStockInItemsQrPage(ErpStockInItemsQrPageReqVO pageReqVO);

    List<ErpStockInItemsQrRespVO> getStockInItemsQrByItemsId(Long itemsId);
}