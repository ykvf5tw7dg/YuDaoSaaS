package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.JobTagDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 职位标签 Mapper
 */
@Mapper
public interface JobTagMapper extends BaseMapper<JobTagDO> {

}