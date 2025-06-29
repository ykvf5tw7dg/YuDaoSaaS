package com.jyc.module.labor.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jyc.module.labor.dal.dataobject.EmployeeDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface EmployeeMapper extends BaseMapper<EmployeeDO> {
    /**
     * 批量插入员工
     * @param employees 员工列表
     * @return 插入数量
     */
    int insertBatch(@Param("employees") List<EmployeeDO> employees);
}
