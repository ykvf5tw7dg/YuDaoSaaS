package cn.iocoder.yudao.module.crm.service.dealorder;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder.CrmDealOrderArchiveReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder.CrmDealOrderPageReqVO;
import cn.iocoder.yudao.module.crm.controller.admin.dealorder.vo.dealorder.CrmDealOrderSaveReqVO;
import cn.iocoder.yudao.module.crm.dal.dataobject.dealorder.CrmDealOrderDO;
import cn.iocoder.yudao.module.crm.dal.mysql.dealorder.CrmDealOrderMapper;
import cn.iocoder.yudao.module.crm.dal.redis.no.CrmNoRedisDAO;
import cn.iocoder.yudao.module.crm.enums.common.CrmBizTypeEnum;
import cn.iocoder.yudao.module.crm.enums.permission.CrmPermissionLevelEnum;
import cn.iocoder.yudao.module.crm.framework.permission.core.annotations.CrmPermission;
import cn.iocoder.yudao.module.crm.service.business.CrmBusinessService;
import cn.iocoder.yudao.module.crm.service.contact.CrmContactService;
import cn.iocoder.yudao.module.crm.service.customer.CrmCustomerService;
import cn.iocoder.yudao.module.crm.service.permission.CrmPermissionService;
import cn.iocoder.yudao.module.crm.service.permission.bo.CrmPermissionCreateReqBO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.crm.enums.ErrorCodeConstants.DEAL_ORDER_NOT_EXISTS;
import static cn.iocoder.yudao.module.crm.enums.ErrorCodeConstants.DEAL_ORDER_NO_EXISTS;
import static cn.iocoder.yudao.module.crm.enums.LogRecordConstants.*;

/**
 * CRM 成交订单 Service 实现类
 */
@Service
@Validated
public class CrmDealOrderServiceImpl implements CrmDealOrderService {

    @Resource
    private CrmDealOrderMapper dealOrderMapper;
    @Resource
    private CrmNoRedisDAO noRedisDAO;
    @Resource
    private CrmPermissionService crmPermissionService;
    @Resource
    private CrmCustomerService customerService;
    @Resource
    private CrmBusinessService businessService;
    @Resource
    private CrmContactService contactService;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_DEAL_ORDER_TYPE, subType = CRM_DEAL_ORDER_CREATE_SUB_TYPE, bizNo = "{{#dealOrder.id}}",
            success = CRM_DEAL_ORDER_CREATE_SUCCESS)
    public Long createDealOrder(CrmDealOrderSaveReqVO createReqVO, Long userId) {
        // 1.1 校验关联字段
        validateRelationDataExists(createReqVO);
        // 1.2 生成订单编号
        String no = ObjUtil.isNotNull(createReqVO.getNo()) ? createReqVO.getNo()
                : noRedisDAO.generate(CrmNoRedisDAO.DEAL_ORDER_PREFIX);
        if (dealOrderMapper.selectByNo(no) != null) {
            throw exception(DEAL_ORDER_NO_EXISTS);
        }

        // 2. 插入订单
        CrmDealOrderDO dealOrder = BeanUtils.toBean(createReqVO, CrmDealOrderDO.class)
                .setNo(no)
                .setArchived(Boolean.FALSE);
        dealOrderMapper.insert(dealOrder);

        // 3. 创建数据权限
        crmPermissionService.createPermission(new CrmPermissionCreateReqBO().setUserId(dealOrder.getOwnerUserId())
                .setBizType(CrmBizTypeEnum.CRM_DEAL_ORDER.getType()).setBizId(dealOrder.getId())
                .setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("dealOrder", dealOrder);
        return dealOrder.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_DEAL_ORDER_TYPE, subType = CRM_DEAL_ORDER_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}",
            success = CRM_DEAL_ORDER_UPDATE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_DEAL_ORDER, bizId = "#updateReqVO.id", level = CrmPermissionLevelEnum.WRITE)
    public void updateDealOrder(CrmDealOrderSaveReqVO updateReqVO) {
        Assert.notNull(updateReqVO.getId(), "订单编号不能为空");
        updateReqVO.setOwnerUserId(null); // 不允许更新的字段

        // 1.1 校验存在
        CrmDealOrderDO oldDealOrder = validateDealOrderExists(updateReqVO.getId());
        // 1.2 校验关联字段
        validateRelationDataExists(updateReqVO);

        // 2. 更新订单
        CrmDealOrderDO updateObj = BeanUtils.toBean(updateReqVO, CrmDealOrderDO.class);
        dealOrderMapper.updateById(updateObj);

        // 3. 记录操作日志上下文
        updateReqVO.setOwnerUserId(oldDealOrder.getOwnerUserId());
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT, BeanUtils.toBean(oldDealOrder, CrmDealOrderSaveReqVO.class));
        LogRecordContext.putVariable("dealOrderName", oldDealOrder.getName());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_DEAL_ORDER_TYPE, subType = CRM_DEAL_ORDER_DELETE_SUB_TYPE, bizNo = "{{#id}}",
            success = CRM_DEAL_ORDER_DELETE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_DEAL_ORDER, bizId = "#id", level = CrmPermissionLevelEnum.OWNER)
    public void deleteDealOrder(Long id) {
        // 1. 校验存在
        CrmDealOrderDO dealOrder = validateDealOrderExists(id);
        // 2. 删除订单 + 权限
        dealOrderMapper.deleteById(id);
        crmPermissionService.deletePermission(CrmBizTypeEnum.CRM_DEAL_ORDER.getType(), id);
        // 3. 日志变量
        LogRecordContext.putVariable("dealOrderName", dealOrder.getName());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_DEAL_ORDER_TYPE, subType = CRM_DEAL_ORDER_ARCHIVE_SUB_TYPE, bizNo = "{{#reqVO.id}}",
            success = CRM_DEAL_ORDER_ARCHIVE_SUCCESS)
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_DEAL_ORDER, bizId = "#reqVO.id", level = CrmPermissionLevelEnum.WRITE)
    public void archiveDealOrder(CrmDealOrderArchiveReqVO reqVO) {
        CrmDealOrderDO dealOrder = validateDealOrderExists(reqVO.getId());
        // 归档状态未变化时直接返回
        if (ObjUtil.equal(reqVO.getArchived(), dealOrder.getArchived())) {
            return;
        }
        CrmDealOrderDO update = new CrmDealOrderDO()
                .setId(reqVO.getId())
                .setArchived(reqVO.getArchived())
                .setArchiveReason(reqVO.getArchiveReason())
                .setArchiveTime(Boolean.TRUE.equals(reqVO.getArchived()) ? LocalDateTime.now() : null);
        dealOrderMapper.updateById(update);
        LogRecordContext.putVariable("dealOrder", dealOrder);
    }

    @Override
    @CrmPermission(bizType = CrmBizTypeEnum.CRM_DEAL_ORDER, bizId = "#id", level = CrmPermissionLevelEnum.READ)
    public CrmDealOrderDO getDealOrder(Long id) {
        return dealOrderMapper.selectById(id);
    }

    @Override
    public PageResult<CrmDealOrderDO> getDealOrderPage(CrmDealOrderPageReqVO pageReqVO, Long userId) {
        return dealOrderMapper.selectPage(pageReqVO, userId);
    }

    private CrmDealOrderDO validateDealOrderExists(Long id) {
        CrmDealOrderDO dealOrder = dealOrderMapper.selectById(id);
        if (dealOrder == null) {
            throw exception(DEAL_ORDER_NOT_EXISTS);
        }
        return dealOrder;
    }

    /**
     * 校验关联数据是否存在
     */
    private void validateRelationDataExists(CrmDealOrderSaveReqVO reqVO) {
        if (reqVO.getCustomerId() != null) {
            customerService.validateCustomer(reqVO.getCustomerId());
        }
        if (reqVO.getOwnerUserId() != null) {
            adminUserApi.validateUser(reqVO.getOwnerUserId());
        }
        if (reqVO.getBusinessId() != null) {
            businessService.validateBusiness(reqVO.getBusinessId());
        }
        if (reqVO.getContactId() != null) {
            contactService.validateContact(reqVO.getContactId());
        }
    }

}
