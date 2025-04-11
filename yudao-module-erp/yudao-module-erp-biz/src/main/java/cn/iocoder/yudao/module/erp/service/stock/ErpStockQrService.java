package cn.iocoder.yudao.module.erp.service.stock;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockItemQrByProductIdRespVo;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockOutItemsQrRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockQrPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock.ErpStockQrSaveReqVO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpStockQrDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import java.util.List;

/**
 * ERP 产品库存二维码 Service 接口
 *
 * @author 管理员
 */
public interface ErpStockQrService {

    /**
     * 创建ERP 产品库存二维码
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStockQr(@Valid ErpStockQrSaveReqVO createReqVO);

    /**
     * 更新ERP 产品库存二维码
     *
     * @param updateReqVO 更新信息
     */
    void updateStockQr(@Valid ErpStockQrSaveReqVO updateReqVO);

    /**
     * 删除ERP 产品库存二维码
     *
     * @param id 编号
     */
    void deleteStockQr(Long id);

    /**
     * 获得ERP 产品库存二维码
     *
     * @param id 编号
     * @return ERP 产品库存二维码
     */
    ErpStockQrDO getStockQr(Long id);

    /**
     * 获得ERP 产品库存二维码分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 产品库存二维码分页
     */
    PageResult<ErpStockQrDO> getStockQrPage(ErpStockQrPageReqVO pageReqVO);

    List<ErpStockOutItemsQrRespVO> getStockInItemsQrByItemsId(ErpStockItemQrByProductIdRespVo vo);
}