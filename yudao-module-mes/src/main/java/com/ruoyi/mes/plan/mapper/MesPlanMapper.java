package com.ruoyi.mes.plan.mapper;

import java.util.List;
import com.ruoyi.mes.plan.domain.MesPlan;

/**
 * 生产计划Mapper接口
 * 
 * @author robin
 * @date 2022-12-14
 */
public interface MesPlanMapper 
{
    /**
     * 查询生产计划
     * 
     * @param id 生产计划主键
     * @return 生产计划
     */
    public MesPlan selectMesPlanById(Long id);

    /**
     * 查询生产计划列表
     * 
     * @param mesPlan 生产计划
     * @return 生产计划集合
     */
    public List<MesPlan> selectMesPlanList(MesPlan mesPlan);


    /**
     * 新增生产计划
     * 
     * @param mesPlan 生产计划
     * @return 结果
     */
    public int insertMesPlan(MesPlan mesPlan);

    /**
     * 修改生产计划
     * 
     * @param mesPlan 生产计划
     * @return 结果
     */
    public int updateMesPlan(MesPlan mesPlan);

    /**
     * 删除生产计划
     * 
     * @param id 生产计划主键
     * @return 结果
     */
    public int deleteMesPlanById(Long id);

    /**
     * 批量删除生产计划
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesPlanByIds(String[] ids);


    public List<MesPlan> selectMesPlanListCheck(MesPlan mesPlan);

}
