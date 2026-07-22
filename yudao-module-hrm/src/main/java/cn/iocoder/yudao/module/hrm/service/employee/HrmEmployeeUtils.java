package cn.iocoder.yudao.module.hrm.service.employee;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

/**
 * HRM 员工工具类
 *
 * @author 芋道源码
 */
public final class HrmEmployeeUtils {

    private HrmEmployeeUtils() {
    }

    // TODO DONE @AI：新增 LocalDateUtils 处理通用日期判断；司龄计算属于 HRM 业务，继续保留在员工工具类。
    // TODO @AI：搞个计算时间的 LocalDateUtils？这样更通用？方法变得更通用点；
    /**
     * 计算指定日期的司龄
     *
     * @param companyAgeStartDate 司龄开始时间
     * @param targetDate 目标日期
     * @return 司龄，单位：年
     */
    public static Integer calculateCompanyAge(LocalDateTime companyAgeStartDate, LocalDate targetDate) {
        if (companyAgeStartDate == null || companyAgeStartDate.toLocalDate().isAfter(targetDate)) {
            return 0;
        }
        return Math.max(Period.between(companyAgeStartDate.toLocalDate(), targetDate).getYears(), 0);
    }

}
