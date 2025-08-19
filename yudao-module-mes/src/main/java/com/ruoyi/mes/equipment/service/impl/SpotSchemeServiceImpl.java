package com.ruoyi.mes.equipment.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.equipment.domain.SpotScheme;
import com.ruoyi.mes.equipment.mapper.SpotSchemeMapper;
import com.ruoyi.mes.equipment.service.SpotSchemeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SpotSchemeServiceImpl implements SpotSchemeService {
    @Autowired
    private SpotSchemeMapper spotSchemeMapper;

    @Override
    public int deleteByPrimaryKey(String id) {
        return spotSchemeMapper.deleteByPrimaryKey(Convert.toStrArray(id));
    }

    @Override
    public int insertSelective(SpotScheme record) {
        return spotSchemeMapper.insertSelective(record);
    }

    @Override
    public SpotScheme selectByPrimaryKey(Integer id) {
        return spotSchemeMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(SpotScheme record) {
        return spotSchemeMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public List<SpotScheme> selectSpotSchemeList(SpotScheme spotScheme) {
        return spotSchemeMapper.selectSpotSchemeList(spotScheme);
    }

    @Override
    public List<SpotScheme> selectSpotSchemeListByEquId(Integer equIds) {
        return spotSchemeMapper.selectSpotSchemeListByEquId(equIds);
    }
}
