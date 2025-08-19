package com.ruoyi.mes.equipment.mapper;

import com.ruoyi.mes.equipment.domain.MainTainConfig;

import java.util.List;

public interface MainTainConfigMapper {

    int deleteByPrimaryKey(String[] id);

    int insert(MainTainConfig record);

    int insertSelective(MainTainConfig record);

    MainTainConfig selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(MainTainConfig record);

    /**
     * 查询点检配置列表
     *
     * @param mainTainConfig 设备信息
     * @return 设备集合
     */
    List<MainTainConfig> selectMainTainConfigConfigList(MainTainConfig mainTainConfig);

}
