package com.ruoyi.mes.sales.service;

import java.util.List;

import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.sales.domain.MesSalesMaterial;

/**
 * 销售产品清单Service接口
 * 
 * @author robin
 * @date 2022-12-13
 */
public interface IMesSalesMaterialService 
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
     * 批量删除销售产品清单
     * 
     * @param ids 需要删除的销售产品清单主键集合
     * @return 结果
     */
    public int deleteMesSalesMaterialByIds(String ids);

    /**
     * 删除销售产品清单信息
     * 
     * @param id 销售产品清单主键
     * @return 结果
     */
    public int deleteMesSalesMaterialById(Long id);

    public void batchUpdate(String salesMaterial);


    /**
     * 查询销售产品清单
     *
     * @return 销售产品清单
     */
    public MesSalesMaterial selectMesSalesMaterialByOne(MesSalesMaterial mesSalesMaterial);



    public MesSalesMaterial selectIndexMaterialInfo(MesSalesMaterial mesSalesMaterial);


}
