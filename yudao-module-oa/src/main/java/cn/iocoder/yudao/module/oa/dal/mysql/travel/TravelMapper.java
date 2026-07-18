package cn.iocoder.yudao.module.oa.dal.mysql.travel;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.oa.dal.dataobject.travel.TravelDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.oa.controller.admin.travel.vo.*;

/**
 * 出差管理 Mapper
 *
 * @author gnomeshgh
 */
@Mapper
public interface TravelMapper extends BaseMapperX<TravelDO> {

    default PageResult<TravelDO> selectPage(TravelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<TravelDO>()
                .likeIfPresent(TravelDO::getTitle, reqVO.getTitle())
                .likeIfPresent(TravelDO::getTravelerName, reqVO.getTravelerName())
                .likeIfPresent(TravelDO::getDestination, reqVO.getDestination())
                .betweenIfPresent(TravelDO::getStartDate, reqVO.getStartDate())
                .betweenIfPresent(TravelDO::getEndDate, reqVO.getEndDate())
                .eqIfPresent(TravelDO::getStatus, reqVO.getStatus())
                .eqIfPresent(TravelDO::getTransportType, reqVO.getTransportType())
                .betweenIfPresent(TravelDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(TravelDO::getId));
    }

}
