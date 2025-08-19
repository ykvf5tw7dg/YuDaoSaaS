package com.ruoyi.mes.equipment.service;

import com.ruoyi.mes.equipment.domain.SpotCheck;
import com.ruoyi.mes.equipment.domain.SpotcheckConfig;

import java.util.List;

public interface SpotcheckConfigService {
    public List<SpotcheckConfig> selectSpotCheckConfigList(SpotcheckConfig spotcheckConfig);
    public SpotcheckConfig selectByPrimaryKey(Integer id);
    public int deleteByPrimaryKey(String id);
    public int insertSelective(SpotcheckConfig record);
    public int updateByPrimaryKeySelective(SpotcheckConfig record);

}
