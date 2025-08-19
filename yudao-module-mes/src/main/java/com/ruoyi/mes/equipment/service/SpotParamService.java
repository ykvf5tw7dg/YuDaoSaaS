package com.ruoyi.mes.equipment.service;

import com.ruoyi.mes.equipment.domain.SpotParam;

import java.util.List;

public interface SpotParamService {

    int deleteByPrimaryKey(String id);

    int insertSelective(SpotParam record);

    SpotParam selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(SpotParam record);

    /**
     * 数据展示
     * @param spotParam
     * @return
     */
    List<SpotParam> selectSpotParamList(SpotParam spotParam);

    /**
     * 展示设备id表单列表
     * @param equIds
     * @return
     */
    List<SpotParam> selectSpotParamListByEquId(Integer equIds);

}
