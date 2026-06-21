package cn.iocoder.yudao.module.shop.service.point;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopPointRulePageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopPointRuleSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopPointRuleDO;
import cn.iocoder.yudao.module.shop.dal.mysql.point.ShopPointRuleMapper;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_POINT_RULE_EFFECTIVE_TIME_INVALID;
import static cn.iocoder.yudao.module.shop.enums.ErrorCodeConstants.SHOP_POINT_RULE_NOT_EXISTS;
import static cn.iocoder.yudao.module.shop.enums.ShopLogRecordConstants.*;

/**
 * 积分规则 Service 实现类。
 */
@Service
public class ShopPointRuleServiceImpl implements ShopPointRuleService {

    @Resource
    private ShopPointRuleMapper pointRuleMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_POINT_RULE_TYPE, subType = SHOP_POINT_RULE_CREATE_SUB_TYPE, bizNo = "{{#pointRule.id}}",
            success = "创建积分规则 {{#pointRule.name}}")
    public Long createPointRule(ShopPointRuleSaveReqVO createReqVO) {
        validateEffectiveTime(createReqVO);
        ShopPointRuleDO pointRule = BeanUtils.toBean(createReqVO, ShopPointRuleDO.class);
        pointRuleMapper.insert(pointRule);
        disableOtherEnabledRulesIfNeeded(pointRule.getId(), pointRule.getStatus());
        LogRecordContext.putVariable("pointRule", pointRule);
        return pointRule.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = SHOP_POINT_RULE_TYPE, subType = SHOP_POINT_RULE_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}",
            success = "修改积分规则 {{#updateReqVO.name}}")
    public void updatePointRule(ShopPointRuleSaveReqVO updateReqVO) {
        validatePointRuleExists(updateReqVO.getId());
        validateEffectiveTime(updateReqVO);
        ShopPointRuleDO updateObj = BeanUtils.toBean(updateReqVO, ShopPointRuleDO.class);
        pointRuleMapper.updateById(updateObj);
        disableOtherEnabledRulesIfNeeded(updateObj.getId(), updateObj.getStatus());
    }

    @Override
    @LogRecord(type = SHOP_POINT_RULE_TYPE, subType = SHOP_POINT_RULE_DELETE_SUB_TYPE, bizNo = "{{#id}}",
            success = "删除积分规则 {{#id}}")
    public void deletePointRule(Long id) {
        validatePointRuleExists(id);
        pointRuleMapper.deleteById(id);
    }

    @Override
    @LogRecord(type = SHOP_POINT_RULE_TYPE, subType = SHOP_POINT_RULE_DELETE_LIST_SUB_TYPE, bizNo = "0",
            success = "批量删除积分规则 {{#ids}}")
    public void deletePointRuleList(List<Long> ids) {
        ids.forEach(this::validatePointRuleExists);
        pointRuleMapper.deleteByIds(ids);
    }

    @Override
    public PageResult<ShopPointRuleDO> getPointRulePage(ShopPointRulePageReqVO pageReqVO) {
        return pointRuleMapper.selectPage(pageReqVO);
    }

    @Override
    public ShopPointRuleDO getPointRule(Long id) {
        return pointRuleMapper.selectById(id);
    }

    @Override
    public void validatePointRuleExists(Long id) {
        if (id == null || pointRuleMapper.selectById(id) == null) {
            throw exception(SHOP_POINT_RULE_NOT_EXISTS);
        }
    }

    private void disableOtherEnabledRulesIfNeeded(Long id, Integer status) {
        if (!CommonStatusEnum.isEnable(status)) {
            return;
        }
        pointRuleMapper.disableEnabledRuleExcludeId(id);
    }

    private void validateEffectiveTime(ShopPointRuleSaveReqVO reqVO) {
        if (reqVO.getEffectiveStartTime() == null || reqVO.getEffectiveEndTime() == null) {
            return;
        }
        if (reqVO.getEffectiveEndTime().isBefore(reqVO.getEffectiveStartTime())) {
            throw exception(SHOP_POINT_RULE_EFFECTIVE_TIME_INVALID);
        }
    }

}
