package com.ruoyi.mes.check.mapper;

import java.util.List;
import com.ruoyi.mes.check.domain.MesDefect;

/**
 * 缺陷类型Mapper接口
 * 
 * @author robin
 * @date 2022-12-08
 */
public interface MesDefectMapper 
{
    /**
     * 查询缺陷类型
     * 
     * @param id 缺陷类型主键
     * @return 缺陷类型
     */
    public MesDefect selectMesDefectById(Long id);

    /**
     * 查询缺陷类型列表
     * 
     * @param mesDefect 缺陷类型
     * @return 缺陷类型集合
     */
    public List<MesDefect> selectMesDefectList(MesDefect mesDefect);

    /**
     * 新增缺陷类型
     * 
     * @param mesDefect 缺陷类型
     * @return 结果
     */
    public int insertMesDefect(MesDefect mesDefect);

    /**
     * 修改缺陷类型
     * 
     * @param mesDefect 缺陷类型
     * @return 结果
     */
    public int updateMesDefect(MesDefect mesDefect);

    /**
     * 删除缺陷类型
     * 
     * @param id 缺陷类型主键
     * @return 结果
     */
    public int deleteMesDefectById(Long id);

    /**
     * 批量删除缺陷类型
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesDefectByIds(String[] ids);
    /**
     * 查询信息
     *
     * @param code Code
     * @return 信息
     */
    MesDefect selectObjectByCode(String code);
}
