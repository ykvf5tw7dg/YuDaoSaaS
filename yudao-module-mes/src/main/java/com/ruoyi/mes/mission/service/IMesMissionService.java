package com.ruoyi.mes.mission.service;

import java.util.List;
import com.ruoyi.mes.mission.domain.MesMission;
import com.ruoyi.mes.mission.domain.MesMissionInfo;

/**
 * 生产任务Service接口
 * 
 * @author machi
 * @date 2024-12-06
 */
public interface IMesMissionService 
{
    /**
     * 查询生产任务
     * 
     * @param id 生产任务主键
     * @return 生产任务
     */
    public MesMission selectMesMissionById(Long id);

    MesMission getImgByCode(String code);

    /**
     * 查询生产任务列表
     * 
     * @param mesMission 生产任务
     * @return 生产任务集合
     */
    public List<MesMission> selectMesMissionList(MesMission mesMission);

    /**
     * 新增生产任务
     * 
     * @param mesMission 生产任务
     * @return 结果
     */
    public int insertMesMission(MesMission mesMission);

    /**
     * 修改生产任务
     * 
     * @param mesMission 生产任务
     * @return 结果
     */
    public int updateMesMission(MesMission mesMission);

    /**
     * 批量删除生产任务
     * 
     * @param ids 需要删除的生产任务主键集合
     * @return 结果
     */
    public int deleteMesMissionByIds(String ids);

    /**
     * 删除生产任务信息
     * 
     * @param id 生产任务主键
     * @return 结果
     */
    public int deleteMesMissionById(Long id);

    /**
     * 根据任务id查询任务详情
     */
    public List<MesMissionInfo> selectMesMissionInfoByMissionId(Long missionId);
}
