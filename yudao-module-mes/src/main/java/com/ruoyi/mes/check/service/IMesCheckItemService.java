package com.ruoyi.mes.check.service;

import java.util.List;
import com.ruoyi.mes.check.domain.MesCheckItem;

/**
 * 检验项目Service接口
 * 
 * @author robin
 * @date 2022-12-09
 */
public interface IMesCheckItemService 
{
    /**
     * 查询检验项目
     * 
     * @param id 检验项目主键
     * @return 检验项目
     */
    public MesCheckItem selectMesCheckItemById(Long id);

    /**
     * 查询检验项目列表
     * 
     * @param mesCheckItem 检验项目
     * @return 检验项目集合
     */
    public List<MesCheckItem> selectMesCheckItemList(MesCheckItem mesCheckItem);

    /**
     * 新增检验项目
     * 
     * @param mesCheckItem 检验项目
     * @return 结果
     */
    public int insertMesCheckItem(MesCheckItem mesCheckItem);

    /**
     * 修改检验项目
     * 
     * @param mesCheckItem 检验项目
     * @return 结果
     */
    public int updateMesCheckItem(MesCheckItem mesCheckItem);

    /**
     * 批量删除检验项目
     * 
     * @param ids 需要删除的检验项目主键集合
     * @return 结果
     */
    public int deleteMesCheckItemByIds(String ids);

    /**
     * 删除检验项目信息
     * 
     * @param id 检验项目主键
     * @return 结果
     */
    public int deleteMesCheckItemById(Long id);
}
