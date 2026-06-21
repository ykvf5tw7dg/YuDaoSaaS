package cn.iocoder.yudao.module.shop.service.member;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberPointAdjustReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.member.ShopMemberDO;

import java.util.List;

/**
 * 会员 Service 接口。
 */
public interface ShopMemberService {

    /**
     * 创建会员。
     *
     * @param createReqVO 会员创建参数
     * @return 会员编号
     */
    Long createMember(ShopMemberSaveReqVO createReqVO);

    /**
     * 更新会员。
     *
     * @param updateReqVO 会员更新参数
     */
    void updateMember(ShopMemberSaveReqVO updateReqVO);

    /**
     * 手动调整会员积分。
     *
     * @param adjustReqVO 积分调整参数
     */
    void adjustMemberPoint(ShopMemberPointAdjustReqVO adjustReqVO);

    /**
     * 删除会员。
     *
     * @param id 会员编号
     */
    void deleteMember(Long id);

    /**
     * 批量删除会员。
     *
     * @param ids 会员编号列表
     */
    void deleteMemberList(List<Long> ids);

    /**
     * 获取会员分页。
     *
     * @param pageReqVO 会员分页查询参数
     * @return 会员分页
     */
    PageResult<ShopMemberDO> getMemberPage(ShopMemberPageReqVO pageReqVO);

    /**
     * 获取会员。
     *
     * @param id 会员编号
     * @return 会员
     */
    ShopMemberDO getMember(Long id);

    /**
     * 校验会员存在。
     *
     * @param id 会员编号
     */
    void validateMemberExists(Long id);

}
