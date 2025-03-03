package cn.iocoder.yudao.module.haoka.service.smstask;

import java.util.*;

import cn.iocoder.yudao.module.haoka.dal.dataobject.orders.OrdersDO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.haoka.controller.admin.smstask.vo.*;
import cn.iocoder.yudao.module.haoka.dal.dataobject.smstask.SmsTaskDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.scheduling.annotation.Async;

/**
 * 短信任务 Service 接口
 *
 * @author 超级管理员
 */
public interface SmsTaskService {

    /**
     * 创建短信任务
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSmsTask(@Valid SmsTaskSaveReqVO createReqVO);

    /**
     * 更新短信任务
     *
     * @param updateReqVO 更新信息
     */
    void updateSmsTask(@Valid SmsTaskSaveReqVO updateReqVO);

    /**
     * 删除短信任务
     *
     * @param id 编号
     */
    void deleteSmsTask(Long id);

    /**
     * 获得短信任务
     *
     * @param id 编号
     * @return 短信任务
     */
    SmsTaskDO getSmsTask(Long id);

    /**
     * 获得短信任务分页
     *
     * @param pageReqVO 分页查询
     * @return 短信任务分页
     */
    PageResult<SmsTaskDO> getSmsTaskPage(SmsTaskPageReqVO pageReqVO);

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
    void sendSMS(Long orderStatus, Long orderId, String source, Long onSaleProductId,
                 String refundStatus, Long callStatus, String sentToPhone, OrdersDO ordersDO);

}
