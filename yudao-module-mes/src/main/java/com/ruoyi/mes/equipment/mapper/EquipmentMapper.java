package com.ruoyi.mes.equipment.mapper;


import com.ruoyi.mes.equipment.domain.Equipment;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 设备 数据层
 *
 * @author ruoyi
 */
public interface EquipmentMapper
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    Equipment selectEquipmentById(Long id);
    /**
     * 查询设备信息
     *
     * @param code 设备Code
     * @return 设备信息
     */
    Equipment selectEquipmentByCode(String code);

    /**
     * 查询设备列表
     *
     * @param equipment 设备信息
     * @return 设备集合
     */
    List<Equipment> selectEquipmentList(Equipment equipment);

    /**
     * 新增设备
     *
     * @param equipment 设备信息
     * @return 结果
     */
    int insertEquipment(Equipment equipment);

    /**
     * 修改设备
     *
     * @param equipment 设备信息
     * @return 结果
     */
    int updateEquipment(Equipment equipment);

    /**
     * 批量删除设备
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteEquipmentByIds(String[] ids);

    @Select("select equ_code as equCode,equ_name as equName from mes_equipment")
    List<Equipment> listEquName();
}
