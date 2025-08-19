package com.ruoyi.mes.sales.mapper;


import com.ruoyi.mes.sales.domain.Sales;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface SalesMapper {
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    Sales selectSalesById(Long id);
    /**
     * 查询设备信息
     *
     * @param code 设备Code
     * @return 设备信息
     */
    Sales selectSalesByCode(String code);

    /**
     * 查询设备列表
     *
     * @param sales 设备信息
     * @return 设备集合
     */
    List<Sales> selectSalesList(Sales sales);

    /**
     * 新增设备
     *
     * @param sales 设备信息
     * @return 结果
     */
    int insertSales(Sales sales);

    /**
     * 修改设备
     *
     * @param sales 设备信息
     * @return 结果
     */
    int updateSales(Sales sales);

    /**
     * 批量删除设备
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteSalesByIds(String[] ids);

    int queren(@Param("ids") String ids);


    Sales selectSalesBySaleOrderCode(String code);

}
