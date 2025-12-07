package cn.iocoder.yudao.module.sale.service.customer;

import cn.iocoder.yudao.module.sale.dal.mysql.customer.CxyCustomerMapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import cn.iocoder.yudao.module.sale.controller.admin.customer.vo.*;
import cn.iocoder.yudao.module.sale.dal.dataobject.customer.CxyCustomerDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.sale.enums.ErrorCodeConstants.*;

/**
 * 订单 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class CxyCustomerServiceImpl implements CxyCustomerService {

    @Resource
    private CxyCustomerMapper cxyCustomerMapper;

    @Override
    public Long createCustomer(CxyCustomerReqVO createReqVO) {
        // 插入
        CxyCustomerDO order = BeanUtils.toBean(createReqVO, CxyCustomerDO.class);
        cxyCustomerMapper.insert(order);

        // 返回
        return order.getId();
    }

    @Override
    public void updateCustomer(CxyCustomerReqVO updateReqVO) {
        // 校验存在
        validateOrderExists(updateReqVO.getId());
        // 更新
        CxyCustomerDO updateObj = BeanUtils.toBean(updateReqVO, CxyCustomerDO.class);
        cxyCustomerMapper.updateById(updateObj);
    }

    @Override
    public void deleteCustomer(Long id) {
        // 校验存在
        validateOrderExists(id);
        // 删除
        cxyCustomerMapper.deleteById(id);
    }

    @Override
        public void deleteCustomerListByIds(List<Long> ids) {
        // 删除
        cxyCustomerMapper.deleteByIds(ids);
        }


    private void validateOrderExists(Long id) {
        if (cxyCustomerMapper.selectById(id) == null) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
    }

    @Override
    public CxyCustomerDO getCustomer(Long id) {
        return cxyCustomerMapper.selectById(id);
    }

    @Override
    public PageResult<CxyCustomerDO> getCustomerPage(CxyCustomerPageReqVO pageReqVO) {
        return cxyCustomerMapper.selectPage(pageReqVO);
    }

}
