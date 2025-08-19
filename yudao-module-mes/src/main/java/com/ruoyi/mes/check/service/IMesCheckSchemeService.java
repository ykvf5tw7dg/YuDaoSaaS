package com.ruoyi.mes.check.service;

import java.util.List;
import com.ruoyi.mes.check.domain.MesCheckScheme;

/**
 * 校验方案Service接口
 * 
 * @author robin
 * @date 2022-12-09
 */
public interface IMesCheckSchemeService 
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
     * 批量删除校验方案
     * 
     * @param ids 需要删除的校验方案主键集合
     * @return 结果
     */
    public int deleteMesCheckSchemeByIds(String ids);

    /**
     * 删除校验方案信息
     * 
     * @param id 校验方案主键
     * @return 结果
     */
    public int deleteMesCheckSchemeById(Long id);
}
