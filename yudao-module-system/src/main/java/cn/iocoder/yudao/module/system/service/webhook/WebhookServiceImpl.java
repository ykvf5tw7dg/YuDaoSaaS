package cn.iocoder.yudao.module.system.service.webhook;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.system.dal.redis.RedisKeyConstants;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.system.controller.admin.webhook.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.webhook.WebhookDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.system.dal.mysql.webhook.WebhookMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

/**
 * webhook Service 实现类
 *
 * @author 润扬精密
 */
@Service
@Validated
public class WebhookServiceImpl implements WebhookService {

    @Resource
    private WebhookMapper webhookMapper;

    @Override
    public Long createWebhook(WebhookSaveReqVO createReqVO) {
        // 插入
        WebhookDO webhook = BeanUtils.toBean(createReqVO, WebhookDO.class);
        webhookMapper.insert(webhook);

        // 返回
        return webhook.getId();
    }

    @Override
    public void updateWebhook(WebhookSaveReqVO updateReqVO) {
        // 校验存在
        validateWebhookExists(updateReqVO.getId());
        // 更新
        WebhookDO updateObj = BeanUtils.toBean(updateReqVO, WebhookDO.class);
        webhookMapper.updateById(updateObj);
    }

    @Override
    public void deleteWebhook(Long id) {
        // 校验存在
        validateWebhookExists(id);
        // 删除
        webhookMapper.deleteById(id);
    }

    @Override
        public void deleteWebhookListByIds(List<Long> ids) {
        // 校验存在
        validateWebhookExists(ids);
        // 删除
        webhookMapper.deleteByIds(ids);
        }

    private void validateWebhookExists(List<Long> ids) {
        List<WebhookDO> list = webhookMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(WEBHOOK_NOT_EXISTS);
        }
    }

    private void validateWebhookExists(Long id) {
        if (webhookMapper.selectById(id) == null) {
            throw exception(WEBHOOK_NOT_EXISTS);
        }
    }

    @Override
    public WebhookDO getWebhook(Long id) {
        return webhookMapper.selectById(id);
    }

    @Override
//    @Cacheable(cacheNames = RedisKeyConstants.GROUP_NOTICE, key = "#bizName",
//            unless = "#result == null")
    public WebhookDO getWebhookByBizName(String bizName) {
        LambdaQueryWrapper<WebhookDO> queryWrapper = new LambdaQueryWrapper<WebhookDO>()
                .eq(WebhookDO::getBizName, bizName)
                .eq(WebhookDO::getStatus, "0");// 启用
        return webhookMapper.selectOne(queryWrapper);
    }

    @Override
    public PageResult<WebhookDO> getWebhookPage(WebhookPageReqVO pageReqVO) {
        return webhookMapper.selectPage(pageReqVO);
    }

}