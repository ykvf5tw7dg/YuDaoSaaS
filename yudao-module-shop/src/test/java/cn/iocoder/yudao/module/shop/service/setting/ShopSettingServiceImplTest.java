package cn.iocoder.yudao.module.shop.service.setting;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.module.shop.controller.admin.setting.vo.ShopSettingSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopPointRuleDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.setting.ShopSettingDO;
import cn.iocoder.yudao.module.shop.dal.mysql.point.ShopPointRuleMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.setting.ShopSettingMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopSettingServiceImplTest {

    private ShopSettingMapper settingMapper;
    private ShopPointRuleMapper pointRuleMapper;
    private ShopSettingServiceImpl settingService;

    @BeforeEach
    void setUp() {
        settingMapper = mock(ShopSettingMapper.class);
        pointRuleMapper = mock(ShopPointRuleMapper.class);
        settingService = new ShopSettingServiceImpl();
        ReflectionTestUtils.setField(settingService, "settingMapper", settingMapper);
        ReflectionTestUtils.setField(settingService, "pointRuleMapper", pointRuleMapper);
    }

    @Test
    void updateSetting_updatesWarningStockAndEnabledPointRuleTogether() {
        ShopSettingDO warningSetting = new ShopSettingDO();
        warningSetting.setId(1L);
        warningSetting.setKeyName("default_warning_stock_count");
        warningSetting.setSettingValue("10");
        ShopPointRuleDO pointRule = new ShopPointRuleDO();
        pointRule.setId(2L);
        when(settingMapper.selectByKeyNameAndTenantId("default_warning_stock_count", 0L)).thenReturn(warningSetting);
        when(pointRuleMapper.selectEnabledRuleExcludeId(null)).thenReturn(pointRule);

        ShopSettingSaveReqVO reqVO = new ShopSettingSaveReqVO();
        reqVO.setWarningStockCount(8);
        reqVO.setPointRuleName("全局积分规则");
        reqVO.setRate(new BigDecimal("2.5000"));
        reqVO.setRoundingMode(20);
        reqVO.setRemark("测试规则");
        settingService.updateSetting(reqVO);

        ArgumentCaptor<ShopSettingDO> settingCaptor = ArgumentCaptor.forClass(ShopSettingDO.class);
        verify(settingMapper).updateById(settingCaptor.capture());
        assertEquals(1L, settingCaptor.getValue().getId());
        assertEquals("8", settingCaptor.getValue().getSettingValue());

        ArgumentCaptor<ShopPointRuleDO> pointRuleCaptor = ArgumentCaptor.forClass(ShopPointRuleDO.class);
        verify(pointRuleMapper).updateById(pointRuleCaptor.capture());
        assertEquals(2L, pointRuleCaptor.getValue().getId());
        assertEquals("全局积分规则", pointRuleCaptor.getValue().getName());
        assertEquals(new BigDecimal("2.5000"), pointRuleCaptor.getValue().getRate());
        assertEquals(20, pointRuleCaptor.getValue().getRoundingMode());
        assertEquals(CommonStatusEnum.ENABLE.getStatus(), pointRuleCaptor.getValue().getStatus());
        assertEquals("测试规则", pointRuleCaptor.getValue().getRemark());
    }

}
