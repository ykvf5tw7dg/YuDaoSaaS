package cn.iocoder.yudao.module.shop.service.point;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopMemberPointRecordPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopMemberPointRecordDO;
import cn.iocoder.yudao.module.shop.dal.mysql.point.ShopMemberPointRecordMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * 会员积分流水 Service 实现类。
 */
@Service
public class ShopMemberPointRecordServiceImpl implements ShopMemberPointRecordService {

    @Resource
    private ShopMemberPointRecordMapper memberPointRecordMapper;

    @Override
    public PageResult<ShopMemberPointRecordDO> getMemberPointRecordPage(ShopMemberPointRecordPageReqVO pageReqVO) {
        return memberPointRecordMapper.selectPage(pageReqVO);
    }

}
