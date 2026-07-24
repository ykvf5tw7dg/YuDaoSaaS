package cn.iocoder.yudao.module.hrm.job.employee;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.job.TenantJob;
import cn.iocoder.yudao.module.hrm.service.job.HrmJobExecutionResult;
import cn.iocoder.yudao.module.hrm.service.job.HrmJobService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

// TODO @AI：是不是改成 HrmEmployeeChangeJob；然后改成先从 changeservic 那查询记录；然后调用 EmployeeService 方法噢；这样，更加简化哈；
/**
 * HRM 员工生命周期生效 Job
 *
 * @author 芋道源码
 */
@Component
public class HrmEmployeeLifecycleJob implements JobHandler {

    @Resource
    private HrmJobService jobService;

    @Override
    @TenantJob
    public String execute(String param) {
        LocalDate targetDate = StrUtil.isBlank(param) ? LocalDate.now() : LocalDate.parse(param);
        HrmJobExecutionResult.EmployeeLifecycle result = jobService.runEmployeeLifecycle(targetDate);
        return String.format("HRM 员工生命周期生效：日期 %s，异动 %s 条，转正 %s 人，离职 %s 人，影响员工 %s 人",
                result.getTargetDate(), result.getAppliedChangeRecordCount(), result.getRegularEmployeeCount(),
                result.getQuitEmployeeCount(), result.getAffectedEmployeeCount());
    }

}
