package cn.iocoder.yudao.module.shop.service.member;

import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberPointAdjustReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.member.ShopMemberDO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopMemberPointRecordDO;
import cn.iocoder.yudao.module.shop.dal.mysql.member.ShopMemberMapper;
import cn.iocoder.yudao.module.shop.dal.mysql.point.ShopMemberPointRecordMapper;
import cn.iocoder.yudao.module.shop.enums.point.ShopPointBizTypeEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ShopMemberServiceImplTest {

    private ShopMemberMapper memberMapper;
    private ShopMemberPointRecordMapper pointRecordMapper;
    private ShopMemberServiceImpl memberService;

    @BeforeEach
    void setUp() {
        memberMapper = mock(ShopMemberMapper.class);
        pointRecordMapper = mock(ShopMemberPointRecordMapper.class);
        memberService = new ShopMemberServiceImpl();
        ReflectionTestUtils.setField(memberService, "memberMapper", memberMapper);
        ReflectionTestUtils.setField(memberService, "pointRecordMapper", pointRecordMapper);
    }

    @Test
    void adjustMemberPoint_deductsPointAndWritesManualRecord() {
        ShopMemberDO member = new ShopMemberDO();
        member.setId(1L);
        member.setPoint(20);
        when(memberMapper.selectById(1L)).thenReturn(member);

        ShopMemberPointAdjustReqVO reqVO = new ShopMemberPointAdjustReqVO();
        reqVO.setMemberId(1L);
        reqVO.setPointDelta(-5);
        reqVO.setReason("手动修正");
        memberService.adjustMemberPoint(reqVO);

        ArgumentCaptor<ShopMemberDO> memberCaptor = ArgumentCaptor.forClass(ShopMemberDO.class);
        verify(memberMapper).updateById(memberCaptor.capture());
        assertEquals(1L, memberCaptor.getValue().getId());
        assertEquals(15, memberCaptor.getValue().getPoint());

        ArgumentCaptor<ShopMemberPointRecordDO> recordCaptor = ArgumentCaptor.forClass(ShopMemberPointRecordDO.class);
        verify(pointRecordMapper).insert(recordCaptor.capture());
        assertEquals(1L, recordCaptor.getValue().getMemberId());
        assertEquals(ShopPointBizTypeEnum.ADMIN_DEDUCT.getType(), recordCaptor.getValue().getBizType());
        assertEquals("-5", String.valueOf(recordCaptor.getValue().getPointDelta()));
        assertEquals(15, recordCaptor.getValue().getPointAfter());
        assertEquals("手动修正", recordCaptor.getValue().getReason());
    }

}
