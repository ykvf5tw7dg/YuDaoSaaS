package com.ruoyi.mes.check.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.check.mapper.MesCheckSampleMapper;
import com.ruoyi.mes.check.domain.MesCheckSample;
import com.ruoyi.mes.check.service.IMesCheckSampleService;
import com.ruoyi.common.core.text.Convert;

/**
 * 抽样方案Service业务层处理
 * 
 * @author robin
 * @date 2022-12-09
 */
@Service
public class MesCheckSampleServiceImpl implements IMesCheckSampleService 
{
    @Autowired
    private MesCheckSampleMapper mesCheckSampleMapper;

    /**
     * 查询抽样方案
     * 
     * @param id 抽样方案主键
     * @return 抽样方案
     */
    @Override
    public MesCheckSample selectMesCheckSampleById(Long id)
    {
        return mesCheckSampleMapper.selectMesCheckSampleById(id);
    }

    /**
     * 查询抽样方案列表
     * 
     * @param mesCheckSample 抽样方案
     * @return 抽样方案
     */
    @Override
    public List<MesCheckSample> selectMesCheckSampleList(MesCheckSample mesCheckSample)
    {
        return mesCheckSampleMapper.selectMesCheckSampleList(mesCheckSample);
    }

    /**
     * 新增抽样方案
     * 
     * @param mesCheckSample 抽样方案
     * @return 结果
     */
    @Override
    public int insertMesCheckSample(MesCheckSample mesCheckSample)
    {
        mesCheckSample.setCreateBy(ShiroUtils.getLoginName());
        mesCheckSample.setCreateTime(DateUtils.getNowDate());
        return mesCheckSampleMapper.insertMesCheckSample(mesCheckSample);
    }

    /**
     * 修改抽样方案
     * 
     * @param mesCheckSample 抽样方案
     * @return 结果
     */
    @Override
    public int updateMesCheckSample(MesCheckSample mesCheckSample)
    {
        mesCheckSample.setUpdateBy(ShiroUtils.getLoginName());
        mesCheckSample.setUpdateTime(DateUtils.getNowDate());
        return mesCheckSampleMapper.updateMesCheckSample(mesCheckSample);
    }

    /**
     * 批量删除抽样方案
     * 
     * @param ids 需要删除的抽样方案主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckSampleByIds(String ids)
    {
        return mesCheckSampleMapper.deleteMesCheckSampleByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除抽样方案信息
     * 
     * @param id 抽样方案主键
     * @return 结果
     */
    @Override
    public int deleteMesCheckSampleById(Long id)
    {
        return mesCheckSampleMapper.deleteMesCheckSampleById(id);
    }
}
