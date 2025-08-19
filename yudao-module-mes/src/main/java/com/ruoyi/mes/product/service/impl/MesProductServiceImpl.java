package com.ruoyi.mes.product.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.product.mapper.MesProductMapper;
import com.ruoyi.mes.product.domain.MesProduct;
import com.ruoyi.mes.product.service.IMesProductService;
import com.ruoyi.common.core.text.Convert;

/**
 * 产品管理Service业务层处理
 * 
 * @author robin
 * @date 2023-01-02
 */
@Service
public class MesProductServiceImpl implements IMesProductService 
{
    @Autowired
    private MesProductMapper mesProductMapper;

    /**
     * 查询产品管理
     * 
     * @param id 产品管理主键
     * @return 产品管理
     */
    @Override
    public MesProduct selectMesProductById(Long id)
    {
        return mesProductMapper.selectMesProductById(id);
    }

    /**
     * 查询产品管理列表
     * 
     * @param mesProduct 产品管理
     * @return 产品管理
     */
    @Override
    public List<MesProduct> selectMesProductList(MesProduct mesProduct)
    {
        return mesProductMapper.selectMesProductList(mesProduct);
    }

    /**
     * 新增产品管理
     * 
     * @param mesProduct 产品管理
     * @return 结果
     */
    @Override
    public int insertMesProduct(MesProduct mesProduct)
    {








        mesProduct.setCreateBy(ShiroUtils.getLoginName());

        mesProduct.setCreateTime(DateUtils.getNowDate());




        return mesProductMapper.insertMesProduct(mesProduct);
    }

    /**
     * 修改产品管理
     * 
     * @param mesProduct 产品管理
     * @return 结果
     */
    @Override
    public int updateMesProduct(MesProduct mesProduct)
    {
        mesProduct.setUpdateBy(ShiroUtils.getLoginName());
        mesProduct.setUpdateTime(DateUtils.getNowDate());
        return mesProductMapper.updateMesProduct(mesProduct);
    }

    /**
     * 批量删除产品管理
     * 
     * @param ids 需要删除的产品管理主键
     * @return 结果
     */
    @Override
    public int deleteMesProductByIds(String ids)
    {
        return mesProductMapper.deleteMesProductByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除产品管理信息
     * 
     * @param id 产品管理主键
     * @return 结果
     */
    @Override
    public int deleteMesProductById(Long id)
    {
        return mesProductMapper.deleteMesProductById(id);
    }
}
