package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.ResumeLlmStandardizeDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 简历LLM标准化分析结果 Mapper
 */
@Mapper
public interface ResumeLlmStandardizeMapper extends BaseMapper<ResumeLlmStandardizeDO> {
}
