package com.jyc.module.recruit.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.dal.dataobject.MessageDO;
import com.jyc.module.recruit.dal.mysql.MessageMapper;
import com.jyc.module.recruit.service.MessageService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 系统消息 Service 实现
 */
@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, MessageDO> implements MessageService {
    
    @Override
    public MessageDO createMessage(MessageDO messageDO) {
        // 设置创建时间和更新时间
        LocalDateTime now = LocalDateTime.now();
        messageDO.setCreateTime(now);
        messageDO.setUpdateTime(now);
        
        this.save(messageDO);
        return messageDO;
    }
    
    @Override
    public MessageDO getMessageById(Integer messageId) {
        return this.lambdaQuery()
                .eq(MessageDO::getId, messageId)
                .eq(MessageDO::getDeleted, 0)
                .one();
    }
}
