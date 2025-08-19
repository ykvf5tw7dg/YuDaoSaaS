package com.ruoyi.mes.mission.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.mission.mapper.MesCylinderTypeMapper;
import com.ruoyi.mes.mission.domain.MesCylinderType;
import com.ruoyi.mes.mission.service.IMesCylinderTypeService;
import com.ruoyi.common.core.text.Convert;

/**
 * 气瓶维护Service业务层处理
 * 
 * @author machi
 * @date 2024-12-30
 */
@Service
public class MesCylinderTypeServiceImpl implements IMesCylinderTypeService 
{
    @Autowired
    private MesCylinderTypeMapper mesCylinderTypeMapper;

    /**
     * 查询气瓶维护
     * 
     * @param ID 气瓶维护主键
     * @return 气瓶维护
     */
    @Override
    public MesCylinderType selectMesCylinderTypeByID(Long ID)
    {
        return mesCylinderTypeMapper.selectMesCylinderTypeByID(ID);
    }

    /**
     * 查询气瓶维护列表
     * 
     * @param mesCylinderType 气瓶维护
     * @return 气瓶维护
     */
    @Override
    public List<MesCylinderType> selectMesCylinderTypeList(MesCylinderType mesCylinderType)
    {
        return mesCylinderTypeMapper.selectMesCylinderTypeList(mesCylinderType);
    }

    /**
     * 新增气瓶维护
     * 
     * @param mesCylinderType 气瓶维护
     * @return 结果
     */
    @Override
    public int insertMesCylinderType(MesCylinderType mesCylinderType)
    {
        mesCylinderType.setCreateTime(DateUtils.getNowDate());
        return mesCylinderTypeMapper.insertMesCylinderType(mesCylinderType);
    }

    /**
     * 修改气瓶维护
     * 
     * @param mesCylinderType 气瓶维护
     * @return 结果
     */
    @Override
    public int updateMesCylinderType(MesCylinderType mesCylinderType)
    {
        mesCylinderType.setUpdateTime(DateUtils.getNowDate());
        return mesCylinderTypeMapper.updateMesCylinderType(mesCylinderType);
    }

    /**
     * 批量删除气瓶维护
     * 
     * @param IDs 需要删除的气瓶维护主键
     * @return 结果
     */
    @Override
    public int deleteMesCylinderTypeByIDs(String IDs)
    {
        return mesCylinderTypeMapper.deleteMesCylinderTypeByIDs(Convert.toStrArray(IDs));
    }

    /**
     * 删除气瓶维护信息
     * 
     * @param ID 气瓶维护主键
     * @return 结果
     */
    @Override
    public int deleteMesCylinderTypeByID(Long ID)
    {
        return mesCylinderTypeMapper.deleteMesCylinderTypeByID(ID);
    }
}
