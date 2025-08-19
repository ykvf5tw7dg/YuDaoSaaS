package com.ruoyi.mes.quality.service.impl;

import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.mes.quality.domain.MesQuality;
import com.ruoyi.mes.quality.mapper.MesQualityMapper;
import com.ruoyi.mes.quality.service.IMesQualityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 加工任务Service业务层处理
 * 
 * @author robin
 * @date 2022-03-21
 */
@Service
public class MesQualityServiceImpl implements IMesQualityService
{
    @Autowired
    private MesQualityMapper mesQualityMapper;

    /**
     * 查询加工任务
     * 
     * @param id 加工任务主键
     * @return 加工任务
     */
    @Override
    public MesQuality selectMesQualityById(Long id)
    {
        return mesQualityMapper.selectMesQualityById(id);
    }

    /**
     * 查询加工任务列表
     * 
     * @param mesQuality 加工任务
     * @return 加工任务
     */
    @Override
    public List<MesQuality> selectMesQualityList(MesQuality mesQuality)
    {
        return mesQualityMapper.selectMesQualityList(mesQuality);
    }

    /**
     * 新增加工任务
     * 
     * @param mesQuality 加工任务
     * @return 结果
     */
    @Override
    public int insertMesQuality(MesQuality mesQuality)
    {
        mesQuality.setCreateTime(DateUtils.getNowDate());
        return mesQualityMapper.insertMesQuality(mesQuality);
    }

    /**
     * 修改加工任务
     * 
     * @param mesQuality 加工任务
     * @return 结果
     */
    @Override
    public int updateMesQuality(MesQuality mesQuality)
    {
        mesQuality.setUpdateTime(DateUtils.getNowDate());
        return mesQualityMapper.updateMesQuality(mesQuality);
    }

    /**
     * 批量删除加工任务
     * 
     * @param ids 需要删除的加工任务主键
     * @return 结果
     */
    @Override
    public int deleteMesQualityByIds(String ids)
    {
        return mesQualityMapper.deleteMesQualityByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除加工任务信息
     * 
     * @param id 加工任务主键
     * @return 结果
     */
    @Override
    public int deleteMesQualityById(Long id)
    {
        return mesQualityMapper.deleteMesQualityById(id);
    }
}
