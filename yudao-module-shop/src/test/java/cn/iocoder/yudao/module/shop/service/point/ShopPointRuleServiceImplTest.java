package cn.iocoder.yudao.module.shop.service.point;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopPointRuleSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopPointRuleDO;
import cn.iocoder.yudao.module.shop.dal.mysql.point.ShopPointRuleMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopPointRuleServiceImplTest {

    private ShopPointRuleMapper pointRuleMapper;
    private ShopPointRuleServiceImpl pointRuleService;

    @BeforeEach
    void setUp() {
        pointRuleMapper = mock(ShopPointRuleMapper.class);
        pointRuleService = new ShopPointRuleServiceImpl();
        ReflectionTestUtils.setField(pointRuleService, "pointRuleMapper", pointRuleMapper);
    }

    @Test
    void updatePointRule_whenEnabled_disablesOtherEnabledRules() {
        ShopPointRuleDO existing = new ShopPointRuleDO();
        existing.setId(2L);
        when(pointRuleMapper.selectById(2L)).thenReturn(existing);

        ShopPointRuleSaveReqVO reqVO = new ShopPointRuleSaveReqVO();
        reqVO.setId(2L);
        reqVO.setName("端午积分活动");
        reqVO.setRate(new BigDecimal("2.00"));
        reqVO.setRoundingMode(10);
        reqVO.setStatus(CommonStatusEnum.ENABLE.getStatus());

        pointRuleService.updatePointRule(reqVO);

        verify(pointRuleMapper).updateById(argThat((ShopPointRuleDO rule) ->
                rule.getId().equals(2L) && CommonStatusEnum.isEnable(rule.getStatus())));
        verify(pointRuleMapper).disableEnabledRuleExcludeId(2L);
    }

}
