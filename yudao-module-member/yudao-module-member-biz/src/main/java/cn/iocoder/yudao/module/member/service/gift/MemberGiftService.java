package cn.iocoder.yudao.module.member.service.gift;

import jakarta.validation.*;

import cn.iocoder.yudao.module.member.controller.admin.gift.vo.GiftPageReqVO;
import cn.iocoder.yudao.module.member.controller.admin.gift.vo.GiftRespVO;
import cn.iocoder.yudao.module.member.controller.app.gift.vo.*;
import cn.iocoder.yudao.module.member.dal.dataobject.gift.GiftDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 礼品卡 Service 接口
 *
 * @author 梁栋
 */
public interface MemberGiftService {

    /**
     * 创建礼品卡
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createGift(@Valid AppGiftSaveReqVO createReqVO);

    /**
     * 更新礼品卡
     *
     * @param updateReqVO 更新信息
     */
    void updateGift(@Valid AppGiftSaveReqVO updateReqVO);

    /**
     * 删除礼品卡
     *
     * @param id 编号
     */
    void deleteGift(Long id);

    /**
     * 获得礼品卡
     *
     */
    //GiftDO getGift(Long id);
    Integer getCardActiveCount(Long userId, Integer cardStatus);
    GiftDO getGiftById(Long userId, Long giftId);
    GiftDO getEmptyGiftByKey(String key);

    void updateGiftUse(GiftDO giftDO);

    GiftDO getGiftById(Long giftId);
    /**
     * 获得礼品卡分页
     *
     * @param pageReqVO 分页查询
     * @return 礼品卡分页
     */
    PageResult<GiftDO> getGiftPage(AppGiftPageReqVO pageReqVO);

    PageResult<GiftDO> getGiftPage(GiftPageReqVO pageReqVO);
}