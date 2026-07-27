package cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.monthrecord;

import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.option.HrmSalaryOptionNodeRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

// TODO @AI：换行；
@Schema(description = "管理后台 - HRM 月度工资表 Response VO")
@Data
public class HrmSalaryMonthRecordRespVO {
    @Schema(description = "年份")
    private Integer year;
    @Schema(description = "月份")
    private Integer month;
    @Schema(description = "标题")
    private String title;
    @Schema(description = "开始日期")
    private LocalDateTime startDate;
    @Schema(description = "结束日期")
    private LocalDateTime endDate;
    @Schema(description = "编号")
    private Long id;
    @Schema(description = "员工数量")
    private Integer employeeCount;
    @Schema(description = "应发工资")
    private BigDecimal expectedPaySalary;
    @Schema(description = "个人社保金额")
    private BigDecimal personalInsuranceAmount;
    @Schema(description = "个人公积金金额")
    private BigDecimal personalProvidentFundAmount;
    @Schema(description = "个人所得税")
    private BigDecimal personalTax;
    @Schema(description = "实发工资")
    private BigDecimal realPaySalary;
    @Schema(description = "公司社保金额")
    private BigDecimal corporateInsuranceAmount;
    @Schema(description = "公司公积金金额")
    private BigDecimal corporateProvidentFundAmount;
    @Schema(description = "核算状态")
    private Integer status;
    @Schema(description = "审批流程实例编号")
    private String processInstanceId;
    @Schema(description = "审批状态")
    private Integer approvalStatus;
    @Schema(description = "审批完成时间")
    private LocalDateTime approvalTime;
    @Schema(description = "审批意见")
    private String approvalReason;
    @Schema(description = "薪资项表头")
    private List<HrmSalaryOptionNodeRespVO> optionHeaders;
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
