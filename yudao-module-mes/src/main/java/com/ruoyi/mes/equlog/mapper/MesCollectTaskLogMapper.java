package com.ruoyi.mes.equlog.mapper;

import java.util.List;
import com.ruoyi.mes.equlog.domain.MesCollectTaskLog;

/**
 * 采集任务日志Mapper接口
 * 
 * @author robin
 * @date 2023-04-27
 */
public interface MesCollectTaskLogMapper 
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
     * 删除采集任务日志
     * 
     * @param id 采集任务日志主键
     * @return 结果
     */
    public int deleteMesCollectTaskLogById(Long id);

    /**
     * 批量删除采集任务日志
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesCollectTaskLogByIds(String[] ids);
}
