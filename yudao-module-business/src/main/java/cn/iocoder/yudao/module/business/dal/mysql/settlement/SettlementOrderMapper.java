package cn.iocoder.yudao.module.business.dal.mysql.settlement;

import org.apache.ibatis.annotations.Mapper;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.business.dal.dataobject.settlement.SettlementOrderDO;

@Mapper
public interface SettlementOrderMapper extends BaseMapperX<SettlementOrderDO> {
    
}
