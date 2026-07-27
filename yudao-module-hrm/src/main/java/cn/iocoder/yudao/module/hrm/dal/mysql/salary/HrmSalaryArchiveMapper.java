package cn.iocoder.yudao.module.hrm.dal.mysql.salary;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.archive.HrmSalaryArchivePageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryArchiveDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HrmSalaryArchiveMapper extends BaseMapperX<HrmSalaryArchiveDO> {

    default HrmSalaryArchiveDO selectByEmployeeId(Long employeeId) {
        return selectOne(HrmSalaryArchiveDO::getEmployeeId, employeeId);
    }

    default PageResult<HrmSalaryArchiveDO> selectPage(HrmSalaryArchivePageReqVO reqVO) {
        return selectPage(reqVO, buildQueryWrapper(reqVO));
    }

    // TODO @AI：一次性，不用抽呀；
    private LambdaQueryWrapperX<HrmSalaryArchiveDO> buildQueryWrapper(HrmSalaryArchivePageReqVO reqVO) {
        return new LambdaQueryWrapperX<HrmSalaryArchiveDO>()
                .eqIfPresent(HrmSalaryArchiveDO::getEmployeeId, reqVO.getEmployeeId())
                .inIfPresent(HrmSalaryArchiveDO::getEmployeeId, reqVO.getEmployeeIds())
                .eqIfPresent(HrmSalaryArchiveDO::getChangeType, reqVO.getChangeType())
                .orderByDesc(HrmSalaryArchiveDO::getId);
    }

    default List<HrmSalaryArchiveDO> selectListByEmployeeIds(List<Long> employeeIds) {
        return selectList(new LambdaQueryWrapperX<HrmSalaryArchiveDO>()
                .in(HrmSalaryArchiveDO::getEmployeeId, employeeIds)
                .orderByDesc(HrmSalaryArchiveDO::getId));
    }

}
