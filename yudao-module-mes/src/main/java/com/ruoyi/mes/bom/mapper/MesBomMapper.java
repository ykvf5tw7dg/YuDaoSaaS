package com.ruoyi.mes.bom.mapper;

import java.util.List;

import com.ruoyi.mes.bom.domain.MesBom;

/**
 * BOM清单Mapper接口
 * 
 * @author robin
 * @date 2022-12-07
 */
public interface MesBomMapper 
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
     * 删除BOM清单
     * 
     * @param id BOM清单主键
     * @return 结果
     */
    public int deleteMesBomById(Long id);

    /**
     * 批量删除BOM清单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesBomByIds(String[] ids);
    /**
     * 查询设备信息
     *
     * @param code Code
     * @return 信息
     */
    MesBom selectObjectByCode(String code);
}
