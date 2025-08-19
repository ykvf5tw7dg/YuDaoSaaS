package com.ruoyi.mes.orderjob.mapper;

import java.util.List;
import com.ruoyi.mes.orderjob.domain.MesOrderJob;

/**
 * 工艺管理Mapper接口
 * 
 * @author robin
 * @date 2022-03-21
 */
public interface MesOrderJobMapper 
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
     * 删除工艺管理
     * 
     * @param id 工艺管理主键
     * @return 结果
     */
    public int deleteMesOrderJobById(Long id);

    /**
     * 批量删除工艺管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesOrderJobByIds(String[] ids);
}
