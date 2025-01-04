package cn.iocoder.yudao.module.member.api.giftrecord;

import cn.iocoder.yudao.module.member.enums.giftrecord.MemberGiftRecordBizTypeEnum;

import jakarta.validation.constraints.Min;

/**
 * 用户积分的 API 接口
 *
 * @author owen
 */
public interface MemberGiftRecordApi {

    /**
     * 增加用户积分
     *
     * @param userId  用户编号
     * @param gift   积分
     * @param bizType 业务类型 {@link MemberGiftRecordBizTypeEnum}
     * @param bizId   业务编号
     */
    void addGift(Long userId, @Min(value = 1L, message = "积分必须是正数") Integer gift,
                  Integer bizType, String bizId);

    /**
     * 减少用户积分
     *
     * @param userId  用户编号
     * @param gift   积分
     * @param bizType 业务类型 {@link MemberGiftRecordBizTypeEnum}
     * @param bizId   业务编号
     */
    void reduceGift(Long userId, @Min(value = 1L, message = "积分必须是正数") Integer gift,
                     Integer bizType, String bizId);

}
