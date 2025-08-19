package com.ruoyi.mes.quality.mapper;

import com.ruoyi.mes.quality.domain.MesQuality;

import java.util.List;

/**
 * 加工任务Mapper接口
 * 
 * @author robin
 * @date 2022-03-21
 */
public interface MesQualityMapper
{
    /**
     * 查询加工任务
     * 
     * @param id 加工任务主键
     * @return 加工任务
     */
    public MesQuality selectMesQualityById(Long id);

    /**
     * 查询加工任务列表
     * 
     * @param mesTask 加工任务
     * @return 加工任务集合
     */
    public List<MesQuality> selectMesQualityList(MesQuality mesTask);

    /**
     * 新增加工任务
     * 
     * @param mesTask 加工任务
     * @return 结果
     */
    public int insertMesQuality(MesQuality mesTask);

    /**
     * 修改加工任务
     * 
     * @param mesTask 加工任务
     * @return 结果
     */
    public int updateMesQuality(MesQuality mesTask);

    /**
     * 删除加工任务
     * 
     * @param id 加工任务主键
     * @return 结果
     */
    public int deleteMesQualityById(Long id);

    /**
     * 批量删除加工任务
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesQualityByIds(String[] ids);
}
