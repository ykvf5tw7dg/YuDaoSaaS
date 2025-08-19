package com.ruoyi.mes.banzu.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.banzu.mapper.MesBanzuMapper;
import com.ruoyi.mes.banzu.domain.MesBanzu;
import com.ruoyi.mes.banzu.service.IMesBanzuService;
import com.ruoyi.common.core.text.Convert;

/**
 * 班组管理Service业务层处理
 * 
 * @author robin
 * @date 2022-12-27
 */
@Service
public class MesBanzuServiceImpl implements IMesBanzuService 
{
    @Autowired
    private MesBanzuMapper mesBanzuMapper;

    /**
     * 查询班组管理
     * 
     * @param id 班组管理主键
     * @return 班组管理
     */
    @Override
    public MesBanzu selectMesBanzuById(Long id)
    {
        return mesBanzuMapper.selectMesBanzuById(id);
    }

    /**
     * 查询班组管理列表
     * 
     * @param mesBanzu 班组管理
     * @return 班组管理
     */
    @Override
    public List<MesBanzu> selectMesBanzuList(MesBanzu mesBanzu)
    {
        return mesBanzuMapper.selectMesBanzuList(mesBanzu);
    }

    /**
     * 新增班组管理
     * 
     * @param mesBanzu 班组管理
     * @return 结果
     */
    @Override
    public int insertMesBanzu(MesBanzu mesBanzu)
    {



        mesBanzu.setCreateBy(ShiroUtils.getLoginName());

        mesBanzu.setCreateTime(DateUtils.getNowDate());




        return mesBanzuMapper.insertMesBanzu(mesBanzu);
    }

    /**
     * 修改班组管理
     * 
     * @param mesBanzu 班组管理
     * @return 结果
     */
    @Override
    public int updateMesBanzu(MesBanzu mesBanzu)
    {
        mesBanzu.setUpdateBy(ShiroUtils.getLoginName());
        mesBanzu.setUpdateTime(DateUtils.getNowDate());
        return mesBanzuMapper.updateMesBanzu(mesBanzu);
    }

    /**
     * 批量删除班组管理
     * 
     * @param ids 需要删除的班组管理主键
     * @return 结果
     */
    @Override
    public int deleteMesBanzuByIds(String ids)
    {
        return mesBanzuMapper.deleteMesBanzuByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除班组管理信息
     * 
     * @param id 班组管理主键
     * @return 结果
     */
    @Override
    public int deleteMesBanzuById(Long id)
    {
        return mesBanzuMapper.deleteMesBanzuById(id);
    }
}
