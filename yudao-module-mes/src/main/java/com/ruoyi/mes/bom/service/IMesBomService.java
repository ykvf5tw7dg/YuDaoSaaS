package com.ruoyi.mes.bom.service;

import java.util.List;
import com.ruoyi.mes.bom.domain.MesBom;
import com.ruoyi.mes.equipment.domain.Equipment;

/**
 * BOM清单Service接口
 *
 * @author robin
 * @date 2022-12-07
 */
public interface IMesBomService
{
    /**
     * 查询BOM清单
     *
     * @param id BOM清单主键
     * @return BOM清单
     */
    public MesBom selectMesBomById(Long id);

    /**
     * 查询BOM清单列表
     *
     * @param mesBom BOM清单
     * @return BOM清单集合
     */
    public List<MesBom> selectMesBomList(MesBom mesBom);

    /**
     * 新增BOM清单
     *
     * @param mesBom BOM清单
     * @return 结果
     */
    public int insertMesBom(MesBom mesBom);

    /**
     * 修改BOM清单
     *
     * @param mesBom BOM清单
     * @return 结果
     */
    public int updateMesBom(MesBom mesBom);

    /**
     * 批量删除BOM清单
     *
     * @param ids 需要删除的BOM清单主键集合
     * @return 结果
     */
    public int deleteMesBomByIds(String ids);

    /**
     * 删除BOM清单信息
     *
     * @param id BOM清单主键
     * @return 结果
     */
    public int deleteMesBomById(Long id);

    /**
     * 查询信息
     *
     * @param code Code
     * @return 信息
     */
    MesBom selectObjectByCode(String code);
    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importData(List<MesBom> userList, Boolean isUpdateSupport, String operName);
}
