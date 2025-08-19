package com.ruoyi.mes.banzu.service;

import java.util.List;
import com.ruoyi.mes.banzu.domain.MesBanzu;

/**
 * 班组管理Service接口
 * 
 * @author robin
 * @date 2022-12-27
 */
public interface IMesBanzuService 
{
    /**
     * 查询班组管理
     * 
     * @param id 班组管理主键
     * @return 班组管理
     */
    public MesBanzu selectMesBanzuById(Long id);

    /**
     * 查询班组管理列表
     * 
     * @param mesBanzu 班组管理
     * @return 班组管理集合
     */
    public List<MesBanzu> selectMesBanzuList(MesBanzu mesBanzu);

    /**
     * 新增班组管理
     * 
     * @param mesBanzu 班组管理
     * @return 结果
     */
    public int insertMesBanzu(MesBanzu mesBanzu);

    /**
     * 修改班组管理
     * 
     * @param mesBanzu 班组管理
     * @return 结果
     */
    public int updateMesBanzu(MesBanzu mesBanzu);

    /**
     * 批量删除班组管理
     * 
     * @param ids 需要删除的班组管理主键集合
     * @return 结果
     */
    public int deleteMesBanzuByIds(String ids);

    /**
     * 删除班组管理信息
     * 
     * @param id 班组管理主键
     * @return 结果
     */
    public int deleteMesBanzuById(Long id);
}
