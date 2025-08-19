package com.ruoyi.mes.sales.service;



import com.ruoyi.mes.order.domain.MesOrder;
import com.ruoyi.mes.sales.domain.Sales;

import java.math.BigDecimal;
import java.util.List;

public interface ISalesService {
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
     * 查询公告列表
     *
     * @param sales 设备信息
     * @return 设备集合
     */
    List<Sales> selectSalesList(Sales sales);

    /**
     * 新增公告
     *
     * @param sales 设备信息
     * @return 结果
     */
    int insertSales(Sales sales);

    /**
     * 修改公告
     *
     * @param sales 设备信息
     * @return 结果
     */
    int updateSales(Sales sales);

    /**
     * 删除公告信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteSalesByIds(String ids);

    /**
     * 更新库存数量
     *
     * @return 结果
     */
    void updateStock(String sales, Long materialId, BigDecimal stockNum);

    /**
     * 更新销售订单物料清单，及销售物料表中已完成或未完成数量
     */
    void updateSalesMaterial(String salesMaterial);

    void updateSales4Order(MesOrder mesOrder);


    int queren(String ids);

}
