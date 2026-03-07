package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.CompanyResumeMatchingLogDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 公司-简历匹配记录 Mapper
 */
@Mapper
public interface CompanyResumeMatchingLogMapper extends BaseMapper<CompanyResumeMatchingLogDO> {
}
