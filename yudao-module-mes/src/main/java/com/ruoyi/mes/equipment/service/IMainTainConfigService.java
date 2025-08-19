package com.ruoyi.mes.equipment.service;

import com.ruoyi.mes.equipment.domain.MainTainConfig;

import java.util.List;

public interface IMainTainConfigService {
    public List<MainTainConfig> selectSpotCheckConfigList(MainTainConfig mainTainConfig);
    public MainTainConfig selectByPrimaryKey(Integer id);
    public int deleteByPrimaryKey(String id);
    public int insertSelective(MainTainConfig record);
    public int updateByPrimaryKeySelective(MainTainConfig record);

}
