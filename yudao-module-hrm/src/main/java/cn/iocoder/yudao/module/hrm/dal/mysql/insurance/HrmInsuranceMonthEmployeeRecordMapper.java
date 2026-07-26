package cn.iocoder.yudao.module.hrm.dal.mysql.insurance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.employee.HrmInsuranceMonthEmployeeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceMonthEmployeeRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmInsuranceMonthEmployeeRecordMapper extends BaseMapperX<HrmInsuranceMonthEmployeeRecordDO> {

    default HrmInsuranceMonthEmployeeRecordDO selectByMonthRecordIdAndEmployeeId(Long monthRecordId, Long employeeId) {
        return selectOne(new LambdaQueryWrapperX<HrmInsuranceMonthEmployeeRecordDO>()
                .eq(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, monthRecordId)
                .eq(HrmInsuranceMonthEmployeeRecordDO::getEmployeeId, employeeId));
    }

    default List<HrmInsuranceMonthEmployeeRecordDO> selectListByMonthRecordId(Long monthRecordId) {
        return selectList(new LambdaQueryWrapperX<HrmInsuranceMonthEmployeeRecordDO>()
                .eq(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, monthRecordId)
                .orderByDesc(HrmInsuranceMonthEmployeeRecordDO::getId));
    }

    default List<HrmInsuranceMonthEmployeeRecordDO> selectListByEmployeeIdAndYear(
            Long employeeId, Integer year, int limit) {
        return selectList(new LambdaQueryWrapperX<HrmInsuranceMonthEmployeeRecordDO>()
                .eq(HrmInsuranceMonthEmployeeRecordDO::getEmployeeId, employeeId)
                .eqIfPresent(HrmInsuranceMonthEmployeeRecordDO::getYear, year)
                .orderByDesc(HrmInsuranceMonthEmployeeRecordDO::getYear)
                .orderByDesc(HrmInsuranceMonthEmployeeRecordDO::getMonth)
                .orderByDesc(HrmInsuranceMonthEmployeeRecordDO::getId)
                .last("LIMIT " + limit));
    }

    default List<HrmInsuranceMonthEmployeeRecordDO> selectListByMonthRecordIdAndStatus(Long monthRecordId,
                                                                                        Integer status) {
        return selectList(new LambdaQueryWrapperX<HrmInsuranceMonthEmployeeRecordDO>()
                .eq(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, monthRecordId)
                .eq(HrmInsuranceMonthEmployeeRecordDO::getStatus, status)
                .orderByDesc(HrmInsuranceMonthEmployeeRecordDO::getId));
    }

    default List<HrmInsuranceMonthEmployeeRecordDO> selectListByYearAndMonthAndStatus(Integer year, Integer month,
                                                                                       Integer status) {
        return selectList(new LambdaQueryWrapperX<HrmInsuranceMonthEmployeeRecordDO>()
                .eq(HrmInsuranceMonthEmployeeRecordDO::getYear, year)
                .eq(HrmInsuranceMonthEmployeeRecordDO::getMonth, month)
                .eq(HrmInsuranceMonthEmployeeRecordDO::getStatus, status)
                .orderByDesc(HrmInsuranceMonthEmployeeRecordDO::getId));
    }

    default PageResult<HrmInsuranceMonthEmployeeRecordDO> selectPage(
            HrmInsuranceMonthEmployeeRecordPageReqVO reqVO, Collection<Long> employeeIds,
            Collection<Long> schemeIds) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmInsuranceMonthEmployeeRecordDO>()
                .eq(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, reqVO.getMonthRecordId())
                .eqIfPresent(HrmInsuranceMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeId())
                .eqIfPresent(HrmInsuranceMonthEmployeeRecordDO::getSchemeId, reqVO.getSchemeId())
                .eqIfPresent(HrmInsuranceMonthEmployeeRecordDO::getStatus, reqVO.getStatus())
                .inIfPresent(HrmInsuranceMonthEmployeeRecordDO::getEmployeeId, employeeIds)
                .inIfPresent(HrmInsuranceMonthEmployeeRecordDO::getSchemeId, schemeIds)
                .orderByDesc(HrmInsuranceMonthEmployeeRecordDO::getId));
    }

    default Long selectCountByMonthRecordId(Long monthRecordId) {
        return selectCount(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, monthRecordId);
    }

    default Long selectCountBySchemeId(Long schemeId) {
        return selectCount(HrmInsuranceMonthEmployeeRecordDO::getSchemeId, schemeId);
    }

    default void deleteByMonthRecordId(Long monthRecordId) {
        delete(HrmInsuranceMonthEmployeeRecordDO::getMonthRecordId, monthRecordId);
    }

}
