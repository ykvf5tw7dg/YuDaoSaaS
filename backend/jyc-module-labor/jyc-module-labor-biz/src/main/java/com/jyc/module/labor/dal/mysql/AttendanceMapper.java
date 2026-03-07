package com.jyc.module.labor.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.labor.dal.dataobject.AttendanceDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AttendanceMapper extends BaseMapper<AttendanceDO> {
    // 可以添加自定义查询方法
}
