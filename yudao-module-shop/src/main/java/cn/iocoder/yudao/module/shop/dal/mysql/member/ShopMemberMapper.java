package cn.iocoder.yudao.module.shop.dal.mysql.member;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberPageReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.member.ShopMemberDO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.util.StringUtils;

/**
 * 会员 Mapper。
 */
@Mapper
public interface ShopMemberMapper extends BaseMapperX<ShopMemberDO> {

    /**
     * 分页查询会员。
     *
     * @param reqVO 会员分页查询条件
     * @return 会员分页结果
     */
    default PageResult<ShopMemberDO> selectPage(ShopMemberPageReqVO reqVO) {
        LambdaQueryWrapperX<ShopMemberDO> queryWrapper = new LambdaQueryWrapperX<ShopMemberDO>()
                .eqIfPresent(ShopMemberDO::getStatus, reqVO.getStatus())
                .orderByDesc(ShopMemberDO::getId);
        if (StringUtils.hasText(reqVO.getKeyword())) {
            queryWrapper.and(wrapper -> wrapper.like(ShopMemberDO::getName, reqVO.getKeyword())
                    .or()
                    .like(ShopMemberDO::getMobile, reqVO.getKeyword()));
        }
        return selectPage(reqVO, queryWrapper);
    }

    /**
     * 根据手机号查询会员。
     *
     * @param mobile 手机号
     * @return 会员
     */
    default ShopMemberDO selectByMobile(String mobile) {
        return selectOne(ShopMemberDO::getMobile, mobile);
    }

    default int adjustPoint(Long id, Integer delta) {
        return update(null, new LambdaUpdateWrapper<ShopMemberDO>()
                .eq(ShopMemberDO::getId, id)
                .setSql("`point` = GREATEST(`point` + " + delta + ", 0)"));
    }

}
