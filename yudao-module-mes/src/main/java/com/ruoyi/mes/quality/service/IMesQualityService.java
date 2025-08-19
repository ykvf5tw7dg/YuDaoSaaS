package com.ruoyi.mes.quality.service;



import com.ruoyi.mes.quality.domain.MesQuality;

import java.util.List;

/**
 * 加工任务Service接口
 * 
 * @author robin
 * @date 2022-03-21
 */
public interface IMesQualityService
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
     * @param MesQuality 加工任务
     * @return 加工任务集合
     */
    public List<MesQuality> selectMesQualityList(MesQuality MesQuality);

    /**
     * 新增加工任务
     * 
     * @param MesQuality 加工任务
     * @return 结果
     */
    public int insertMesQuality(MesQuality MesQuality);

    /**
     * 修改加工任务
     * 
     * @param MesQuality 加工任务
     * @return 结果
     */
    public int updateMesQuality(MesQuality MesQuality);

    /**
     * 批量删除加工任务
     * 
     * @param ids 需要删除的加工任务主键集合
     * @return 结果
     */
    public int deleteMesQualityByIds(String ids);

    /**
     * 删除加工任务信息
     * 
     * @param id 加工任务主键
     * @return 结果
     */
    public int deleteMesQualityById(Long id);
}
