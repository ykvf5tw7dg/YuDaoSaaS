package com.ruoyi.mes.mission.mapper;

import java.util.List;
import com.ruoyi.mes.mission.domain.MesCylinderType;

/**
 * 气瓶维护Mapper接口
 * 
 * @author machi
 * @date 2024-12-30
 */
public interface MesCylinderTypeMapper 
{
    /**
     * 查询气瓶维护
     * 
     * @param ID 气瓶维护主键
     * @return 气瓶维护
     */
    public MesCylinderType selectMesCylinderTypeByID(Long ID);

    /**
     * 查询气瓶维护列表
     * 
     * @param mesCylinderType 气瓶维护
     * @return 气瓶维护集合
     */
    public List<MesCylinderType> selectMesCylinderTypeList(MesCylinderType mesCylinderType);

    /**
     * 新增气瓶维护
     * 
     * @param mesCylinderType 气瓶维护
     * @return 结果
     */
    public int insertMesCylinderType(MesCylinderType mesCylinderType);

    /**
     * 修改气瓶维护
     * 
     * @param mesCylinderType 气瓶维护
     * @return 结果
     */
    public int updateMesCylinderType(MesCylinderType mesCylinderType);

    /**
     * 删除气瓶维护
     * 
     * @param ID 气瓶维护主键
     * @return 结果
     */
    public int deleteMesCylinderTypeByID(Long ID);

    /**
     * 批量删除气瓶维护
     * 
     * @param IDs 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesCylinderTypeByIDs(String[] IDs);
}
