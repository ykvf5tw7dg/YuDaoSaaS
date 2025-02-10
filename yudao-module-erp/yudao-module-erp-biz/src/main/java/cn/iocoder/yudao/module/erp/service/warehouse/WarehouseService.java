package cn.iocoder.yudao.module.erp.service.warehouse;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.warehouse.ErpWarehousePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.warehouse.ErpWarehouseSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.warehouse.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpWarehouseDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.warehouse.WarehouseLocationDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import jakarta.validation.Valid;

/**
 * ERP 仓库 Service 接口
 *
 * @author Panda
 */
public interface WarehouseService {

    /**
     * 创建ERP 仓库
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWarehouse(@Valid ErpWarehouseSaveReqVO createReqVO);

    /**
     * 更新ERP 仓库
     *
     * @param updateReqVO 更新信息
     */
    void updateWarehouse(@Valid ErpWarehouseSaveReqVO updateReqVO);

    /**
     * 删除ERP 仓库
     *
     * @param id 编号
     */
    void deleteWarehouse(Long id);

    /**
     * 获得ERP 仓库
     *
     * @param id 编号
     * @return ERP 仓库
     */
    ErpWarehouseDO getWarehouse(Long id);

    /**
     * 获得ERP 仓库分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 仓库分页
     */
    PageResult<ErpWarehouseDO> getWarehousePage(ErpWarehousePageReqVO pageReqVO);

    // ==================== 子表（ERP 仓库货位） ====================


    /**
     * 获得ERP 仓库货位分页
     *
     * @param pageReqVO 分页查询
     * @param warehouseId 仓库编号
     * @return ERP 仓库货位分页
     */
    PageResult<WarehouseLocationDO> getWarehouseLocationPage(PageParam pageReqVO, Long warehouseId);

    /**
     * 创建ERP 仓库货位
     *
     * @param warehouseLocation 创建信息
     * @return 编号
     */
    Long createWarehouseLocation(@Valid WarehouseLocationDO warehouseLocation);

    /**
     * 更新ERP 仓库货位
     *
     * @param warehouseLocation 更新信息
     */
    void updateWarehouseLocation(@Valid WarehouseLocationDO warehouseLocation);

    /**
     * 删除ERP 仓库货位
     *
     * @param id 编号
     */
    void deleteWarehouseLocation(Long id);

	/**
	 * 获得ERP 仓库货位
	 *
	 * @param id 编号
     * @return ERP 仓库货位
	 */
    WarehouseLocationDO getWarehouseLocation(Long id);

}