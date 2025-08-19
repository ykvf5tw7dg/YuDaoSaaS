package com.ruoyi.mes.equipment.service.impl;

import cn.hutool.core.convert.Convert;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.mes.equipment.domain.SpotCheck;
import com.ruoyi.mes.equipment.domain.SpotcheckConfig;
import com.ruoyi.mes.equipment.mapper.SpotcheckConfigMapper;
import com.ruoyi.mes.equipment.service.SpotcheckConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SpotcheckConfigServiceImpl implements SpotcheckConfigService {
    @Autowired
    private SpotcheckConfigMapper spotcheckConfigMapper;


    @Override
    public List<SpotcheckConfig> selectSpotCheckConfigList(SpotcheckConfig spotcheckConfig) {
        return spotcheckConfigMapper.selectSpotCheckConfigList(spotcheckConfig);
    }

    @Override
    public SpotcheckConfig selectByPrimaryKey(Integer id) {
        return spotcheckConfigMapper.selectByPrimaryKey(id);
    }

    @Override
    public int deleteByPrimaryKey(String id) {
        return spotcheckConfigMapper.deleteByPrimaryKey(Convert.toStrArray(id));
    }


    @Override
    public int insertSelective(SpotcheckConfig record) {
        Integer equId = record.getEquId();
        if (spotcheckConfigMapper.selectByEquId(equId)==null){
            return spotcheckConfigMapper.insertSelective(record);
        }else {
            throw new ServiceException("点检设备重复配置");
        }

    }

    @Override
    public int updateByPrimaryKeySelective(SpotcheckConfig record) {
        return spotcheckConfigMapper.updateByPrimaryKeySelective(record);
    }
}
