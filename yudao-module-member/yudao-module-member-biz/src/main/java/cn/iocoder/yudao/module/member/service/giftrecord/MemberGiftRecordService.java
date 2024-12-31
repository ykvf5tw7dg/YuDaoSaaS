package cn.iocoder.yudao.module.member.service.giftrecord;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.member.controller.admin.giftrecord.vo.MemberGiftRecordPageReqVO;
import cn.iocoder.yudao.module.member.controller.app.giftrecord.vo.AppMemberGiftRecordPageReqVO;
import cn.iocoder.yudao.module.member.dal.dataobject.giftrecord.MemberGiftRecordDO;
import cn.iocoder.yudao.module.member.enums.giftrecord.MemberGiftRecordBizTypeEnum;

/**
 * 用户积分记录 Service 接口
 *
 * @author QingX
 */
public interface MemberGiftRecordService {

    /**
     * 【管理员】获得积分记录分页
     *
     * @param pageReqVO 分页查询
     * @return 签到记录分页
     */
   PageResult<MemberGiftRecordDO> getGiftRecordPage(MemberGiftRecordPageReqVO pageReqVO);

    /**
     * 【会员】获得余额记录分页
     *
     * @param userId 用户编号
     * @param pageReqVO 分页查询
     * @return 签到记录分页
     */
    PageResult<MemberGiftRecordDO> getGiftRecordPage(Long userId, AppMemberGiftRecordPageReqVO pageReqVO);

    /**
     * 创建用户余额记录
     *
     * @param userId  用户ID
     * @param gift   变动余额
     * @param bizType 业务类型
     */
    //void createGiftRecord(Long userId, Integer gift, MemberGiftRecordBizTypeEnum bizType);
}
