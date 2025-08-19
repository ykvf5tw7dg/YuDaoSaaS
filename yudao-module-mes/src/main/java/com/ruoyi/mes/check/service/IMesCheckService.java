package com.ruoyi.mes.check.service;

import com.ruoyi.mes.check.domain.MesCheck;
import com.ruoyi.mes.task.domain.MesTask;

import java.util.List;

/**
 * 质检单Service接口
 * 
 * @author xgz
 * @date 2022-07-06
 */
public interface IMesCheckService
{
    /**
     * 查询质检单
     * 
     * @param id 质检单主键
     * @return 质检单
     */
    public MesCheck selectMesCheckById(Long id);

    /**
     * 查询质检单
     *
     * @param taskId 任务主键
     * @return 质检单
     */
    public MesCheck selectMesCheckByTaskId(Long taskId);

    /**
     * 查询质检单列表
     * 
     * @param mesTask 质检单
     * @return 质检单集合
     */
    public List<MesTask> selectMesTaskList(MesTask mesTask);

    /**
     * 新增质检单
     * 
     * @param mesCheck 质检单
     * @return 结果
     */
    public int insertMesCheck(MesCheck mesCheck);

    /**
     * 修改质检单
     * 
     * @param mesCheck 质检单
     * @return 结果
     */
    public int updateMesCheck(MesCheck mesCheck);

    /**
     * 批量删除质检单
     * 
     * @param ids 需要删除的质检单主键集合
     * @return 结果
     */
    public int deleteMesCheckByIds(String ids);

    /**
     * 删除质检单信息
     * 
     * @param id 质检单主键
     * @return 结果
     */
    public int deleteMesCheckById(Long id);
}
