package com.jyc.module.recruit.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.recruit.dal.dataobject.RecruitMatchTemplateDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 匹配策略模板 Mapper
 */
@Mapper
public interface RecruitMatchTemplateMapper extends BaseMapper<RecruitMatchTemplateDO> {
}