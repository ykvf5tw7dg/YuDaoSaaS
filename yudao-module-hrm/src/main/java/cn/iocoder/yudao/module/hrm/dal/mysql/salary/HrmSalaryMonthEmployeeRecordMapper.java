package cn.iocoder.yudao.module.hrm.dal.mysql.salary;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryEmployeeMonthRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryMonthEmployeeRecordListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord.employee.HrmSalaryMonthEmployeeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryMonthEmployeeRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmSalaryMonthEmployeeRecordMapper extends BaseMapperX<HrmSalaryMonthEmployeeRecordDO> {

    default PageResult<HrmSalaryMonthEmployeeRecordDO> selectPage(HrmSalaryMonthEmployeeRecordPageReqVO reqVO) {
        LambdaQueryWrapperX<HrmSalaryMonthEmployeeRecordDO> query = new LambdaQueryWrapperX<>();
        query.eq(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, reqVO.getMonthRecordId())
                .eqIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeId())
                .inIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeIds());
        query.orderByAsc(HrmSalaryMonthEmployeeRecordDO::getEmployeeId);
        if (Boolean.TRUE.equals(reqVO.getSalarySlipSent())) {
            query.exists(buildSalarySlipExistsSql());
        } else if (Boolean.FALSE.equals(reqVO.getSalarySlipSent())) {
            query.notExists(buildSalarySlipExistsSql());
        }
        return selectPage(reqVO, query);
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

    default List<HrmSalaryMonthEmployeeRecordDO> selectList(Long monthRecordId, Collection<Long> employeeIds) {
        return selectList(new LambdaQueryWrapperX<HrmSalaryMonthEmployeeRecordDO>()
                .eq(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, monthRecordId)
                .inIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, employeeIds)
                .orderByAsc(HrmSalaryMonthEmployeeRecordDO::getEmployeeId));
    }

    default List<HrmSalaryMonthEmployeeRecordDO> selectList(HrmSalaryMonthEmployeeRecordListReqVO reqVO) {
        LambdaQueryWrapperX<HrmSalaryMonthEmployeeRecordDO> query = new LambdaQueryWrapperX<>();
        query.eq(HrmSalaryMonthEmployeeRecordDO::getMonthRecordId, reqVO.getMonthRecordId())
                .eqIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeId())
                .inIfPresent(HrmSalaryMonthEmployeeRecordDO::getEmployeeId, reqVO.getEmployeeIds());
        query.orderByAsc(HrmSalaryMonthEmployeeRecordDO::getEmployeeId);
        if (Boolean.TRUE.equals(reqVO.getSalarySlipSent())) {
            query.exists(buildSalarySlipExistsSql());
        } else if (Boolean.FALSE.equals(reqVO.getSalarySlipSent())) {
            query.notExists(buildSalarySlipExistsSql());
        }
        return selectList(query);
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

    // TODO DONE @AI：工资条允许多次发送，MPJ Join 会放大工资记录并要求 DISTINCT；EXISTS 更直接且适合分页。
    // TODO DONE @AI：MyBatis-Plus 的 LambdaQueryWrapper 支持 exists/notExists，当前实现无需改为 MPJ Join。
    // TODO @AI：可以改么？更符合项目的规范。和习惯。
    /**
     * 构建已生成工资条的关联查询
     *
     * @return 工资条关联查询 SQL
     */
    static String buildSalarySlipExistsSql() {
        return "SELECT 1 FROM hrm_salary_slip salary_slip"
                + " WHERE salary_slip.month_employee_record_id = hrm_salary_month_employee_record.id"
                + " AND salary_slip.tenant_id = hrm_salary_month_employee_record.tenant_id"
                + " AND salary_slip.deleted = 0";
    }

}
