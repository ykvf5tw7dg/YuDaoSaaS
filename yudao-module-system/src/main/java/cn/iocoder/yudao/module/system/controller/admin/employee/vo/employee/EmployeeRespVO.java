package cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 员工信息 Response VO")
@Data
public class EmployeeRespVO {

    @Schema(description = "员工主键 ID", example = "1")
    private Long empId;

    @Schema(description = "工号", example = "E0001")
    private String empNo;

    @Schema(description = "员工真实姓名", example = "张三")
    private String realName;

    @Schema(description = "性别", example = "1")
    private Integer gender;

    @Schema(description = "身份证号码", example = "330102199001011234")
    private String idCard;

    @Schema(description = "所属组织 ID", example = "1001")
    private Long orgId;

    @Schema(description = "所属公司名称", example = "凤凰光学股份有限公司")
    private String orgCompany;

    @Schema(description = "所属部门名称", example = "总装车间")
    private String orgDept;

    @Schema(description = "入职日期")
    private LocalDate hireDate;

    @Schema(description = "离职日期")
    private LocalDate leaveDate;

    @Schema(description = "考勤号", example = "10001")
    private String attendanceNo;

    @Schema(description = "默认班次编码", example = "DAY")
    private String defaultSchcode;

    @Schema(description = "手机号码", example = "13800138000")
    private String mobile;

    @Schema(description = "企业微信用户 ID", example = "zhangsan")
    private String workWechatId;

    @Schema(description = "考勤归属地编码", example = "SR")
    private String attendanceLocation;

    @Schema(description = "所属排班组 ID", example = "2001")
    private Long shiftGroupId;

    @Schema(description = "社会工龄", example = "3.5")
    private BigDecimal socialWorkYears;

    @Schema(description = "参加工作时间")
    private LocalDate socialWorkDate;

    @Schema(description = "司龄", example = "2.3")
    private BigDecimal companyWorkYears;

    @Schema(description = "入司时间")
    private LocalDate companyWorkDate;

    @Schema(description = "员工在职状态", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
