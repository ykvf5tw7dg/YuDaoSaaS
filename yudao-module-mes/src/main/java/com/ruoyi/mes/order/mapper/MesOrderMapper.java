package com.ruoyi.mes.order.mapper;

import java.util.List;
import com.ruoyi.mes.order.domain.MesOrder;

/**
 * 工单管理Mapper接口
 * 
 * @author robin
 * @date 2022-03-20
 */
public interface MesOrderMapper 
{
    /**
     * 查询工单管理
     * 
     * @param id 工单管理主键
     * @return 工单管理
     */
    public MesOrder selectMesOrderById(Long id);
    /**
     * 查询工单管理
     *
     * @return 工单管理
     */
    public MesOrder selectMesOrderByOne(MesOrder mesOrder);

    /**
     * 查询工单管理列表
     * 
     * @param mesOrder 工单管理
     * @return 工单管理集合
     */
    public List<MesOrder> selectMesOrderList(MesOrder mesOrder);

    /**
     * 新增工单管理
     * 
     * @param mesOrder 工单管理
     * @return 结果
     */
    public int insertMesOrder(MesOrder mesOrder);

    /**
     * 修改工单管理
     * 
     * @param mesOrder 工单管理
     * @return 结果
     */
    public int updateMesOrder(MesOrder mesOrder);

    /**
     * 删除工单管理
     * 
     * @param id 工单管理主键
     * @return 结果
     */
    public int deleteMesOrderById(Long id);

    /**
     * 批量删除工单管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesOrderByIds(String[] ids);
}
