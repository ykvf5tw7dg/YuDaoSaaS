package cn.iocoder.yudao.module.member.api.gift;

import cn.iocoder.yudao.module.member.enums.giftrecord.MemberGiftRecordBizTypeEnum;

import jakarta.validation.constraints.Min;

/**
 * 用户积分的 API 接口
 *
 * @author owen
 */
public interface MemberGiftApi {

    /**
     * 增加用户积分
     *
     * @param userId  用户编号
     * @param price   积分
     */
    void addGiftCard(Long userId, Integer price);

}