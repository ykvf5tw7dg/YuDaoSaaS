package cn.iocoder.yudao.module.hrm.dal.mysql.salary;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.history.HrmSalaryEmployeeHistoryPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.HrmSalaryMonthEmployeeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthEmployeeRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmSalaryMonthEmployeeRecordMapper extends BaseMapperX<HrmSalaryMonthEmployeeRecordDO> {

    default PageResult<HrmSalaryMonthEmployeeRecordDO> selectPage(HrmSalaryMonthEmployeeRecordPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmSalaryMonthEmployeeRecordDO>()
                .eq(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, reqVO.getMonthRecordId())
                .eqIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeId())
                .inIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeIds())
                .orderByAsc(HrmSalaryMonthEmployeeRecordDO::getEmployeeId));
    }

    default PageResult<HrmSalaryMonthEmployeeRecordDO> selectPageByEmployeeId(
            HrmSalaryEmployeeHistoryPageReqVO reqVO, Collection<Long> monthRecordIds) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HrmSalaryMonthEmployeeRecordDO>()
                .eq(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeId())
                .in(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, monthRecordIds)
                .orderByDesc(HrmSalaryMonthEmployeeRecordDO::getYear)
                .orderByDesc(HrmSalaryMonthEmployeeRecordDO::getMonth)
                .orderByDesc(HrmSalaryMonthEmployeeRecordDO::getId));
    }

    default List<HrmSalaryMonthEmployeeRecordDO> selectListByMonthRecordId(Long monthRecordId) {
        return selectList(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, monthRecordId);
    }

    default List<HrmSalaryMonthEmployeeRecordDO> selectList(Long monthRecordId, Collection<Long> employeeIds) {
        return selectList(new LambdaQueryWrapperX<HrmSalaryMonthEmployeeRecordDO>()
                .eq(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, monthRecordId)
                .inIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, employeeIds)
                .orderByAsc(HrmSalaryMonthEmployeeRecordDO::getEmployeeId));
    }

    // TODO @AI：貌似没用上，是不是清理掉？
    default HrmSalaryMonthEmployeeRecordDO selectByMonthRecordIdAndEmployeeId(Long monthRecordId, Long employeeId) {
        return selectOne(new LambdaQueryWrapperX<HrmSalaryMonthEmployeeRecordDO>()
                .eq(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, monthRecordId)
                .eq(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, employeeId));
    }

    default HrmSalaryMonthEmployeeRecordDO selectByEmployeeIdAndYearMonth(Long employeeId, Integer year, Integer month) {
        return selectOne(new LambdaQueryWrapperX<HrmSalaryMonthEmployeeRecordDO>()
                .eq(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, employeeId)
                .eq(HrmSalaryMonthEmployeeRecordDO::getYear, year)
                .eq(HrmSalaryMonthEmployeeRecordDO::getMonth, month));
    }

    default void deleteByMonthRecordId(Long monthRecordId) {
        delete(new LambdaQueryWrapperX<HrmSalaryMonthEmployeeRecordDO>()
                .eq(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, monthRecordId));
    }

}
