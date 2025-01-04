package cn.iocoder.yudao.module.member.service.gift;

import cn.iocoder.yudao.module.member.controller.admin.gift.vo.GiftPageReqVO;
import cn.iocoder.yudao.module.member.controller.admin.gift.vo.GiftRespVO;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import cn.iocoder.yudao.module.member.controller.app.gift.vo.*;
import cn.iocoder.yudao.module.member.dal.dataobject.gift.GiftDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.member.dal.mysql.gift.GiftMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.member.enums.ErrorCodeConstants.*;

/**
 * 礼品卡 Service 实现类
 *
 * @author 梁栋
 */
@Service
@Validated

public class MemberGiftServiceImpl implements MemberGiftService {

    @Resource
    private GiftMapper giftMapper;


    @Override
    public Long createGift(AppGiftSaveReqVO createReqVO) {
        // 插入
        GiftDO gift = BeanUtils.toBean(createReqVO, GiftDO.class);
        giftMapper.insert(gift);
        // 返回
        return gift.getId();
    }

    @Override
    public void updateGift(AppGiftSaveReqVO updateReqVO) {
        // 校验存在
//        validateGiftExists(updateReqVO.getId());
        // 更新
        GiftDO updateObj = BeanUtils.toBean(updateReqVO, GiftDO.class);
        giftMapper.updateById(updateObj);
    }

    @Override
    public void deleteGift(Long id) {
        // 校验存在
        validateGiftExists(id);
        // 删除
        giftMapper.deleteById(id);
    }

    private void validateGiftExists(Long id) {
        if (giftMapper.selectById(id) == null) {
            throw exception(GIFT_NOT_EXISTS);
        }
    }

    @Override
//    public GiftDO getGift(Long id) {
//        return giftMapper.selectById(id);
//    }

    public Integer getCardActiveCount(Long userId, Integer cardStatus){
        return giftMapper.selectCountByActiveId(userId, cardStatus).intValue();
    }

    public GiftDO getGiftById(Long userId, Long giftId) {
        return giftMapper.selectById(userId, giftId);
    }
    public GiftDO getGiftById(Long giftId) {
        return giftMapper.selectById(giftId);
    }

    public GiftDO getEmptyGiftByKey(String key) {
        return giftMapper.selectEmptyByKey(key);
    }

    public void updateGiftUse(GiftDO giftDO) {
        giftMapper.updateById(giftDO);
    }

    @Override
    public PageResult<GiftDO> getGiftPage(AppGiftPageReqVO pageReqVO) {
        return giftMapper.selectPage(pageReqVO);
    }

    public PageResult<GiftDO> getGiftPage(GiftPageReqVO pageReqVO){
        return giftMapper.selectPage(pageReqVO);
    }
}