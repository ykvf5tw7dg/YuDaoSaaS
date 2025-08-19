package com.ruoyi.mes.mission.mapper;

import java.util.List;
import com.ruoyi.mes.mission.domain.MesMission;
import org.apache.ibatis.annotations.Param;

/**
 * 生产任务Mapper接口
 * 
 * @author machi
 * @date 2024-12-06
 */
public interface MesMissionMapper 
{
    /**
     * 查询生产任务
     * 
     * @param id 生产任务主键
     * @return 生产任务
     */
    public MesMission selectMesMissionById(Long id);

    MesMission getImgByCode(@Param("code") String code);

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
     * 删除生产任务
     * 
     * @param id 生产任务主键
     * @return 结果
     */
    public int deleteMesMissionById(Long id);

    /**
     * 批量删除生产任务
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesMissionByIds(String[] ids);
}
