package com.ruoyi.mes.equipment.mapper;


import com.ruoyi.mes.equipment.domain.Fitting;
import com.ruoyi.mes.equipment.domain.MainTain;
import com.ruoyi.mes.equipment.domain.Stoppage;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 设备 数据层
 *
 * @author ruoyi
 */
public interface MainTainMapper
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    MainTain selectMainTainById(Long id);

    /**
     * 查询设备列表
     *
     * @param mainTain 设备信息
     * @return 设备集合
     */
    List<MainTain> selectMainTainList(MainTain mainTain);

    /**
     * 新增设备
     *
     * @param mainTain 设备信息
     * @return 结果
     */
    int insertMainTain(MainTain mainTain);

    /**
     * 修改设备
     *
     * @param mainTain 设备信息
     * @return 结果
     */
    int updateMainTain(MainTain mainTain);

    /**
     * 批量删除设备
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteMainTainByIds(String[] ids);

    /**
     * 插入设备维修配件
     * @param fittingList
     */
    void insertFittings(@Param("fittingList") List<Fitting> fittingList);

    Date getFittingCreateTimeById(Long id);

    void deleteFittingsById(Long id);

    String getFittingCreateUserNameById(Long id);

    List<Fitting> selectFittingList(MainTain mainTain);

    void insertStoppages(@Param("stoppageList") List<Stoppage> stoppageList);

    Date getStoppageCreateTimeById(Long id);

    String getStoppageCreateUserNameById(Long id);

    void deleteStoppagesById(Long id);

    List<Stoppage> selectStoppageList(MainTain mainTain);

    MainTain selectMaintainUUID(String uuid);

    /**
     * 一键审批
     * @param ids
     * @return
     */
    int updStatus(List<Integer> ids);

    List<MainTain> getMaintainListByStatus(MainTain mainTain);
}
