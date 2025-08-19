package com.ruoyi.mes.equipment.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.equipment.domain.RepairConfig;
import com.ruoyi.mes.equipment.mapper.RepairConfigMapper;
import com.ruoyi.mes.equipment.service.RepairConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class RepairConfigServiceImpl implements RepairConfigService {
    @Autowired
    private RepairConfigMapper repairConfigMapper;

    @Override
    public int deleteByPrimaryKey(String ids) {
        return repairConfigMapper.deleteByPrimaryKey(Convert.toStrArray(ids));
    }

    @Override
    public int insertSelective(RepairConfig record) {
        return repairConfigMapper.insertSelective(record);
    }

    @Override
    public RepairConfig selectByPrimaryKey(Integer id) {
        return repairConfigMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(RepairConfig record) {
        return repairConfigMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public List<RepairConfig> selectRepairConfigList(RepairConfig repairConfig) {
        return repairConfigMapper.selectRepairConfigList(repairConfig);
    }

    /**
     * 一键审批
     *
     * @param ids
     * @return
     */
    @Override
    public int updStatus(List<Integer> ids) {
        return repairConfigMapper.updStatus(ids);
    }
}
