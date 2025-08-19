package com.ruoyi.mes.productionLine.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.productionLine.mapper.ProductionLineMapper;
import com.ruoyi.mes.productionLine.domain.ProductionLine;
import com.ruoyi.mes.productionLine.service.IProductionLineService;
import com.ruoyi.common.core.text.Convert;

/**
 * 产线Service业务层处理
 * 
 * @author machi
 * @date 2025-01-02
 */
@Service
public class ProductionLineServiceImpl implements IProductionLineService 
{
    @Autowired
    private ProductionLineMapper productionLineMapper;

    /**
     * 查询产线
     * 
     * @param id 产线主键
     * @return 产线
     */
    @Override
    public ProductionLine selectProductionLineById(Long id)
    {
        return productionLineMapper.selectProductionLineById(id);
    }

    /**
     * 查询产线列表
     * 
     * @param productionLine 产线
     * @return 产线
     */
    @Override
    public List<ProductionLine> selectProductionLineList(ProductionLine productionLine)
    {
        return productionLineMapper.selectProductionLineList(productionLine);
    }

    /**
     * 新增产线
     * 
     * @param productionLine 产线
     * @return 结果
     */
    @Override
    public int insertProductionLine(ProductionLine productionLine)
    {
        productionLine.setCreateTime(DateUtils.getNowDate());
        return productionLineMapper.insertProductionLine(productionLine);
    }

    /**
     * 修改产线
     * 
     * @param productionLine 产线
     * @return 结果
     */
    @Override
    public int updateProductionLine(ProductionLine productionLine)
    {
        productionLine.setUpdateTime(DateUtils.getNowDate());
        return productionLineMapper.updateProductionLine(productionLine);
    }

    /**
     * 批量删除产线
     * 
     * @param ids 需要删除的产线主键
     * @return 结果
     */
    @Override
    public int deleteProductionLineByIds(String ids)
    {
        return productionLineMapper.deleteProductionLineByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除产线信息
     * 
     * @param id 产线主键
     * @return 结果
     */
    @Override
    public int deleteProductionLineById(Long id)
    {
        return productionLineMapper.deleteProductionLineById(id);
    }
}
