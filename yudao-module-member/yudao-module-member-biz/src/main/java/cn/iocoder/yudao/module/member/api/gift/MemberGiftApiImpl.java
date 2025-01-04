package cn.iocoder.yudao.module.member.api.gift;

import cn.iocoder.yudao.module.member.controller.app.gift.vo.AppGiftSaveReqVO;
import cn.iocoder.yudao.module.member.service.gift.MemberGiftService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;

/**
 * 用户配置 API 实现类
 *
 * @author owen
 */
@Service
@Validated
public class MemberGiftApiImpl implements MemberGiftApi {

    @Resource
    private MemberGiftService giftService;

    @Override
    public void addGiftCard(Long userId, Integer price) {

        giftService.createGift(new AppGiftSaveReqVO()
                .setStatus(21)
                .setPrice(price)
                .setName("在线购买")
                .setActiveUserId(userId)
                .setActiveTime(LocalDateTime.now())
                .setValidStartTime(LocalDateTime.now())
                .setValidEndTime(LocalDateTime.now().plusYears(2))
        );
    }

}
