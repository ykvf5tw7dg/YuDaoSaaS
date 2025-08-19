package com.ruoyi.mes.check.mapper;

import com.ruoyi.mes.check.domain.MesCheckLog;

import java.util.List;

/**
 * 任务日志Mapper接口
 * 
 * @author robin
 * @date 2023-03-27
 */
public interface MesCheckLogMapper
{
    /**
     * 查询任务日志
     * 
     * @param id 任务日志主键
     * @return 任务日志
     */
    public MesCheckLog selectMesCheckLogById(Long id);

    /**
     * 查询任务日志列表
     * 
     * @param mesTaskLog 任务日志
     * @return 任务日志集合
     */
    public List<MesCheckLog> selectMesCheckLogList(MesCheckLog mesTaskLog);

    /**
     * 新增任务日志
     * 
     * @param mesTaskLog 任务日志
     * @return 结果
     */
    public int insertMesCheckLog(MesCheckLog mesTaskLog);

    /**
     * 修改任务日志
     * 
     * @param mesTaskLog 任务日志
     * @return 结果
     */
    public int updateMesCheckLog(MesCheckLog mesTaskLog);

    /**
     * 删除任务日志
     * 
     * @param id 任务日志主键
     * @return 结果
     */
    public int deleteMesCheckLogById(Long id);

    /**
     * 批量删除任务日志
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesCheckLogByIds(String[] ids);
}
