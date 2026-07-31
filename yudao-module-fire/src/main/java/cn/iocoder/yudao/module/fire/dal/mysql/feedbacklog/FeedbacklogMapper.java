package cn.iocoder.yudao.module.fire.dal.mysql.feedbacklog;

import java.util.List;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.feedbacklog.FeedbacklogDO;
import cn.iocoder.yudao.module.fire.controller.admin.feedbacklog.vo.*;
import org.apache.ibatis.annotations.Mapper;

/**
 * 反馈日志 Mapper
 *
 * @author eli
 */
@Mapper
public interface FeedbacklogMapper extends BaseMapperX<FeedbacklogDO> {

    default PageResult<FeedbacklogDO> selectPage(FeedbacklogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FeedbacklogDO>()
                .eqIfPresent(FeedbacklogDO::getDeviceId, reqVO.getDeviceId())
                .likeIfPresent(FeedbacklogDO::getDeviceName, reqVO.getDeviceName())
                .likeIfPresent(FeedbacklogDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(FeedbacklogDO::getFeedbackType, reqVO.getFeedbackType())
                .eqIfPresent(FeedbacklogDO::getSource, reqVO.getSource())
                .betweenIfPresent(FeedbacklogDO::getFeedbackTime, reqVO.getFeedbackTime())
                .orderByDesc(FeedbacklogDO::getId));
    }

    /**
     * 按设备查询反馈日志列表（设备详情 tab 用）
     */
    default List<FeedbacklogDO> selectListByDeviceId(Long deviceId) {
        return selectList(new LambdaQueryWrapperX<FeedbacklogDO>()
                .eqIfPresent(FeedbacklogDO::getDeviceId, deviceId)
                .orderByDesc(FeedbacklogDO::getId));
    }

}
