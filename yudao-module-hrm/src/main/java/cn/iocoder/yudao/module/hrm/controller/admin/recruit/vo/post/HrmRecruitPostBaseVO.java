package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

// TODO @AI：不搞 basevo；
@Data
public class HrmRecruitPostBaseVO {

    @Schema(description = "职位名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "Java 开发工程师")
    @NotBlank(message = "职位名称不能为空")
    private String postName;

    @Schema(description = "部门编号，关联 system_dept", example = "100")
    private Long deptId;

    @Schema(description = "工作性质", example = "1")
    private Integer jobNature;

    @Schema(description = "工作城市", example = "上海")
    private String city;

    @Schema(description = "招聘人数", requiredMode = Schema.RequiredMode.REQUIRED, example = "3")
    @NotNull(message = "招聘人数不能为空")
    @Min(value = 0, message = "招聘人数不能小于 0")
    private Integer recruitNum;

    @Schema(description = "招聘原因", example = "团队扩编")
    private String reason;

    @Schema(description = "工作经验", example = "3")
    private Integer workTime;

    @Schema(description = "学历要求", example = "4")
    private Integer educationRequire;

    @Schema(description = "最低薪资", example = "20000")
    private BigDecimal minSalary;

    @Schema(description = "最高薪资", example = "30000")
    private BigDecimal maxSalary;

    @Schema(description = "薪资单位", example = "2")
    private Integer salaryUnit;

    @Schema(description = "最小年龄", example = "22")
    private Integer minAge;

    @Schema(description = "最大年龄", example = "35")
    private Integer maxAge;

    @Schema(description = "最迟到岗时间", example = "2026-08-01 18:30:00")
    private LocalDateTime latestEntryTime;

    @Schema(description = "负责人员工编号，关联 hrm_employee", example = "1")
    private Long ownerEmployeeId;

    @Schema(description = "面试官员工编号数组", example = "[1, 2]")
    private List<Long> interviewEmployeeIds;

    @Schema(description = "职位描述")
    private String description;

    @Schema(description = "紧急程度", example = "1")
    private Integer emergencyLevel;

    @Schema(description = "职位类型编号", example = "100")
    private Long postTypeId;

}
