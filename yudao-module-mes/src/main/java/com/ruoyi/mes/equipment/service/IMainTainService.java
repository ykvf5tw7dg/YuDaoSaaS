package com.ruoyi.mes.equipment.service;

import com.ruoyi.mes.equipment.domain.Fitting;
import com.ruoyi.mes.equipment.domain.MainTain;
import com.ruoyi.mes.equipment.domain.Stoppage;

import java.util.List;

/**
 * 设备 服务层
 *
 * @author ruoyi
 */
public interface IMainTainService
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    MainTain selectMainTainById(Long id);

    /**
     * 查询公告列表
     *
     * @param mainTain 设备信息
     * @return 设备集合
     */
    List<MainTain> selectMainTainList(MainTain mainTain);

    /**
     * 新增公告
     *
     * @param mainTain 设备信息
     * @return 结果
     */
    int insertMainTain(MainTain mainTain);

    /**
     * 修改公告
     *
     * @param mainTain 设备信息
     * @return 结果
     */
    int updateMainTain(MainTain mainTain);

    /**
     * 删除公告信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteMainTainByIds(String ids);

    /**
     * 查询备件使用记录
     * @param mainTain
     * @return
     */
    List<Fitting> selectFittingList(MainTain mainTain);

    List<Stoppage> selectStoppageList(MainTain mainTain);
    /**
     * 一键审批
     * @param ids
     * @return
     */
    int updStatus(List<Integer> ids);
    /**
     * 查询已处理
     */
    List<MainTain> getMaintainListByStatus(MainTain mainTain);

    /**
     * 完成确认
     */
    int updOkStatus(int id);
}
