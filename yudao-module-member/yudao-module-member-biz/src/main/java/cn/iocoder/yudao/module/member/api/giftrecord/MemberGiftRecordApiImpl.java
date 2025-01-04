//package cn.iocoder.yudao.module.member.api.giftrecord;
//
//import cn.hutool.core.lang.Assert;
//import cn.iocoder.yudao.module.member.enums.giftrecord.MemberGiftRecordBizTypeEnum;
//import cn.iocoder.yudao.module.member.service.giftrecord.MemberGiftRecordService;
//import org.springframework.stereotype.Service;
//import org.springframework.validation.annotation.Validated;
//
//import jakarta.annotation.Resource;
//
//import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
//import static cn.iocoder.yudao.module.member.enums.ErrorCodeConstants.GIFT_RECORD_NOT_EXISTS;
//
///**
// * 用户积分的 API 实现类
// *
// * @author owen
// */
//@Service
//@Validated
//public class MemberGiftRecordApiImpl implements MemberGiftRecordApi {
//
//    @Resource
//    private MemberGiftRecordService memberGiftRecordService;
//
//    @Override
//    public void addGift(Long userId, Integer gift, Integer bizType, String bizId) {
//        Assert.isTrue(gift > 0);
//        MemberGiftRecordBizTypeEnum bizTypeEnum = MemberGiftRecordBizTypeEnum.getByType(bizType);
//        if (bizTypeEnum == null) {
//            throw exception(GIFT_RECORD_NOT_EXISTS);
//        }
//        memberGiftRecordService.createGiftRecord(userId, gift, bizTypeEnum);
//    }
//
//    @Override
//    public void reduceGift(Long userId, Integer gift, Integer bizType, String bizId) {
//        Assert.isTrue(gift > 0);
//        MemberGiftRecordBizTypeEnum bizTypeEnum = MemberGiftRecordBizTypeEnum.getByType(bizType);
//        if (bizTypeEnum == null) {
//            throw exception(GIFT_RECORD_NOT_EXISTS);
//        }
//        memberGiftRecordService.createGiftRecord(userId, -gift, bizTypeEnum);
//    }
//
//}