package com.ruoyi.mes.equipment.mapper;

import com.ruoyi.mes.equipment.domain.RepairConfig;

import java.util.List;

public interface RepairConfigMapper {
    int deleteByPrimaryKey(String[] id);

    int insertSelective(RepairConfig record);

    RepairConfig selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(RepairConfig record);

    List<RepairConfig> selectRepairConfigList(RepairConfig repairConfig);
    int updStatus(List<Integer> ids);
}
