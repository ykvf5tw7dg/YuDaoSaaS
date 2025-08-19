package com.ruoyi.mes.sales.mapper;

import java.util.List;
import com.ruoyi.mes.sales.domain.MesSalesMaterial;

/**
 * 销售产品清单Mapper接口
 * 
 * @author robin
 * @date 2022-12-13
 */
public interface MesSalesMaterialMapper 
{
    /**
     * 查询销售产品清单
     * 
     * @param id 销售产品清单主键
     * @return 销售产品清单
     */
    public MesSalesMaterial selectMesSalesMaterialById(Long id);

    /**
     * 查询销售产品清单列表
     * 
     * @param mesSalesMaterial 销售产品清单
     * @return 销售产品清单集合
     */
    public List<MesSalesMaterial> selectMesSalesMaterialList(MesSalesMaterial mesSalesMaterial);

    /**
     * 新增销售产品清单
     * 
     * @param mesSalesMaterial 销售产品清单
     * @return 结果
     */
    public int insertMesSalesMaterial(MesSalesMaterial mesSalesMaterial);

    /**
     * 修改销售产品清单
     * 
     * @param mesSalesMaterial 销售产品清单
     * @return 结果
     */
    public int updateMesSalesMaterial(MesSalesMaterial mesSalesMaterial);

    /**
     * 删除销售产品清单
     * 
     * @param id 销售产品清单主键
     * @return 结果
     */
    public int deleteMesSalesMaterialById(Long id);

    /**
     * 批量删除销售产品清单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMesSalesMaterialByIds(String[] ids);

    /**
     * 查询销售产品清单
     *
     * @return 销售产品清单
     */
    public MesSalesMaterial selectMesSalesMaterialByOne(MesSalesMaterial mesSalesMaterial);



    public MesSalesMaterial selectIndexMaterialInfo(MesSalesMaterial mesSalesMaterial);
}
