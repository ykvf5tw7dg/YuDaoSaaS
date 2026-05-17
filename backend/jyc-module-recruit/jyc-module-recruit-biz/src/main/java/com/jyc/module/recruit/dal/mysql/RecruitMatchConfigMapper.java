package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.RecruitMatchConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 匹配维度配置 Mapper
 */
@Mapper
public interface RecruitMatchConfigMapper extends BaseMapper<RecruitMatchConfigDO> {
}
