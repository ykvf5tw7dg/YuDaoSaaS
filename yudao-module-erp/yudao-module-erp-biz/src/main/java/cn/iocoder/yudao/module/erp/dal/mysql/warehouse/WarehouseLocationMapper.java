package cn.iocoder.yudao.module.erp.dal.mysql.warehouse;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.warehouse.WarehouseLocationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 仓库货位 Mapper
 *
 * @author Panda
 */
@Mapper
public interface WarehouseLocationMapper extends BaseMapperX<WarehouseLocationDO> {

    default PageResult<WarehouseLocationDO> selectPage(PageParam reqVO, Long warehouseId) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WarehouseLocationDO>()
            .eq(WarehouseLocationDO::getWarehouseId, warehouseId)
            .orderByDesc(WarehouseLocationDO::getId));
    }

    default int deleteByWarehouseId(Long warehouseId) {
        return delete(WarehouseLocationDO::getWarehouseId, warehouseId);
    }

}