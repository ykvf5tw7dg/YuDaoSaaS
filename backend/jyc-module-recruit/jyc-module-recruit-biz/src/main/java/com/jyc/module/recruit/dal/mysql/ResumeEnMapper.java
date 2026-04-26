package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.ResumeEnDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 英文简历 Mapper
 */
@Mapper
public interface ResumeEnMapper extends BaseMapper<ResumeEnDO> {
}
