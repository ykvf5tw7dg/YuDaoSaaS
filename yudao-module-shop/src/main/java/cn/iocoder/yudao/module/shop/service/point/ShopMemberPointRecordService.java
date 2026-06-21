package cn.iocoder.yudao.module.shop.service.point;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopMemberPointRecordPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopMemberPointRecordDO;

/**
 * 会员积分流水 Service 接口。
 */
public interface ShopMemberPointRecordService {

    /**
     * 获取会员积分流水分页。
     *
     * @param pageReqVO 会员积分流水分页查询参数
     * @return 会员积分流水分页
     */
    PageResult<ShopMemberPointRecordDO> getMemberPointRecordPage(ShopMemberPointRecordPageReqVO pageReqVO);

}
