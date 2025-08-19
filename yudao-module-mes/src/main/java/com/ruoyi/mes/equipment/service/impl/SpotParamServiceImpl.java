package com.ruoyi.mes.equipment.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.mes.equipment.domain.SpotParam;
import com.ruoyi.mes.equipment.mapper.SpotParamMapper;
import com.ruoyi.mes.equipment.service.SpotParamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SpotParamServiceImpl implements SpotParamService {
    @Autowired
    private SpotParamMapper spotParamMapper;

    @Override
    public int deleteByPrimaryKey(String id) {
        return spotParamMapper.deleteByPrimaryKey(Convert.toStrArray(id));
    }

    @Override
    public int insertSelective(SpotParam record) {
        return spotParamMapper.insertSelective(record);
    }

    @Override
    public SpotParam selectByPrimaryKey(Integer id) {
        return spotParamMapper.selectByPrimaryKey(id);
    }

    @Override
    public int updateByPrimaryKeySelective(SpotParam record) {
        return spotParamMapper.updateByPrimaryKeySelective(record);
    }

    /**
     * 数据展示
     *
     * @param spotParam
     * @return
     */
    @Override
    public List<SpotParam> selectSpotParamList(SpotParam spotParam) {
        return spotParamMapper.selectSpotParamList(spotParam);
    }

    /**
     * 展示设备id表单列表
     *
     * @param equIds
     * @return
     */
    @Override
    public List<SpotParam> selectSpotParamListByEquId(Integer equIds) {
        return spotParamMapper.selectSpotParamListByEquId(equIds);
    }
}
