package com.ruoyi.mes.check.service;

import com.ruoyi.mes.check.domain.MesCheckLog;

import java.util.List;

/**
 * 任务日志Service接口
 * 
 * @author robin
 * @date 2023-03-27
 */
public interface IMesCheckLogService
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
     * @param mesCheckLog 任务日志
     * @return 任务日志集合
     */
    public List<MesCheckLog> selectMesCheckLogList(MesCheckLog mesCheckLog);

    /**
     * 新增任务日志
     * 
     * @param mesCheckLog 任务日志
     * @return 结果
     */
    public int insertMesCheckLog(MesCheckLog mesCheckLog);

    /**
     * 修改任务日志
     * 
     * @param mesCheckLog 任务日志
     * @return 结果
     */
    public int updateMesCheckLog(MesCheckLog mesCheckLog);

    /**
     * 批量删除任务日志
     * 
     * @param ids 需要删除的任务日志主键集合
     * @return 结果
     */
    public int deleteMesCheckLogByIds(String ids);

    /**
     * 删除任务日志信息
     * 
     * @param id 任务日志主键
     * @return 结果
     */
    public int deleteMesCheckLogById(Long id);
}
