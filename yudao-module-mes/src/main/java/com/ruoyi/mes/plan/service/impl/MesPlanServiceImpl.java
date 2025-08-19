package com.ruoyi.mes.plan.service.impl;

import java.util.List;

import com.alibaba.fastjson.JSON;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.order.service.IMesOrderService;
import com.ruoyi.mes.sales.domain.Sales;
import com.ruoyi.mes.sales.service.ISalesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.mes.plan.mapper.MesPlanMapper;
import com.ruoyi.mes.plan.domain.MesPlan;
import com.ruoyi.mes.plan.service.IMesPlanService;
import com.ruoyi.common.core.text.Convert;

/**
 * 生产计划Service业务层处理
 * 
 * @author robin
 * @date 2022-12-14
 */
@Service
public class MesPlanServiceImpl implements IMesPlanService 
{
    @Autowired
    private MesPlanMapper mesPlanMapper;
    @Autowired
    private IMesOrderService iMesOrderService;

    /**
     * 查询生产计划
     * 
     * @param id 生产计划主键
     * @return 生产计划
     */
    @Override
    public MesPlan selectMesPlanById(Long id)
    {
        return mesPlanMapper.selectMesPlanById(id);
    }

    /**
     * 查询生产计划列表
     * 
     * @param mesPlan 生产计划
     * @return 生产计划
     */
    @Override
    public List<MesPlan> selectMesPlanList(MesPlan mesPlan)
    {
        return mesPlanMapper.selectMesPlanList(mesPlan);
    }

    /**
     * 新增生产计划
     * 
     * @param mesPlan 生产计划
     * @return 结果
     */
    @Autowired
    ISalesService iSalesService;
    @Override
    public int insertMesPlan(MesPlan mesPlan)
    {
        List<MesPlan> list = mesPlanMapper.selectMesPlanListCheck(mesPlan);
        if (list != null && list.size() > 0){
            return 1;
        }

        mesPlan.setCreateBy(ShiroUtils.getLoginName());
        mesPlan.setCreateTime(DateUtils.getNowDate());
        //更新销售订单物品已完成数量和未完成数量
        iSalesService.updateSalesMaterial(mesPlan.getMaterialList());
        if(iMesOrderService.batchUpdate2(mesPlan)>0) {
            //如果能够生成生产订单就更新销售订单状态为生产中
            List<MesOrder> orderList = JSON.parseArray(mesPlan.getMaterialList(), MesOrder.class);
            if (orderList.size() > 0) {
                for (MesOrder order : orderList) {
                    String[] codes = order.getSalesCodes().split(",");
                    for (String code : codes) {
                        Sales sales = iSalesService.selectSalesByCode(code);
                        if (sales != null) {
                            if (sales.getStatus().equals("1")) {
                                sales.setStatus("2");
                                iSalesService.updateSales(sales);
                            }
                        }
                    }
                }
            }
        }
        return mesPlanMapper.insertMesPlan(mesPlan);
    }

    /**
     * 修改生产计划
     * 
     * @param mesPlan 生产计划
     * @return 结果
     */
    @Override
    public int updateMesPlan(MesPlan mesPlan)
    {
        mesPlan.setUpdateBy(ShiroUtils.getLoginName());
        mesPlan.setUpdateTime(DateUtils.getNowDate());
        if(iMesOrderService.batchUpdate(mesPlan.getMaterialList())>0){
        }
        return mesPlanMapper.updateMesPlan(mesPlan);
    }

    @Override
    public int updateMesPlan2(MesPlan mesPlan) {
        return mesPlanMapper.updateMesPlan(mesPlan);
    }

    /**
     * 批量删除生产计划
     * 
     * @param ids 需要删除的生产计划主键
     * @return 结果
     */
    @Override
    public int deleteMesPlanByIds(String ids)
    {
        return mesPlanMapper.deleteMesPlanByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除生产计划信息
     * 
     * @param id 生产计划主键
     * @return 结果
     */
    @Override
    public int deleteMesPlanById(Long id)
    {
        return mesPlanMapper.deleteMesPlanById(id);
    }
}
