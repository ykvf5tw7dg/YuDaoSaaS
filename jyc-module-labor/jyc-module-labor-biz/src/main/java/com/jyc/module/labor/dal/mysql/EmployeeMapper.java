package com.jyc.module.labor.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.jyc.module.labor.controller.admin.dto.request.EmployeePageRequest;
import com.jyc.module.labor.dal.dataobject.EmployeeCompanyDTO;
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

    /**
     * 分页查询员工和用工单位关联信息
     * @param request 分页查询请求
     * @return 分页结果
     */
    IPage<EmployeeCompanyDTO> selectEmployeeWithCompany(IPage<EmployeeCompanyDTO> page, @Param("req") EmployeePageRequest request);
    
    /**
     * 根据ID查询员工和用工单位关联信息
     * @param id 员工ID
     * @return 员工和用工单位关联信息
     */
    EmployeeCompanyDTO selectEmployeeWithCompanyById(@Param("id") Long id);

    /**
     * 根据企业微信UserID查询员工ID
     * @param wechatUserId 企业微信UserID
     * @return 员工ID
     */
    Long selectByWechatUserId(@Param("wechatUserId") String wechatUserId);
}
