package com.ruoyi.mes.check.mapper;

import java.util.List;
import com.ruoyi.mes.check.domain.MesCheckScheme;

/**
 * 校验方案Mapper接口
 * 
 * @author robin
 * @date 2022-12-09
 */
public interface MesCheckSchemeMapper 
{
    /**
     * 查询校验方案
     * 
     * @param id 校验方案主键
     * @return 校验方案
     */
    public MesCheckScheme selectMesCheckSchemeById(Long id);

    /**
     * 查询校验方案列表
     * 
     * @param mesCheckScheme 校验方案
     * @return 校验方案集合
     */
    public List<MesCheckScheme> selectMesCheckSchemeList(MesCheckScheme mesCheckScheme);

    /**
     * 新增校验方案
     * 
     * @param mesCheckScheme 校验方案
     * @return 结果
     */
    public int insertMesCheckScheme(MesCheckScheme mesCheckScheme);

    /**
     * 修改校验方案
     * 
     * @param mesCheckScheme 校验方案
     * @return 结果
     */
    public int updateMesCheckScheme(MesCheckScheme mesCheckScheme);

    /**
     * 删除校验方案
     * 
     * @param id 校验方案主键
     * @return 结果
     */
    public int deleteMesCheckSchemeById(Long id);

    /**
     * 批量删除校验方案
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesCheckSchemeByIds(String[] ids);
}
