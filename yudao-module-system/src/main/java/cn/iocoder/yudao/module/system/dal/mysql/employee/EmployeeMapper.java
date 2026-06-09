package cn.iocoder.yudao.module.system.dal.mysql.employee;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeeListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee.EmployeePageReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.employee.EmployeeDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

import java.util.Collection;
import java.util.List;

@Mapper
public interface EmployeeMapper extends BaseMapperX<EmployeeDO> {

    default List<EmployeeDO> selectList(EmployeeListReqVO reqVO) {
        LambdaQueryWrapperX<EmployeeDO> query = new LambdaQueryWrapperX<EmployeeDO>();
        if (reqVO.getKeyword() != null && !reqVO.getKeyword().isBlank()) {
            query.and(wrapper -> wrapper
                    .like(EmployeeDO::getEmpNo, reqVO.getKeyword())
                    .or().like(EmployeeDO::getRealName, reqVO.getKeyword())
                    .or().like(EmployeeDO::getMobile, reqVO.getKeyword())
                    .or().like(EmployeeDO::getAttendanceNo, reqVO.getKeyword()));
        }
        query.eqIfPresent(EmployeeDO::getStatus, reqVO.getStatus())
                .eqIfPresent(EmployeeDO::getOrgId, reqVO.getOrgId())
                .inIfPresent(EmployeeDO::getOrgId, reqVO.getOrgIds())
                .orderByDesc(EmployeeDO::getEmpId);
        return selectList(query);
    }

    default PageResult<EmployeeDO> selectPage(EmployeePageReqVO reqVO) {
        LambdaQueryWrapperX<EmployeeDO> query = new LambdaQueryWrapperX<EmployeeDO>();
        if (reqVO.getKeyword() != null && !reqVO.getKeyword().isBlank()) {
            query.and(wrapper -> wrapper
                    .like(EmployeeDO::getEmpNo, reqVO.getKeyword())
                    .or().like(EmployeeDO::getRealName, reqVO.getKeyword())
                    .or().like(EmployeeDO::getMobile, reqVO.getKeyword())
                    .or().like(EmployeeDO::getAttendanceNo, reqVO.getKeyword()));
        }
        query.eqIfPresent(EmployeeDO::getStatus, reqVO.getStatus())
                .eqIfPresent(EmployeeDO::getOrgId, reqVO.getOrgId())
                .inIfPresent(EmployeeDO::getOrgId, reqVO.getOrgIds())
                .orderByDesc(EmployeeDO::getEmpId);
        return selectPage(reqVO, query);
    }

    default EmployeeDO selectByEmpNo(String empNo) {
        return selectOne(EmployeeDO::getEmpNo, empNo);
    }

    default EmployeeDO selectByIdCard(String idCard) {
        return selectOne(EmployeeDO::getIdCard, idCard);
    }

    default EmployeeDO selectByAttendanceNo(String attendanceNo) {
        return selectOne(EmployeeDO::getAttendanceNo, attendanceNo);
    }

    default EmployeeDO selectByWorkWechatId(String workWechatId) {
        return selectOne(EmployeeDO::getWorkWechatId, workWechatId);
    }

    default Long selectCountByOrgId(Collection<Long> orgIds) {
        return selectCount(new LambdaQueryWrapperX<EmployeeDO>()
                .in(EmployeeDO::getOrgId, orgIds));
    }
}
