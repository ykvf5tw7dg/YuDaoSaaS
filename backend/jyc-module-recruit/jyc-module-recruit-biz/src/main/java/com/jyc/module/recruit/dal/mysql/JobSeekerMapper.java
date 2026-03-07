package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.JobSeekerDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 求职者 Mapper
 */
@Mapper
public interface JobSeekerMapper extends BaseMapper<JobSeekerDO> {
}
