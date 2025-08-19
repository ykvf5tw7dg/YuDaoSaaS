package com.ruoyi.mes.equipment.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.equipment.domain.MainTainConfig;
import com.ruoyi.mes.equipment.mapper.MainTainConfigMapper;
import com.ruoyi.mes.equipment.service.IMainTainConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MainTainConfigServiceImpl implements IMainTainConfigService {
    @Autowired
    private MainTainConfigMapper mapper;

    @Override
    public List<MainTainConfig> selectSpotCheckConfigList(MainTainConfig mainTainConfig) {
        return mapper.selectMainTainConfigConfigList(mainTainConfig);
    }

    @Override
    public MainTainConfig selectByPrimaryKey(Integer id) {
        return mapper.selectByPrimaryKey(id);
    }

    @Override
    public int deleteByPrimaryKey(String id) {
        return mapper.deleteByPrimaryKey(Convert.toStrArray(id));
    }

    @Override
    public int insertSelective(MainTainConfig record) {
        return mapper.insertSelective(record);
    }

    @Override
    public int updateByPrimaryKeySelective(MainTainConfig record) {
        return mapper.updateByPrimaryKeySelective(record);
    }
}
