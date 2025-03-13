package cn.iocoder.yudao.module.haoka.service.smstask;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.haoka.api.liantong.util.StringUtils;
import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.superiorapi.SuperiorApiDO;
import cn.iocoder.yudao.module.haoka.service.superiorapi.SuperiorApiService;
import cn.iocoder.yudao.module.haoka.utils.SnowflakeId;
import cn.iocoder.yudao.module.system.api.sms.SmsSendApi;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import cn.iocoder.yudao.module.haoka.controller.admin.smstask.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.smstask.SmsTaskDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.haoka.dal.mysql.smstask.SmsTaskMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.haoka.enums.ErrorCodeConstants.*;

/**
 * 短信任务 Service 实现类
 *
 * @author 超级管理员
 */
@Slf4j
@Service
@Validated
public class SmsTaskServiceImpl implements SmsTaskService {

    @Resource
    private SmsTaskMapper smsTaskMapper;

    @Override
    public Long createSmsTask(SmsTaskSaveReqVO createReqVO) {
        // 插入
        SmsTaskDO smsTask = BeanUtils.toBean(createReqVO, SmsTaskDO.class);
        smsTask.setId(SnowflakeId.generate());
        smsTaskMapper.insert(smsTask);
        // 返回
        return smsTask.getId();
    }

    @Override
    public void updateSmsTask(SmsTaskSaveReqVO updateReqVO) {
        // 校验存在
        validateSmsTaskExists(updateReqVO.getId());
        // 更新
        SmsTaskDO updateObj = BeanUtils.toBean(updateReqVO, SmsTaskDO.class);
        smsTaskMapper.updateById(updateObj);
    }

    @Override
    public void deleteSmsTask(Long id) {
        // 校验存在
        validateSmsTaskExists(id);
        // 删除
        smsTaskMapper.deleteById(id);
    }

    private void validateSmsTaskExists(Long id) {
        if (smsTaskMapper.selectById(id) == null) {
            throw exception(SMS_TASK_NOT_EXISTS);
        }
    }

    @Override
    public SmsTaskDO getSmsTask(Long id) {
        return smsTaskMapper.selectById(id);
    }

    @Override
    public PageResult<SmsTaskDO> getSmsTaskPage(SmsTaskPageReqVO pageReqVO) {
        return smsTaskMapper.selectPage(pageReqVO);
    }


    @Resource
    private SmsSendApi smsSendApi;

    /**
     * @param orderStatus
     * @param orderId
     * @param source
     * @param onSaleProductId
     * @param refundStatus
     * @param callStatus
     * @param sentToPhone
     */
    @Async
    public void sendSMS(Long orderStatus, Long orderId, String source, Long onSaleProductId,
                        String refundStatus, Long callStatus, String sentToPhone, OrdersDO ordersDO) {
        try {
            List<SmsTaskDO> smsTaskDOList = smsTaskMapper
                    .selectList(new LambdaQueryWrapperX<SmsTaskDO>()
                            .eq(SmsTaskDO::getActive, true));

            if (CollectionUtil.isEmpty(smsTaskDOList)) {
                return;
            }
            for (SmsTaskDO smsTaskDO : smsTaskDOList) {
                if (smsTaskDO.getOrderStatus() != null &&
                        !smsTaskDO.getOrderStatus().equals(orderStatus)) {
                    continue;
                }

                if (smsTaskDO.getOrderSourceList() != null && source != null &&
                        !smsTaskDO.getOrderSourceList().contains(source)) {
                    continue;
                }

                if (smsTaskDO.getOrderOnSaleProductList() != null && onSaleProductId != null &&
                        !smsTaskDO.getOrderOnSaleProductList().contains(onSaleProductId.toString())) {
                    continue;
                }

                if (smsTaskDO.getRefundStatus() != null && refundStatus != null &&
                        !smsTaskDO.getRefundStatus().contains(refundStatus)) {
                    continue;
                }
                if (smsTaskDO.getCallStatus() != null && callStatus != null &&
                        !smsTaskDO.getCallStatus().equals(callStatus.intValue())) {
                    continue;
                }
                // logisticsInformation
                Map<String, Object> param = new HashMap<>();
                param.put("name", ordersDO.getIdCardName());
                param.put("phone", ordersDO.getPlanMobile());
                param.put("expresscorp", ordersDO.getTrackingCompany()==null?"--":ordersDO.getTrackingCompany());
                param.put("expressno", ordersDO.getTrackingNumber()==null?"--":ordersDO.getTrackingNumber());
                param.put("imgUrl", getImageUrl(ordersDO));
                smsSendApi.sendSingleSmsWithChannel(
                        sentToPhone,
                        smsTaskDO.getName(),
                        orderId,
                        smsTaskDO.getSmsTemplateCode(),
                        param,
                        smsTaskDO.getSmsChannelId()
                );
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }

    private String getImageUrl(OrdersDO ordersDO) {
        String orderCreateResponse = ordersDO.getOrderCreateResponse();
        // "{\"orderNo\":\"2965011263622670\",\"shortUrl\":\"https://uc.gtimg.cn/Dd0mWN07\"}"
        if (StringUtils.isEmpty(orderCreateResponse)) {
            return "";
        }
        JSONObject jsonObject = JSON.parseObject(orderCreateResponse);
        if (jsonObject == null) {
            return "";
        }
        if (jsonObject.containsKey("shortUrl")) {
            return jsonObject.getString("shortUrl");
        }
        return "";
    }
}
