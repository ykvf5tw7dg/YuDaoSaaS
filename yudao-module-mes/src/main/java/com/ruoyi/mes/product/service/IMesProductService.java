package com.ruoyi.mes.product.service;

import java.util.List;
import com.ruoyi.mes.product.domain.MesProduct;

/**
 * 产品管理Service接口
 * 
 * @author robin
 * @date 2023-01-02
 */
public interface IMesProductService 
{
    /**
     * 查询产品管理
     * 
     * @param id 产品管理主键
     * @return 产品管理
     */
    public MesProduct selectMesProductById(Long id);

    /**
     * 查询产品管理列表
     * 
     * @param mesProduct 产品管理
     * @return 产品管理集合
     */
    public List<MesProduct> selectMesProductList(MesProduct mesProduct);

    /**
     * 新增产品管理
     * 
     * @param mesProduct 产品管理
     * @return 结果
     */
    public int insertMesProduct(MesProduct mesProduct);

    /**
     * 修改产品管理
     * 
     * @param mesProduct 产品管理
     * @return 结果
     */
    public int updateMesProduct(MesProduct mesProduct);

    /**
     * 批量删除产品管理
     * 
     * @param ids 需要删除的产品管理主键集合
     * @return 结果
     */
    public int deleteMesProductByIds(String ids);

    /**
     * 删除产品管理信息
     * 
     * @param id 产品管理主键
     * @return 结果
     */
    public int deleteMesProductById(Long id);
}
