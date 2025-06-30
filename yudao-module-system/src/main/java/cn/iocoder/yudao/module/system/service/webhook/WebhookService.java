package cn.iocoder.yudao.module.system.service.webhook;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.system.controller.admin.webhook.vo.*;
import cn.iocoder.yudao.module.system.dal.dataobject.webhook.WebhookDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * webhook Service 接口
 *
 * @author 润扬精密
 */
public interface WebhookService {

    /**
     * 创建webhook
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createWebhook(@Valid WebhookSaveReqVO createReqVO);

    /**
     * 更新webhook
     *
     * @param updateReqVO 更新信息
     */
    void updateWebhook(@Valid WebhookSaveReqVO updateReqVO);

    /**
     * 删除webhook
     *
     * @param id 编号
     */
    void deleteWebhook(Long id);

    /**
    * 批量删除webhook
    *
    * @param ids 编号
    */
    void deleteWebhookListByIds(List<Long> ids);

    /**
     * 获得webhook
     *
     * @param id 编号
     * @return webhook
     */
    WebhookDO getWebhook(Long id);


    /**
     * @param bizName  业务名,如订单创建
     * @return
     */
    WebhookDO getWebhookByBizName(String bizName);

    /**
     * 获得webhook分页
     *
     * @param pageReqVO 分页查询
     * @return webhook分页
     */
    PageResult<WebhookDO> getWebhookPage(WebhookPageReqVO pageReqVO);

}