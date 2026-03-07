package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 简历 Mapper
 */
@Mapper
public interface ResumeMapper extends BaseMapper<ResumeDO> {
}
