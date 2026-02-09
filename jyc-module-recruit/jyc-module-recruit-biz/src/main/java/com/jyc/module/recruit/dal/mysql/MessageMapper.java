package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.MessageDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 系统消息 Mapper
 */
@Mapper
public interface MessageMapper extends BaseMapper<MessageDO> {
}
