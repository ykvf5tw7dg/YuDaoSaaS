package cn.iocoder.yudao.module.sale.service.customer;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.sale.controller.admin.customer.vo.*;
import cn.iocoder.yudao.module.sale.dal.dataobject.customer.CxyCustomerDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 订单 Service 接口
 *
 * @author 芋道源码
 */
public interface CxyCustomerService {

    /**
     * 创建订单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCustomer(@Valid CxyCustomerReqVO createReqVO);

    /**
     * 更新订单
     *
     * @param updateReqVO 更新信息
     */
    void updateCustomer(@Valid CxyCustomerReqVO updateReqVO);

    /**
     * 删除订单
     *
     * @param id 编号
     */
    void deleteCustomer(Long id);

    /**
    * 批量删除订单
    *
    * @param ids 编号
    */
    void deleteCustomerListByIds(List<Long> ids);

    /**
     * 获得订单
     *
     * @param id 编号
     * @return 订单
     */
    CxyCustomerDO getCustomer(Long id);

    /**
     * 获得订单分页
     *
     * @param pageReqVO 分页查询
     * @return 订单分页
     */
    PageResult<CxyCustomerDO> getCustomerPage(CxyCustomerPageReqVO pageReqVO);

    /**
     * 批量导入客户
     *
     * @param importCustomers 导入客户列表
     * @return 导入结果
     */
    CxyCustomerImportRespVO importCustomerList(List<CxyCustomerImportExcelVO> importCustomers, CxyCustomerImportReqVO importReqVO);


}
