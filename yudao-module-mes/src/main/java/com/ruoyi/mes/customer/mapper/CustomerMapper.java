package com.ruoyi.mes.customer.mapper;


import com.ruoyi.mes.customer.domain.Customer;

import java.util.List;

/**
 * 设备 数据层
 *
 * @author ruoyi
 */
public interface CustomerMapper
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    Customer selectCustomerById(Long id);

    /**
     * 查询设备列表
     *
     * @param customer 设备信息
     * @return 设备集合
     */
    List<Customer> selectCustomerList(Customer customer);

    /**
     * 新增设备
     *
     * @param customer 设备信息
     * @return 结果
     */
    int insertCustomer(Customer customer);

    /**
     * 修改设备
     *
     * @param customer 设备信息
     * @return 结果
     */
    int updateCustomer(Customer customer);

    /**
     * 批量删除设备
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteCustomerByIds(String[] ids);
}
