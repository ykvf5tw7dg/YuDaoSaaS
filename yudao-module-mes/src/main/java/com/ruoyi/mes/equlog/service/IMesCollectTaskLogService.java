package com.ruoyi.mes.equlog.service;

import java.util.List;
import com.ruoyi.mes.equlog.domain.MesCollectTaskLog;

/**
 * 采集任务日志Service接口
 * 
 * @author robin
 * @date 2023-04-27
 */
public interface IMesCollectTaskLogService 
{
    /**
     * 查询采集任务日志
     * 
     * @param id 采集任务日志主键
     * @return 采集任务日志
     */
    public MesCollectTaskLog selectMesCollectTaskLogById(Long id);

    /**
     * 查询采集任务日志列表
     * 
     * @param mesCollectTaskLog 采集任务日志
     * @return 采集任务日志集合
     */
    public List<MesCollectTaskLog> selectMesCollectTaskLogList(MesCollectTaskLog mesCollectTaskLog);

    /**
     * 新增采集任务日志
     * 
     * @param mesCollectTaskLog 采集任务日志
     * @return 结果
     */
    public int insertMesCollectTaskLog(MesCollectTaskLog mesCollectTaskLog);

    /**
     * 修改采集任务日志
     * 
     * @param mesCollectTaskLog 采集任务日志
     * @return 结果
     */
    public int updateMesCollectTaskLog(MesCollectTaskLog mesCollectTaskLog);

    /**
     * 批量删除采集任务日志
     * 
     * @param ids 需要删除的采集任务日志主键集合
     * @return 结果
     */
    public int deleteMesCollectTaskLogByIds(String ids);

    /**
     * 删除采集任务日志信息
     * 
     * @param id 采集任务日志主键
     * @return 结果
     */
    public int deleteMesCollectTaskLogById(Long id);
}
