package cn.iocoder.yudao.module.erp.service.warehouse;

import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.warehouse.ErpWarehousePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.stock.vo.warehouse.ErpWarehouseSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.stock.ErpWarehouseDO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import cn.iocoder.yudao.module.erp.dal.dataobject.warehouse.WarehouseLocationDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.stock.ErpWarehouseMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.warehouse.WarehouseLocationMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 仓库 Service 实现类
 *
 * @author Panda
 */
@Service
@Validated
public class WarehouseServiceImpl implements WarehouseService {

    @Resource
    private ErpWarehouseMapper warehouseMapper;
    @Resource
    private WarehouseLocationMapper warehouseLocationMapper;

    @Override
    public Long createWarehouse(ErpWarehouseSaveReqVO createReqVO) {
        // 插入
        ErpWarehouseDO warehouse = BeanUtils.toBean(createReqVO, ErpWarehouseDO.class);
        warehouseMapper.insert(warehouse);
        // 返回
        return warehouse.getId();
    }

    @Override
    public void updateWarehouse(ErpWarehouseSaveReqVO updateReqVO) {
        // 校验存在
        validateWarehouseExists(updateReqVO.getId());
        // 更新
        ErpWarehouseDO updateObj = BeanUtils.toBean(updateReqVO, ErpWarehouseDO.class);
        warehouseMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteWarehouse(Long id) {
        // 校验存在
        validateWarehouseExists(id);
        // 删除
        warehouseMapper.deleteById(id);

        // 删除子表
        deleteWarehouseLocationByWarehouseId(id);
    }

    private void validateWarehouseExists(Long id) {
        if (warehouseMapper.selectById(id) == null) {
            throw exception(WAREHOUSE_NOT_EXISTS);
        }
    }

    @Override
    public ErpWarehouseDO getWarehouse(Long id) {
        return warehouseMapper.selectById(id);
    }

    @Override
    public PageResult<ErpWarehouseDO> getWarehousePage(ErpWarehousePageReqVO pageReqVO) {
        return warehouseMapper.selectPage(pageReqVO);
    }

    // ==================== 子表（ERP 仓库货位） ====================

    @Override
    public PageResult<WarehouseLocationDO> getWarehouseLocationPage(PageParam pageReqVO, Long warehouseId) {
        return warehouseLocationMapper.selectPage(pageReqVO, warehouseId);
    }

    @Override
    public Long createWarehouseLocation(WarehouseLocationDO warehouseLocation) {
        warehouseLocationMapper.insert(warehouseLocation);
        return warehouseLocation.getId();
    }

    @Override
    public void updateWarehouseLocation(WarehouseLocationDO warehouseLocation) {
        // 校验存在
        validateWarehouseLocationExists(warehouseLocation.getId());
        // 更新
        warehouseLocation.setUpdater(null).setUpdateTime(null); // 解决更新情况下：updateTime 不更新
        warehouseLocationMapper.updateById(warehouseLocation);
    }

    @Override
    public void deleteWarehouseLocation(Long id) {
        // 校验存在
        validateWarehouseLocationExists(id);
        // 删除
        warehouseLocationMapper.deleteById(id);
    }

    @Override
    public WarehouseLocationDO getWarehouseLocation(Long id) {
        return warehouseLocationMapper.selectById(id);
    }

    private void validateWarehouseLocationExists(Long id) {
        if (warehouseLocationMapper.selectById(id) == null) {
            throw exception(WAREHOUSE_LOCATION_NOT_EXISTS);
        }
    }

    private void deleteWarehouseLocationByWarehouseId(Long warehouseId) {
        warehouseLocationMapper.deleteByWarehouseId(warehouseId);
    }

}