package cn.iocoder.yudao.module.ai.dal.mysql.chat;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.ai.dal.dataobject.chat.AiChatMessageAgentSegmentDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Set;

/**
 * AI 智能体聊天消息表涉及到的知识库分段 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface AiChatMessageAgentSegmentMapper extends BaseMapperX<AiChatMessageAgentSegmentDO> {


    default List<AiChatMessageAgentSegmentDO> selectByMessageIds(Set<Long> messageIds){
        return selectList(new LambdaQueryWrapperX<AiChatMessageAgentSegmentDO>()
                .inIfPresent(AiChatMessageAgentSegmentDO::getMessageId, messageIds) );
    }
}
