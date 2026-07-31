package cn.iocoder.yudao.module.fire.service.feedbacklog;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import cn.iocoder.yudao.module.fire.controller.admin.feedbacklog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.feedbacklog.FeedbacklogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.fire.dal.mysql.feedbacklog.FeedbacklogMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.fire.enums.ErrorCodeConstants.*;

/**
 * 反馈日志 Service 实现类
 *
 * @author eli
 */
@Service
@Validated
public class FeedbacklogServiceImpl implements FeedbacklogService {

    @Resource
    private FeedbacklogMapper feedbacklogMapper;

    @Override
    public Long createFeedbacklog(FeedbacklogSaveReqVO createReqVO) {
        // 插入
        FeedbacklogDO feedbacklog = BeanUtils.toBean(createReqVO, FeedbacklogDO.class);
        feedbacklogMapper.insert(feedbacklog);
        // 返回
        return feedbacklog.getId();
    }

    @Override
    public void updateFeedbacklog(FeedbacklogSaveReqVO updateReqVO) {
        // 校验存在
        validateFeedbacklogExists(updateReqVO.getId());
        // 更新
        FeedbacklogDO updateObj = BeanUtils.toBean(updateReqVO, FeedbacklogDO.class);
        feedbacklogMapper.updateById(updateObj);
    }

    @Override
    public void deleteFeedbacklog(Long id) {
        // 校验存在
        validateFeedbacklogExists(id);
        // 删除
        feedbacklogMapper.deleteById(id);
    }

    @Override
    public void deleteFeedbacklogListByIds(List<Long> ids) {
        // 删除
        feedbacklogMapper.deleteByIds(ids);
    }

    private void validateFeedbacklogExists(Long id) {
        if (feedbacklogMapper.selectById(id) == null) {
            throw exception(FEEDBACKLOG_NOT_EXISTS);
        }
    }

    @Override
    public FeedbacklogDO getFeedbacklog(Long id) {
        return feedbacklogMapper.selectById(id);
    }

    @Override
    public PageResult<FeedbacklogDO> getFeedbacklogPage(FeedbacklogPageReqVO pageReqVO) {
        return feedbacklogMapper.selectPage(pageReqVO);
    }

    @Override
    public List<FeedbacklogDO> getFeedbacklogListByDeviceId(Long deviceId) {
        return feedbacklogMapper.selectListByDeviceId(deviceId);
    }

}
