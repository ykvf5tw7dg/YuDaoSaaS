package com.ruoyi.mes.orderjob.service;

import java.util.List;
import com.ruoyi.mes.orderjob.domain.MesOrderJob;

/**
 * 工艺管理Service接口
 * 
 * @author robin
 * @date 2022-03-21
 */
public interface IMesOrderJobService 
{
    /**
     * 查询工艺管理
     * 
     * @param id 工艺管理主键
     * @return 工艺管理
     */
    public MesOrderJob selectMesOrderJobById(Long id);

    /**
     * 查询工艺管理列表
     * 
     * @param mesOrderJob 工艺管理
     * @return 工艺管理集合
     */
    public List<MesOrderJob> selectMesOrderJobList(MesOrderJob mesOrderJob);

    /**
     * 新增工艺管理
     * 
     * @param mesOrderJob 工艺管理
     * @return 结果
     */
    public int insertMesOrderJob(MesOrderJob mesOrderJob);

    /**
     * 修改工艺管理
     * 
     * @param mesOrderJob 工艺管理
     * @return 结果
     */
    public int updateMesOrderJob(MesOrderJob mesOrderJob);

    /**
     * 批量删除工艺管理
     * 
     * @param ids 需要删除的工艺管理主键集合
     * @return 结果
     */
    public int deleteMesOrderJobByIds(String ids);

    /**
     * 删除工艺管理信息
     * 
     * @param id 工艺管理主键
     * @return 结果
     */
    public int deleteMesOrderJobById(Long id);
}
