package cn.iocoder.yudao.module.hrm.job.employee;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.job.TenantJob;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.employment.HrmEmployeeChangeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.info.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.employment.HrmEmployeeQuitInfoDO;
import cn.iocoder.yudao.module.hrm.service.employee.employment.HrmEmployeeChangeRecordService;
import cn.iocoder.yudao.module.hrm.service.employee.employment.HrmEmployeeQuitInfoService;
import cn.iocoder.yudao.module.hrm.service.employee.info.HrmEmployeeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * HRM 员工异动生效 Job
 *
 * @author 芋道源码
 */
@Component
public class HrmEmployeeChangeJob implements JobHandler {

    @Resource
    private HrmEmployeeChangeRecordService employeeChangeRecordService;
    @Resource
    private HrmEmployeeService employeeService;
    @Resource
    private HrmEmployeeQuitInfoService employeeQuitInfoService;

    @Override
    @TenantJob
    public String execute(String param) {
        LocalDate targetDate = StrUtil.isBlank(param) ? LocalDate.now() : LocalDate.parse(param);
        Set<Long> affectedEmployeeIds = new HashSet<>();

        // 1. 逐条应用员工异动记录
        List<HrmEmployeeChangeRecordDO> changeRecords =
                employeeChangeRecordService.getEmployeeChangeRecordListByEffectTime(targetDate);
        changeRecords.forEach(changeRecord -> {
            employeeService.applyEmployeeChange(changeRecord);
            affectedEmployeeIds.add(changeRecord.getEmployeeId());
        });

        // 2. 逐个应用到期转正
        List<HrmEmployeeDO> regularEmployees = employeeService.getEmployeeListByRegularDate(targetDate);
        regularEmployees.forEach(employee -> {
            employeeService.applyEmployeeRegular(employee.getId());
            affectedEmployeeIds.add(employee.getId());
        });

        // 3. 逐个应用到期离职
        List<HrmEmployeeQuitInfoDO> quitInfos =
                employeeQuitInfoService.getQuitInfoListByPlanQuitDate(targetDate);
        int quitEmployeeCount = 0;
        for (HrmEmployeeQuitInfoDO quitInfo : quitInfos) {
            if (employeeService.applyEmployeeQuit(quitInfo)) {
                affectedEmployeeIds.add(quitInfo.getEmployeeId());
                quitEmployeeCount++;
            }
        }

        // 4. 返回执行结果
        return String.format("HRM 员工异动生效：日期 %s，异动 %s 条，转正 %s 人，离职 %s 人，影响员工 %s 人",
                targetDate, changeRecords.size(), regularEmployees.size(),
                quitEmployeeCount, affectedEmployeeIds.size());
    }

}
