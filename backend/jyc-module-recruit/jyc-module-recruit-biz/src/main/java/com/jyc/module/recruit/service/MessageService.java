package com.jyc.module.recruit.service;

import com.jyc.module.recruit.dal.dataobject.MessageDO;

/**
 * 系统消息 Service 接口
 */
public interface MessageService {

    /**
     * 创建消息
     */
    MessageDO createMessage(MessageDO messageDO);

    /**
     * 根据ID获取消息
     */
    MessageDO getMessageById(Integer messageId);
}
