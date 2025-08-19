package com.ruoyi.mes.check.mapper;

import java.util.List;
import com.ruoyi.mes.check.domain.MesCheckMethod;

/**
 * 检验方法Mapper接口
 * 
 * @author robin
 * @date 2022-12-09
 */
public interface MesCheckMethodMapper 
{
    /**
     * 查询检验方法
     * 
     * @param id 检验方法主键
     * @return 检验方法
     */
    public MesCheckMethod selectMesCheckMethodById(Long id);

    /**
     * 查询检验方法列表
     * 
     * @param mesCheckMethod 检验方法
     * @return 检验方法集合
     */
    public List<MesCheckMethod> selectMesCheckMethodList(MesCheckMethod mesCheckMethod);

    /**
     * 新增检验方法
     * 
     * @param mesCheckMethod 检验方法
     * @return 结果
     */
    public int insertMesCheckMethod(MesCheckMethod mesCheckMethod);

    /**
     * 修改检验方法
     * 
     * @param mesCheckMethod 检验方法
     * @return 结果
     */
    public int updateMesCheckMethod(MesCheckMethod mesCheckMethod);

    /**
     * 删除检验方法
     * 
     * @param id 检验方法主键
     * @return 结果
     */
    public int deleteMesCheckMethodById(Long id);

    /**
     * 批量删除检验方法
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesCheckMethodByIds(String[] ids);
}
