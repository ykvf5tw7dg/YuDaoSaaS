package com.ruoyi.mes.check.service;

import java.util.List;
import com.ruoyi.mes.check.domain.MesBlight;

/**
 * 不良影响Service接口
 * 
 * @author robin
 * @date 2022-12-08
 */
public interface IMesBlightService 
{
    /**
     * 查询不良影响
     * 
     * @param id 不良影响主键
     * @return 不良影响
     */
    public MesBlight selectMesBlightById(Long id);

    /**
     * 查询不良影响列表
     * 
     * @param mesBlight 不良影响
     * @return 不良影响集合
     */
    public List<MesBlight> selectMesBlightList(MesBlight mesBlight);

    /**
     * 新增不良影响
     * 
     * @param mesBlight 不良影响
     * @return 结果
     */
    public int insertMesBlight(MesBlight mesBlight);

    /**
     * 修改不良影响
     * 
     * @param mesBlight 不良影响
     * @return 结果
     */
    public int updateMesBlight(MesBlight mesBlight);

    /**
     * 批量删除不良影响
     * 
     * @param ids 需要删除的不良影响主键集合
     * @return 结果
     */
    public int deleteMesBlightByIds(String ids);

    /**
     * 删除不良影响信息
     * 
     * @param id 不良影响主键
     * @return 结果
     */
    public int deleteMesBlightById(Long id);

    /**
     * 查询信息
     *
     * @param code Code
     * @return 信息
     */
    MesBlight selectObjectByCode(String code);

}
