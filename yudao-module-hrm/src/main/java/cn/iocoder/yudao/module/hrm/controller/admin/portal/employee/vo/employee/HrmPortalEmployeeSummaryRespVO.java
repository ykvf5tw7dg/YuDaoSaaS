package cn.iocoder.yudao.module.hrm.controller.admin.portal.employee.vo.employee;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 员工端员工概况 Response VO")
@Data
public class HrmPortalEmployeeSummaryRespVO {

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @Schema(description = "员工姓名", requiredMode = Schema.RequiredMode.REQUIRED)
    private String employeeName;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "公司名称")
    private String companyName;

    @Schema(description = "工号")
    private String jobNumber;

    @Schema(description = "部门编号")
    private Long deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "职位名称")
    private String postName;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "员工状态")
    private Integer status;

    @Schema(description = "入职状态")
    private Integer entryStatus;

    @Schema(description = "入职时间")
    private LocalDateTime entryDate;

    @Schema(description = "转正时间")
    private LocalDateTime regularDate;

    @Schema(description = "入职天数", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long entryDay;

}
