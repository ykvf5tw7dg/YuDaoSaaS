package com.ruoyi.mes.task.mapper;

import java.util.List;
import com.ruoyi.mes.task.domain.MesTask;

/**
 * 加工任务Mapper接口
 * 
 * @author robin
 * @date 2022-03-21
 */
public interface MesTaskMapper 
{
    /**
     * 查询加工任务
     * 
     * @param id 加工任务主键
     * @return 加工任务
     */
    public MesTask selectMesTaskById(Long id);

    /**
     * 查询加工任务列表
     * 
     * @param mesTask 加工任务
     * @return 加工任务集合
     */
    public List<MesTask> selectMesTaskList(MesTask mesTask);

    /**
     * 新增加工任务
     * 
     * @param mesTask 加工任务
     * @return 结果
     */
    public int insertMesTask(MesTask mesTask);

    /**
     * 修改加工任务
     * 
     * @param mesTask 加工任务
     * @return 结果
     */
    public int updateMesTask(MesTask mesTask);

    /**
     * 删除加工任务
     * 
     * @param id 加工任务主键
     * @return 结果
     */
    public int deleteMesTaskById(Long id);

    /**
     * 批量删除加工任务
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesTaskByIds(String[] ids);


    public int updateTaskByOrderCode(MesTask task);


    public int updateTaskByLineAndSaleCode(MesTask task);

    public int updateMesTaskByCode(MesTask mesTask);

}
