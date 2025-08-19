package com.ruoyi.mes.task.service;

import java.util.List;
import com.ruoyi.mes.task.domain.MesTask;
import com.ruoyi.mes.task.domain.MesTaskLog;

/**
 * 加工任务Service接口
 * 
 * @author robin
 * @date 2022-03-21
 */
public interface IMesTaskService 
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
     * 批量删除加工任务
     * 
     * @param ids 需要删除的加工任务主键集合
     * @return 结果
     */
    public int deleteMesTaskByIds(String ids);

    /**
     * 删除加工任务信息
     * 
     * @param id 加工任务主键
     * @return 结果
     */
    public int deleteMesTaskById(Long id);

    /**
     * 修改加工任务
     *
     * @param mesTaskLog 加工任务
     * @return 结果
     */
    public int updateMesTask4Log(MesTaskLog mesTaskLog);



    public int addOrderSave(MesTask mesTask);

}
