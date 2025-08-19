package com.ruoyi.mes.task.service;

import java.util.List;
import com.ruoyi.mes.task.domain.MesTaskLog;

/**
 * 任务日志Service接口
 * 
 * @author robin
 * @date 2023-03-27
 */
public interface IMesTaskLogService 
{
    /**
     * 查询任务日志
     * 
     * @param id 任务日志主键
     * @return 任务日志
     */
    public MesTaskLog selectMesTaskLogById(Long id);

    /**
     * 查询任务日志列表
     * 
     * @param mesTaskLog 任务日志
     * @return 任务日志集合
     */
    public List<MesTaskLog> selectMesTaskLogList(MesTaskLog mesTaskLog);

    /**
     * 新增任务日志
     * 
     * @param mesTaskLog 任务日志
     * @return 结果
     */
    public int insertMesTaskLog(MesTaskLog mesTaskLog);

    /**
     * 修改任务日志
     * 
     * @param mesTaskLog 任务日志
     * @return 结果
     */
    public int updateMesTaskLog(MesTaskLog mesTaskLog);

    /**
     * 批量删除任务日志
     * 
     * @param ids 需要删除的任务日志主键集合
     * @return 结果
     */
    public int deleteMesTaskLogByIds(String ids);

    /**
     * 删除任务日志信息
     * 
     * @param id 任务日志主键
     * @return 结果
     */
    public int deleteMesTaskLogById(Long id);
}
