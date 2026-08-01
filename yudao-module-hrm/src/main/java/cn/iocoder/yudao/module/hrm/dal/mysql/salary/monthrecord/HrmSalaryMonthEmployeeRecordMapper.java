package cn.iocoder.yudao.module.hrm.dal.mysql.salary.monthrecord;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryEmployeeMonthRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryMonthEmployeeRecordListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryMonthEmployeeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.monthrecord.HrmSalaryMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.slip.HrmSalarySlipDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmSalaryMonthEmployeeRecordMapper extends BaseMapperX<HrmSalaryMonthEmployeeRecordDO> {

    default PageResult<HrmSalaryMonthEmployeeRecordDO> selectPage(HrmSalaryMonthEmployeeRecordPageReqVO reqVO) {
        MPJLambdaWrapperX<HrmSalaryMonthEmployeeRecordDO> query =
                new MPJLambdaWrapperX<HrmSalaryMonthEmployeeRecordDO>()
                .selectAll(HrmSalaryMonthEmployeeRecordDO.class)
                .eq(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, reqVO.getMonthRecordId())
                .eqIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeId())
                .inIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeIds());
        query.orderByAsc(HrmSalaryMonthEmployeeRecordDO::getEmployeeId);
        appendSalarySlipSentCondition(query, reqVO.getSalarySlipSent());
        return selectJoinPage(reqVO, HrmSalaryMonthEmployeeRecordDO.class, query);
    }

    default PageResult<HrmSalaryMonthEmployeeRecordDO> selectPageByEmployeeId(
            HrmSalaryEmployeeMonthRecordPageReqVO reqVO, Collection<Long> monthRecordIds) {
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

    @Select("SELECT id FROM hrm_salary_month_employee_record "
            + "WHERE month_record_id = #{monthRecordId} AND employee_id = #{employeeId} LIMIT 1")
    Long selectIdByMonthRecordIdAndEmployeeIdIncludeDeleted(
            @Param("monthRecordId") Long monthRecordId, @Param("employeeId") Long employeeId);

    // TODO DONE @AI：恢复逻辑删除记录的方法统一使用 update 前缀。
    /**
     * 将指定员工月度工资记录更新为未删除
     *
     * @param id 员工月度工资记录编号
     */
    @Update("UPDATE hrm_salary_month_employee_record SET deleted = 0 "
            + "WHERE id = #{id} AND deleted = 1")
    void updateDeletedFalseById(Long id);

    default List<HrmSalaryMonthEmployeeRecordDO> selectList(Long monthRecordId, Collection<Long> employeeIds) {
        return selectList(new LambdaQueryWrapperX<HrmSalaryMonthEmployeeRecordDO>()
                .eq(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, monthRecordId)
                .inIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, employeeIds)
                .orderByAsc(HrmSalaryMonthEmployeeRecordDO::getEmployeeId));
    }

    default List<HrmSalaryMonthEmployeeRecordDO> selectList(HrmSalaryMonthEmployeeRecordListReqVO reqVO) {
        MPJLambdaWrapperX<HrmSalaryMonthEmployeeRecordDO> query =
                new MPJLambdaWrapperX<HrmSalaryMonthEmployeeRecordDO>()
                .selectAll(HrmSalaryMonthEmployeeRecordDO.class)
                .eq(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, reqVO.getMonthRecordId())
                .eqIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeId())
                .inIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeIds());
        query.orderByAsc(HrmSalaryMonthEmployeeRecordDO::getEmployeeId);
        appendSalarySlipSentCondition(query, reqVO.getSalarySlipSent());
        return selectJoinList(HrmSalaryMonthEmployeeRecordDO.class, query);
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

    // TODO @AI：应该已经有内置方法了么把。。。
    default void deleteListByIds(Collection<Long> ids) {
        delete(new LambdaQueryWrapperX<HrmSalaryMonthEmployeeRecordDO>()
                .in(HrmSalaryMonthEmployeeRecordDO::getId, ids));
    }

    /**
     * 拼接工资条发送状态查询条件
     *
     * @param query 查询条件
     * @param salarySlipSent 是否已发送工资条
     */
    private void appendSalarySlipSentCondition(
            MPJLambdaWrapperX<HrmSalaryMonthEmployeeRecordDO> query, Boolean salarySlipSent) {
        if (Boolean.TRUE.equals(salarySlipSent)) {
            query.innerJoin(HrmSalarySlipDO.class, HrmSalarySlipDO::getMonthEmployeeRecordId,
                            HrmSalaryMonthEmployeeRecordDO::getId)
                    .distinct();
        } else if (Boolean.FALSE.equals(salarySlipSent)) {
            query.leftJoin(HrmSalarySlipDO.class, HrmSalarySlipDO::getMonthEmployeeRecordId,
                            HrmSalaryMonthEmployeeRecordDO::getId)
                    .isNull(HrmSalarySlipDO::getId);
        }
    }

}
