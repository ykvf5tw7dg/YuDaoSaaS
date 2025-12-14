package cn.iocoder.yudao.module.sale.service.customer;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.module.sale.dal.mysql.customer.CxyCustomerMapper;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import cn.iocoder.yudao.module.sale.controller.admin.customer.vo.*;
import cn.iocoder.yudao.module.sale.dal.dataobject.customer.CxyCustomerDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.filterList;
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

    @Override
    public CxyCustomerImportRespVO importCustomerList(List<CxyCustomerImportExcelVO> importCustomers, CxyCustomerImportReqVO importReqVO) {
        // 校验非空
        importCustomers = filterList(importCustomers, item -> Objects.nonNull(item.getId()));
        if (CollUtil.isEmpty(importCustomers)) {
            throw exception(CUSTOMER_IMPORT_LIST_IS_EMPTY);
        }

        // 逐条处理
        CxyCustomerImportRespVO respVO = CxyCustomerImportRespVO.builder().createCustomerNames(new ArrayList<>())
                .updateCustomerNames(new ArrayList<>()).failureCustomerNames(new LinkedHashMap<>()).build();
        importCustomers.forEach(importCustomer -> {
            // 校验，判断是否有不符合的原因
            try {
                validateCustomerForCreate(importCustomer);
            } catch (ServiceException ex) {
                respVO.getFailureCustomerNames().put(importCustomer.getId() + " " + importCustomer.getName(), ex.getMessage());
                return;
            }
            // 情况一：判断如果不存在，在进行插入
            CxyCustomerDO existCustomer = cxyCustomerMapper.selectByCustomerId(importCustomer.getId());
            if (existCustomer == null) {
                // 1.1 插入客户信息
                CxyCustomerDO customer = initCustomer(importCustomer);
                cxyCustomerMapper.insert(customer);
                respVO.getCreateCustomerNames().add(importCustomer.getId() + " " + importCustomer.getName());
                // 1.3 记录操作日志
                //getSelf().importCustomerLog(customer, false);
                return;
            }

            // 情况二：如果存在，判断是否允许更新
            if (!importReqVO.getUpdateSupport()) {
                respVO.getFailureCustomerNames().put(importCustomer.getId() + " " + importCustomer.getName(),
                        StrUtil.format(CUSTOMER_NAME_EXISTS.getMsg(), importCustomer.getName()));
                return;
            }
            // 2.1 更新客户信息
            CxyCustomerDO updateCustomer = BeanUtils.toBean(importCustomer, CxyCustomerDO.class)
                    .setId(existCustomer.getId());
            cxyCustomerMapper.updateById(updateCustomer);
            respVO.getUpdateCustomerNames().add(importCustomer.getId() + " " + importCustomer.getName());
            // 2.2 记录操作日志
            //getSelf().importCustomerLog(updateCustomer, true);
        });
        return respVO;
    }

    // ======================= 校验相关 =======================

    private void validateCustomerForCreate(CxyCustomerImportExcelVO importCustomer) {
        // 校验客户名称不能为空
        if (StrUtil.isEmptyIfStr(importCustomer.getId()) || StrUtil.isEmptyIfStr(importCustomer.getName())) {
            throw exception(CUSTOMER_CREATE_ID_AND_NAME_NOT_NULL);
        }
    }

    /**
     * 初始化客户的通用字段
     *
     * @param customer    客户信息
     * @return 客户信息 DO
     */
    private static CxyCustomerDO initCustomer(Object customer) {
        return BeanUtils.toBean(customer, CxyCustomerDO.class);
    }

    /**
     * 获得自身的代理对象，解决 AOP 生效问题
     *
     * @return 自己
     */
    private CxyCustomerServiceImpl getSelf() {
        return SpringUtil.getBean(getClass());
    }
}
