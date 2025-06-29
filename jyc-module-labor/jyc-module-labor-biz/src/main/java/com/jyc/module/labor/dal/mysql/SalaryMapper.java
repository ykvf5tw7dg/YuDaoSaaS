package com.jyc.module.labor.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.labor.dal.dataobject.SalaryDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SalaryMapper extends BaseMapper<SalaryDO> {
}
