package com.ruoyi.mes.process.service;

import java.util.List;
import com.ruoyi.mes.process.domain.MesProcess;

/**
 * 工艺流程Service接口
 * 
 * @author robin
 * @date 2022-12-04
 */
public interface IMesProcessService 
{
    /**
     * 查询工艺流程
     * 
     * @param id 工艺流程主键
     * @return 工艺流程
     */
    public MesProcess selectMesProcessById(Long id);

    /**
     * 查询工艺流程列表
     * 
     * @param mesProcess 工艺流程
     * @return 工艺流程集合
     */
    public List<MesProcess> selectMesProcessList(MesProcess mesProcess);

    /**
     * 新增工艺流程
     * 
     * @param mesProcess 工艺流程
     * @return 结果
     */
    public int insertMesProcess(MesProcess mesProcess);

    /**
     * 修改工艺流程
     * 
     * @param mesProcess 工艺流程
     * @return 结果
     */
    public int updateMesProcess(MesProcess mesProcess);

    /**
     * 批量删除工艺流程
     * 
     * @param ids 需要删除的工艺流程主键集合
     * @return 结果
     */
    public int deleteMesProcessByIds(String ids);

    /**
     * 删除工艺流程信息
     * 
     * @param id 工艺流程主键
     * @return 结果
     */
    public int deleteMesProcessById(Long id);
}
