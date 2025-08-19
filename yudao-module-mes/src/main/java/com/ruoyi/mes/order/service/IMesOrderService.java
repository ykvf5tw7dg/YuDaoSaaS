package com.ruoyi.mes.order.service;

import java.util.List;

import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.plan.domain.MesPlan;
import com.ruoyi.mes.task.domain.MesTask;

/**
 * 工单管理Service接口
 * 
 * @author robin
 * @date 2022-03-20
 */
public interface IMesOrderService 
{
    /**
     * 查询工单管理
     * 
     * @param id 工单管理主键
     * @return 工单管理
     */
    public MesOrder selectMesOrderById(Long id);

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
     * 批量删除工单管理
     * 
     * @param ids 需要删除的工单管理主键集合
     * @return 结果
     */
    public int deleteMesOrderByIds(String ids);

    /**
     * 删除工单管理信息
     * 
     * @param id 工单管理主键
     * @return 结果
     */
    public int deleteMesOrderById(Long id);


    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importData(List<MesOrder> userList, Boolean isUpdateSupport, String operName);


    public int batchUpdate(String materialList);

    public int batchUpdate2(MesPlan mesPlan);

    /**
     * 查询销售产品清单
     *
     * @return 销售产品清单
     */
    public MesOrder selectMesOrderByOne(MesOrder mesOrder);

    void updateMesOrderStatus(Long id);

    /**
     * 修改工单管理
     *
     * @param mesTaskList 工单管理
     * @return 结果
     */
    public int updateMesOrder4Task(MesTask mesTask);
}
