package com.ruoyi.mes.check.service;

import java.util.List;
import com.ruoyi.mes.check.domain.MesCheckCraft;

/**
 * 工序巡检Service接口
 * 
 * @author robin
 * @date 2022-12-23
 */
public interface IMesCheckCraftService 
{
    /**
     * 查询工序巡检
     * 
     * @param id 工序巡检主键
     * @return 工序巡检
     */
    public MesCheckCraft selectMesCheckCraftById(Long id);

    /**
     * 查询工序巡检列表
     * 
     * @param mesCheckCraft 工序巡检
     * @return 工序巡检集合
     */
    public List<MesCheckCraft> selectMesCheckCraftList(MesCheckCraft mesCheckCraft);

    /**
     * 新增工序巡检
     * 
     * @param mesCheckCraft 工序巡检
     * @return 结果
     */
    public int insertMesCheckCraft(MesCheckCraft mesCheckCraft);

    /**
     * 修改工序巡检
     * 
     * @param mesCheckCraft 工序巡检
     * @return 结果
     */
    public int updateMesCheckCraft(MesCheckCraft mesCheckCraft);

    /**
     * 批量删除工序巡检
     * 
     * @param ids 需要删除的工序巡检主键集合
     * @return 结果
     */
    public int deleteMesCheckCraftByIds(String ids);

    /**
     * 删除工序巡检信息
     * 
     * @param id 工序巡检主键
     * @return 结果
     */
    public int deleteMesCheckCraftById(Long id);
}
