package com.ruoyi.mes.customer.service;

import com.ruoyi.mes.customer.domain.Customer;
import com.ruoyi.mes.supplier.domain.Supplier;

import java.util.List;

/**
 * 设备 服务层
 *
 * @author ruoyi
 */
public interface ICustomerService
{
    /**
     * 查询设备信息
     *
     * @param id 设备ID
     * @return 设备信息
     */
    Customer selectCustomerById(Long id);

    /**
     * 查询公告列表
     *
     * @param customer 设备信息
     * @return 设备集合
     */
    List<Customer> selectCustomerList(Customer customer);

    /**
     * 新增公告
     *
     * @param customer 设备信息
     * @return 结果
     */
    int insertCustomer(Customer customer);

    /**
     * 修改公告
     *
     * @param customer 设备信息
     * @return 结果
     */
    int updateCustomer(Customer customer);

    /**
     * 删除公告信息
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteCustomerByIds(String ids);
    /**
     * 导入用户数据
     *
     * @param userList 用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importData(List<Customer> userList, Boolean isUpdateSupport, String operName);
}
