package com.ruoyi.mes.equipment.mapper;

import com.ruoyi.mes.equipment.domain.SpotScheme;

import java.util.List;

public interface SpotSchemeMapper {
    int deleteByPrimaryKey(String[]  id);

    int insertSelective(SpotScheme record);

    SpotScheme selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(SpotScheme record);

    List<SpotScheme> selectSpotSchemeList(SpotScheme spotScheme);
    List<SpotScheme> selectSpotSchemeListByEquId(Integer equIds);

}
