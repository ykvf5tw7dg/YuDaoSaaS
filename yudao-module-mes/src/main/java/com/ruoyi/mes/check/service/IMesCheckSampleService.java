package com.ruoyi.mes.check.service;

import java.util.List;
import com.ruoyi.mes.check.domain.MesCheckSample;

/**
 * 抽样方案Service接口
 * 
 * @author robin
 * @date 2022-12-09
 */
public interface IMesCheckSampleService 
{
    /**
     * 查询抽样方案
     * 
     * @param id 抽样方案主键
     * @return 抽样方案
     */
    public MesCheckSample selectMesCheckSampleById(Long id);

    /**
     * 查询抽样方案列表
     * 
     * @param mesCheckSample 抽样方案
     * @return 抽样方案集合
     */
    public List<MesCheckSample> selectMesCheckSampleList(MesCheckSample mesCheckSample);

    /**
     * 新增抽样方案
     * 
     * @param mesCheckSample 抽样方案
     * @return 结果
     */
    public int insertMesCheckSample(MesCheckSample mesCheckSample);

    /**
     * 修改抽样方案
     * 
     * @param mesCheckSample 抽样方案
     * @return 结果
     */
    public int updateMesCheckSample(MesCheckSample mesCheckSample);

    /**
     * 批量删除抽样方案
     * 
     * @param ids 需要删除的抽样方案主键集合
     * @return 结果
     */
    public int deleteMesCheckSampleByIds(String ids);

    /**
     * 删除抽样方案信息
     * 
     * @param id 抽样方案主键
     * @return 结果
     */
    public int deleteMesCheckSampleById(Long id);
}
