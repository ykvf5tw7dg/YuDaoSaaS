package cn.iocoder.yudao.module.fire.service.feedbacklog;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.fire.controller.admin.feedbacklog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.feedbacklog.FeedbacklogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * 反馈日志 Service 接口
 *
 * @author eli
 */
public interface FeedbacklogService {

    /**
     * 创建反馈日志
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createFeedbacklog(@Valid FeedbacklogSaveReqVO createReqVO);

    /**
     * 更新反馈日志
     *
     * @param updateReqVO 更新信息
     */
    void updateFeedbacklog(@Valid FeedbacklogSaveReqVO updateReqVO);

    /**
     * 删除反馈日志
     *
     * @param id 编号
     */
    void deleteFeedbacklog(Long id);

    /**
     * 批量删除反馈日志
     *
     * @param ids 编号
     */
    void deleteFeedbacklogListByIds(List<Long> ids);

    /**
     * 获得反馈日志
     *
     * @param id 编号
     * @return 反馈日志
     */
    FeedbacklogDO getFeedbacklog(Long id);

    /**
     * 获得反馈日志分页
     *
     * @param pageReqVO 分页查询
     * @return 反馈日志分页
     */
    PageResult<FeedbacklogDO> getFeedbacklogPage(FeedbacklogPageReqVO pageReqVO);

    /**
     * 按设备查询反馈日志列表（设备详情 tab 用）
     *
     * @param deviceId 设备编号
     * @return 反馈日志列表
     */
    List<FeedbacklogDO> getFeedbacklogListByDeviceId(Long deviceId);

}
