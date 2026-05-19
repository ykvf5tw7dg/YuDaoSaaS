package cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - 员工信息创建/修改 Request VO")
@Data
public class EmployeeSaveReqVO {

    @Schema(description = "员工主键 ID", example = "1")
    private Long empId;

    @Schema(description = "工号", requiredMode = Schema.RequiredMode.REQUIRED, example = "E0001")
    @NotBlank(message = "工号不能为空")
    @Size(max = 30, message = "工号长度不能超过 30 个字符")
    private String empNo;

    @Schema(description = "员工真实姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotBlank(message = "员工真实姓名不能为空")
    @Size(max = 50, message = "员工真实姓名长度不能超过 50 个字符")
    private String realName;

    @Schema(description = "性别", example = "1")
    private Integer gender;

    @Schema(description = "身份证号码", example = "330102199001011234")
    @Size(max = 18, message = "身份证号码长度不能超过 18 个字符")
    private String idCard;

    @Schema(description = "所属组织 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1001")
    @NotNull(message = "所属组织不能为空")
    private Long orgId;

    @Schema(description = "所属公司名称", example = "凤凰光学股份有限公司")
    @Size(max = 30, message = "所属公司名称长度不能超过 30 个字符")
    private String orgCompany;

    @Schema(description = "所属部门名称", example = "总装车间")
    @Size(max = 30, message = "所属部门名称长度不能超过 30 个字符")
    private String orgDept;

    @Schema(description = "入职日期")
    private LocalDate hireDate;

    @Schema(description = "离职日期")
    private LocalDate leaveDate;

    @Schema(description = "考勤号", requiredMode = Schema.RequiredMode.REQUIRED, example = "10001")
    @NotBlank(message = "考勤号不能为空")
    @Size(max = 30, message = "考勤号长度不能超过 30 个字符")
    private String attendanceNo;

    @Schema(description = "默认班次编码", example = "DAY")
    @Size(max = 20, message = "默认班次编码长度不能超过 20 个字符")
    private String defaultSchcode;

    @Schema(description = "手机号码", example = "13800138000")
    @Size(max = 16, message = "手机号码长度不能超过 16 个字符")
    private String mobile;

    @Schema(description = "企业微信用户 ID", example = "zhangsan")
    @Size(max = 50, message = "企业微信用户 ID 长度不能超过 50 个字符")
    private String workWechatId;

    @Schema(description = "考勤归属地编码", example = "SR")
    @Size(max = 10, message = "考勤归属地编码长度不能超过 10 个字符")
    private String attendanceLocation;

    @Schema(description = "所属排班组 ID", example = "2001")
    private Long shiftGroupId;

    @Schema(description = "参加工作时间")
    private LocalDate socialWorkDate;

    @Schema(description = "入司时间")
    private LocalDate companyWorkDate;

    @Schema(description = "员工在职状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工状态不能为空")
    private Integer status;
}
