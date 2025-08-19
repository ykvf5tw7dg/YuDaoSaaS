package com.ruoyi.mes.sales.service.impl;

import java.util.*;

import cn.hutool.core.date.DateTime;
import com.alibaba.fastjson.JSON;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.mes.order.domain.MesOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.sales.mapper.MesSalesMaterialMapper;
import com.ruoyi.mes.sales.domain.MesSalesMaterial;
import com.ruoyi.mes.sales.service.IMesSalesMaterialService;
import com.ruoyi.common.core.text.Convert;

/**
 * 销售产品清单Service业务层处理
 * 
 * @author robin
 * @date 2022-12-13
 */
@Service
public class MesSalesMaterialServiceImpl implements IMesSalesMaterialService 
{
    @Autowired
    private MesSalesMaterialMapper mesSalesMaterialMapper;

    /**
     * 查询销售产品清单
     * 
     * @param id 销售产品清单主键
     * @return 销售产品清单
     */
    @Override
    public MesSalesMaterial selectMesSalesMaterialById(Long id)
    {
        return mesSalesMaterialMapper.selectMesSalesMaterialById(id);
    }

    /**
     * 查询销售产品清单列表
     * 
     * @param mesSalesMaterial 销售产品清单
     * @return 销售产品清单
     */
    @Override
    public List<MesSalesMaterial> selectMesSalesMaterialList(MesSalesMaterial mesSalesMaterial)
    {
        return mesSalesMaterialMapper.selectMesSalesMaterialList(mesSalesMaterial);
    }

    /**
     * 新增销售产品清单
     * 
     * @param mesSalesMaterial 销售产品清单
     * @return 结果
     */
    @Override
    public int insertMesSalesMaterial(MesSalesMaterial mesSalesMaterial)
    {
        mesSalesMaterial.setCreateTime(DateUtils.getNowDate());
        return mesSalesMaterialMapper.insertMesSalesMaterial(mesSalesMaterial);
    }

    /**
     * 修改销售产品清单
     * 
     * @param mesSalesMaterial 销售产品清单
     * @return 结果
     */
    @Override
    public int updateMesSalesMaterial(MesSalesMaterial mesSalesMaterial)
    {
        mesSalesMaterial.setUpdateTime(DateUtils.getNowDate());
        return mesSalesMaterialMapper.updateMesSalesMaterial(mesSalesMaterial);
    }

    /**
     * 批量删除销售产品清单
     * 
     * @param ids 需要删除的销售产品清单主键
     * @return 结果
     */
    @Override
    public int deleteMesSalesMaterialByIds(String ids)
    {
        return mesSalesMaterialMapper.deleteMesSalesMaterialByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除销售产品清单信息
     * 
     * @param id 销售产品清单主键
     * @return 结果
     */
    @Override
    public int deleteMesSalesMaterialById(Long id)
    {
        return mesSalesMaterialMapper.deleteMesSalesMaterialById(id);
    }

    @Override
    public void batchUpdate(String salesMaterial){
        if(StringUtils.isNotEmpty(salesMaterial)){
            try {
                String userName= ShiroUtils.getLoginName();
                Date date=DateUtils.getNowDate();
                List<MesSalesMaterial> salesMaterialList = JSON.parseArray(salesMaterial, MesSalesMaterial.class);
                if(salesMaterialList.size()>0) {
                    /*
                    MesSalesMaterial firstMaterial=salesMaterialList.get(0);
                    MesSalesMaterial newMaterial=new MesSalesMaterial();
                    newMaterial.setSalesId(firstMaterial.getSalesId());
                    List<MesSalesMaterial> allList = mesSalesMaterialMapper.selectMesSalesMaterialList(newMaterial);
                    ArrayList<Long> ids = new ArrayList<>();
                    for (MesSalesMaterial sales : allList) {
                        ids.add(sales.getId());
                    }*/
                    for (MesSalesMaterial sales : salesMaterialList) {
                        MesSalesMaterial oldSales = mesSalesMaterialMapper.selectMesSalesMaterialByOne(sales);
                        if (oldSales == null) {
                            sales.setMaterialCode(sales.getMaterialId());
                            sales.setMaterialName(sales.getProductName());
                            sales.setModel(sales.getProductModel());
                            sales.setCreateTime(date);
                            sales.setCreateBy(userName);
                            mesSalesMaterialMapper.insertMesSalesMaterial(sales);
                        } else {
                            /*
                            if(ids.contains(sales.getId())){
                                int i=ids.indexOf(sales.getId());
                                ids.set(i,0L);
                            }
                             */
                            sales.setId(oldSales.getId());
                            sales.setMaterialCode(sales.getMaterialId());
                            sales.setMaterialName(sales.getProductName());
                            sales.setModel(sales.getProductModel());
                            sales.setUpdateTime(date);
                            sales.setUpdateBy(userName);
                            mesSalesMaterialMapper.updateMesSalesMaterial(sales);
                        }
                    }
                }
            }catch (Exception e){
                System.out.println("---------销售产品保存错误------");
                e.printStackTrace();
            }
        }
    }

    /**
     * 查询销售产品清单
     *
     * @return 销售产品清单
     */
    @Override
    public MesSalesMaterial selectMesSalesMaterialByOne(MesSalesMaterial mesSalesMaterial)
    {
        return mesSalesMaterialMapper.selectMesSalesMaterialByOne(mesSalesMaterial);
    }



    @Override
    public MesSalesMaterial selectIndexMaterialInfo(MesSalesMaterial mesSalesMaterial)
    {
        return mesSalesMaterialMapper.selectIndexMaterialInfo(mesSalesMaterial);
    }

}
