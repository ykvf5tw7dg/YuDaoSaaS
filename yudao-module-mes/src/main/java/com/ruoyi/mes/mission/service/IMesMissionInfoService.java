package com.ruoyi.mes.mission.service;

import java.util.List;

import com.ruoyi.mes.QRcode.domain.MesQrcodeInfo;
import com.ruoyi.mes.mission.domain.MesMissionInfo;
import org.apache.ibatis.annotations.Param;

/**
 * 生产任务明细表Service接口
 * 
 * @author machi
 * @date 2024-12-10
 */
public interface IMesMissionInfoService 
{
    /**
     * 查询生产任务明细表
     * 
     * @param id 生产任务明细表主键
     * @return 生产任务明细表
     */
    public MesMissionInfo selectMesMissionInfoById(Long id);

    /**
     * 查询生产任务明细表列表
     * 
     * @param mesMissionInfo 生产任务明细表
     * @return 生产任务明细表集合
     */
    public List<MesMissionInfo> selectMesMissionInfoList(MesMissionInfo mesMissionInfo);

    public MesMissionInfo getInfoByCode(String code);

    Integer getMissionInfoCount(MesMissionInfo info);

    /**
     * 新增生产任务明细表
     * 
     * @param mesMissionInfo 生产任务明细表
     * @return 结果
     */
    public int insertMesMissionInfo(MesMissionInfo mesMissionInfo);

    /**
     * 修改生产任务明细表
     * 
     * @param mesMissionInfo 生产任务明细表
     * @return 结果
     */
    public int updateMesMissionInfo(MesMissionInfo mesMissionInfo);

    /**
     * 批量删除生产任务明细表
     * 
     * @param ids 需要删除的生产任务明细表主键集合
     * @return 结果
     */
    public int deleteMesMissionInfoByIds(String ids);

    /**
     * 删除生产任务明细表信息
     * 
     * @param id 生产任务明细表主键
     * @return 结果
     */
    public int deleteMesMissionInfoById(Long id);

    /**
     * 生产任务单开工接口
     * @param id
     * @return
     */
    public void startWorkMesMissionInfo(Long id);

    /**
     * 序号调整
     */
    public int changeMissionInfoNum(MesMissionInfo missionInfo);

    /**
     * 更换产线
     */
    public int changeMissionInfoLine(MesMissionInfo missionInfo);

    String importData(List<MesMissionInfo> missionInfoList, String number);

    /**
     * 查询详情中最大序号
     */
    public String getMaxNum(String batchCode);

    List<MesMissionInfo> listInfoByIsOffline();

    List<MesMissionInfo> getinfoLastList(Long missionId);

}
