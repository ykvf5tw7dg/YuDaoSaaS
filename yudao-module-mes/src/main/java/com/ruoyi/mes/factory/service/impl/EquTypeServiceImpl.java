package com.ruoyi.mes.factory.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.factory.domain.EquType;
import com.ruoyi.mes.factory.mapper.EquTypeMapper;
import com.ruoyi.mes.factory.service.EquTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class EquTypeServiceImpl implements EquTypeService {

    @Autowired
    private EquTypeMapper equTypeMapper;

    @Override
    public List<EquType> selectEquTypeList(EquType equType) {
        return equTypeMapper.selectEquTypeList(equType);
    }

    @Override
    public EquType selectEquTypeById(Long id) {
        return equTypeMapper.selectEquTypeById(id);
    }

    @Override
    public int insertEquType(EquType equType) {
        return equTypeMapper.insertEquType(equType);
    }

    @Override
    public int updateEquType(EquType equType) {
        return equTypeMapper.updateEquType(equType);
    }

    @Override
    public int deleteEquTypeById(Long id) {
        return equTypeMapper.deleteEquTypeById(id);
    }

    @Override
    public int deleteEquTypeByIds(String ids) {
        String[] strArray = Convert.toStrArray(ids);
        return equTypeMapper.deleteEquTypeByIds(strArray);
    }
}
