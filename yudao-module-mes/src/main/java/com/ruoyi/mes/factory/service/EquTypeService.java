package com.ruoyi.mes.factory.service;

import com.ruoyi.mes.factory.domain.EquType;

import java.util.List;

public interface EquTypeService {

    List<EquType> selectEquTypeList(EquType equType);

    EquType selectEquTypeById(Long id);

    int insertEquType(EquType equType);

    int updateEquType(EquType equType);

    int deleteEquTypeById(Long id);

    int deleteEquTypeByIds(String ids);

}
