package cn.iocoder.yudao.module.shop.service.setting;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.shop.controller.admin.setting.vo.ShopSettingRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.setting.vo.ShopSettingSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopPointRuleDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.setting.ShopSettingDO;
import cn.iocoder.yudao.module.shop.dal.mysql.point.ShopPointRuleMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.setting.ShopSettingMapper;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;

import static cn.iocoder.yudao.module.shop.enums.ShopLogRecordConstants.*;

/**
 * Shop 业务设置 Service 实现类。
 */
@Service
public class ShopSettingServiceImpl implements ShopSettingService {

    private static final String DEFAULT_WARNING_STOCK_COUNT_KEY = "default_warning_stock_count";
    private static final int DEFAULT_WARNING_STOCK_COUNT = 10;

    @Resource
    private ShopSettingMapper settingMapper;
    @Resource
    private ShopPointRuleMapper pointRuleMapper;

    @Override
    public ShopSettingRespVO getSetting() {
        ShopSettingRespVO respVO = new ShopSettingRespVO();
        respVO.setWarningStockCount(getDefaultWarningStockCount());
        ShopPointRuleDO pointRule = pointRuleMapper.selectEnabledRuleExcludeId(null);
        if (pointRule == null) {
            respVO.setPointRuleName("全局积分规则");
            respVO.setRate(BigDecimal.ONE);
            respVO.setRoundingMode(10);
            return respVO;
        }
        respVO.setPointRuleId(pointRule.getId());
        respVO.setPointRuleName(pointRule.getName());
        respVO.setRate(pointRule.getRate());
        respVO.setRoundingMode(pointRule.getRoundingMode());
        respVO.setRemark(pointRule.getRemark());
        return respVO;
    }

    @Override
    @LogRecord(type = SHOP_SETTING_TYPE, subType = SHOP_SETTING_UPDATE_SUB_TYPE, bizNo = "0",
            success = "修改 Shop 业务设置")
    public void updateSetting(ShopSettingSaveReqVO updateReqVO) {
        updateDefaultWarningStockCount(updateReqVO.getWarningStockCount());
        if (StringUtils.hasText(updateReqVO.getPointRuleName())
                && updateReqVO.getRate() != null
                && updateReqVO.getRoundingMode() != null) {
            updateEnabledPointRule(updateReqVO);
        }
    }

    @Override
    public Integer getDefaultWarningStockCount() {
        ShopSettingDO setting = settingMapper.selectByKeyNameAndTenantId(DEFAULT_WARNING_STOCK_COUNT_KEY,
                getCurrentTenantIdOrSystem());
        if (setting == null || setting.getSettingValue() == null) {
            return DEFAULT_WARNING_STOCK_COUNT;
        }
        return Integer.parseInt(setting.getSettingValue());
    }

    @Override
    public void updateDefaultWarningStockCount(Integer warningStockCount) {
        Long tenantId = getCurrentTenantIdOrSystem();
        ShopSettingDO setting = settingMapper.selectByKeyNameAndTenantId(DEFAULT_WARNING_STOCK_COUNT_KEY, tenantId);
        if (setting == null) {
            setting = new ShopSettingDO();
            setting.setKeyName(DEFAULT_WARNING_STOCK_COUNT_KEY);
            setting.setRemark("默认库存预警数量");
            setting.setSettingValue(String.valueOf(warningStockCount));
            setting.setTenantId(tenantId);
            settingMapper.insert(setting);
            return;
        }
        ShopSettingDO updateObj = new ShopSettingDO();
        updateObj.setId(setting.getId());
        updateObj.setSettingValue(String.valueOf(warningStockCount));
        settingMapper.updateById(updateObj);
    }

    private void updateEnabledPointRule(ShopSettingSaveReqVO updateReqVO) {
        ShopPointRuleDO pointRule = pointRuleMapper.selectEnabledRuleExcludeId(null);
        if (pointRule == null) {
            pointRule = new ShopPointRuleDO();
            pointRule.setName(updateReqVO.getPointRuleName());
            pointRule.setRate(updateReqVO.getRate());
            pointRule.setRoundingMode(updateReqVO.getRoundingMode());
            pointRule.setStatus(CommonStatusEnum.ENABLE.getStatus());
            pointRule.setRemark(updateReqVO.getRemark());
            pointRuleMapper.insert(pointRule);
            return;
        }
        ShopPointRuleDO updateObj = new ShopPointRuleDO();
        updateObj.setId(pointRule.getId());
        updateObj.setName(updateReqVO.getPointRuleName());
        updateObj.setRate(updateReqVO.getRate());
        updateObj.setRoundingMode(updateReqVO.getRoundingMode());
        updateObj.setStatus(CommonStatusEnum.ENABLE.getStatus());
        updateObj.setRemark(updateReqVO.getRemark());
        pointRuleMapper.updateById(updateObj);
    }

    private Long getCurrentTenantIdOrSystem() {
        Long tenantId = TenantContextHolder.getTenantId();
        return tenantId != null ? tenantId : 0L;
    }

}
