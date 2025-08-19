package com.ruoyi.mes.equipment.mapper;

import com.ruoyi.mes.equipment.domain.SpotCheck;
import com.ruoyi.mes.equipment.domain.SpotcheckConfig;

import java.util.List;

public interface SpotcheckConfigMapper {
    int deleteByPrimaryKey(String[] id);

    int insert(SpotcheckConfig record);

    int insertSelective(SpotcheckConfig record);

    SpotcheckConfig selectByPrimaryKey(Integer id);
    SpotcheckConfig selectByEquId(Integer equId);

    int updateByPrimaryKeySelective(SpotcheckConfig record);

    int updateByPrimaryKey(SpotcheckConfig record);
    /**
     * 查询点检配置列表
     *
     * @param spotCheck 设备信息
     * @return 设备集合
     */
    List<SpotcheckConfig> selectSpotCheckConfigList(SpotcheckConfig spotCheck);

}
