package com.ruoyi.mes.equipment.service;

import com.ruoyi.mes.equipment.domain.RepairConfig;

import java.util.List;

public interface RepairConfigService {

    int deleteByPrimaryKey(String id);

    int insertSelective(RepairConfig record);

    RepairConfig selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(RepairConfig record);

    List<RepairConfig> selectRepairConfigList(RepairConfig repairConfig);
    /**
     * 一键审批
     * @param ids
     * @return
     */
    int updStatus(List<Integer> ids);

}
