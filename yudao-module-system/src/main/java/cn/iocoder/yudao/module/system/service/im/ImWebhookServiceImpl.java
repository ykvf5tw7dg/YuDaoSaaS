package cn.iocoder.yudao.module.system.service.im;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.im.vo.webhook.ImWebhookPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.im.vo.webhook.ImWebhookSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.im.ImWebhookDO;
import cn.iocoder.yudao.module.system.dal.mysql.im.ImWebhookMapper;
import com.google.common.annotations.VisibleForTesting;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.IM_WEBHOOK_DISABLED;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.IM_WEBHOOK_NOT_EXISTS;

/**
 * IM Webhook Service 实现类
 *
 * @author 繁星源码
 */
@Service
@Validated
public class ImWebhookServiceImpl implements ImWebhookService {

    @Resource
    private ImWebhookMapper imWebhookMapper;

    @Override
    public Long createImWebhook(ImWebhookSaveReqVO createReqVO) {
        ImWebhookDO webhook = BeanUtils.toBean(createReqVO, ImWebhookDO.class);
        imWebhookMapper.insert(webhook);
        return webhook.getId();
    }

    @Override
    public void updateImWebhook(ImWebhookSaveReqVO updateReqVO) {
        validateImWebhookExists(updateReqVO.getId());
        ImWebhookDO updateObj = BeanUtils.toBean(updateReqVO, ImWebhookDO.class);
        imWebhookMapper.updateById(updateObj);
    }

    @Override
    public void deleteImWebhook(Long id) {
        validateImWebhookExists(id);
        imWebhookMapper.deleteById(id);
    }

    @Override
    public void deleteImWebhookList(List<Long> ids) {
        imWebhookMapper.deleteByIds(ids);
    }

    @Override
    public ImWebhookDO getImWebhook(Long id) {
        return imWebhookMapper.selectById(id);
    }

    @Override
    public PageResult<ImWebhookDO> getImWebhookPage(ImWebhookPageReqVO pageReqVO) {
        return imWebhookMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ImWebhookDO> getImWebhookList() {
        return imWebhookMapper.selectList();
    }

    @Override
    public List<ImWebhookDO> getImWebhookList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyList();
        }
        return imWebhookMapper.selectByIds(ids);
    }

    @Override
    public ImWebhookDO validateImWebhookEnabled(Long id) {
        ImWebhookDO webhook = imWebhookMapper.selectById(id);
        if (webhook == null) {
            throw exception(IM_WEBHOOK_NOT_EXISTS);
        }
        if (CommonStatusEnum.isDisable(webhook.getStatus())) {
            throw exception(IM_WEBHOOK_DISABLED);
        }
        return webhook;
    }

    @VisibleForTesting
    void validateImWebhookExists(Long id) {
        if (imWebhookMapper.selectById(id) == null) {
            throw exception(IM_WEBHOOK_NOT_EXISTS);
        }
    }

    /**
     * 凭证脱敏展示
     */
    public static String maskSecret(String value) {
        if (StrUtil.isBlank(value)) {
            return value;
        }
        if (value.length() <= 8) {
            return "****";
        }
        return value.substring(0, 4) + "****" + value.substring(value.length() - 4);
    }

}
