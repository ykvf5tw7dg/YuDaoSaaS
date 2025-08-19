package com.ruoyi.mes.mission.mapper;

import java.util.List;
import java.util.Set;

import com.ruoyi.mes.mission.domain.MesMissionInfo;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 生产任务明细表Mapper接口
 * 
 * @author machi
 * @date 2024-12-10
 */
public interface MesMissionInfoMapper 
{
    /**
     * 查询生产任务明细表
     * 
     * @param id 生产任务明细表主键
     * @return 生产任务明细表
     */
    public MesMissionInfo selectMesMissionInfoById(Long id);

    /**
     * 根绝prCode查询
     * @param code
     * @return
     */
    public MesMissionInfo getInfoByCode(@Param("code") String code);

    Integer getMissionInfoCount(MesMissionInfo info);

    /**
     * 查询生产任务明细表列表
     * 
     * @param mesMissionInfo 生产任务明细表
     * @return 生产任务明细表集合
     */
    public List<MesMissionInfo> selectMesMissionInfoList(MesMissionInfo mesMissionInfo);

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
     * 根据number更新生产任务明细表
     */
    public int updateMesMissionInfoByNumber(MesMissionInfo mesMissionInfo);

    /**
     * 删除生产任务明细表
     * 
     * @param id 生产任务明细表主键
     * @return 结果
     */
    public int deleteMesMissionInfoById(Long id);

    /**
     * 批量删除生产任务明细表
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesMissionInfoByIds(String[] ids);

    /**
     * 删除任务的时候删除相关明细
     * @param ids
     * @return
     */
    public int deleteMesMissionInfoByMissionIds(String[] ids);

    public void insertBatch(List<MesMissionInfo> missionInfoList);
//    public int changeMesMissionInfoNum(MesMissionInfo mesMissionInfo);

    public List<MesMissionInfo> selectMesMissionInfoByNumbers(Set<String> numbers);

    @Select("select id, number, weight, line_name as lineName, update_time as updateTime from mes_mission_info where is_offline = '1'")
    List<MesMissionInfo> listInfoByIsOffline();

    List<MesMissionInfo> getinfoLastList(@Param("missionId") Long missionId);

}
