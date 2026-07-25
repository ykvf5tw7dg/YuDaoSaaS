package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee;

import cn.hutool.core.util.IdcardUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.framework.common.validation.Mobile;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeBirthdayTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEducationEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeIdTypeEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeTypeEnum;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.isBeforeOrEqual;

@Schema(description = "管理后台 - HRM 员工档案新增/修改 Request VO")
@Data
public class HrmEmployeeSaveReqVO {

    @Schema(description = "员工档案编号", example = "1024")
    private Long id;

    @Schema(description = "员工姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotBlank(message = "员工姓名不能为空")
    private String name;

    @Schema(description = "工号", example = "HRM001")
    private String jobNumber;

    @Schema(description = "系统用户编号", example = "1024")
    private Long userId;

    @Schema(description = "手机号", example = "15601691300")
    @NotBlank(message = "手机号不能为空")
    @Mobile
    private String mobile;

    @Schema(description = "国家地区", example = "中国")
    private String country;

    @Schema(description = "民族", example = "汉族")
    private String nation;

    @Schema(description = "证件类型", example = "1")
    @InEnum(value = HrmEmployeeIdTypeEnum.class, message = "证件类型必须是 {value}")
    private Integer idType;

    @Schema(description = "证件号码", example = "310101199001011234")
    private String idNumber;

    @Schema(description = "性别", example = "1")
    private Integer sex;

    @Schema(description = "邮箱", example = "hrm@example.com")
    @Email(message = "邮箱格式不正确")
    private String email;

    @Schema(description = "籍贯", example = "浙江杭州")
    private String nativePlace;

    @Schema(description = "出生时间")
    @PastOrPresent(message = "出生时间不能晚于当前时间")
    private LocalDateTime dateOfBirth;

    @Schema(description = "生日历法类型", example = "1")
    @InEnum(value = HrmEmployeeBirthdayTypeEnum.class, message = "生日历法类型必须是 {value}")
    private Integer birthdayType;

    @Schema(description = "生日，MMDD 格式", example = "0323")
    private String birthday;

    @Schema(description = "年龄", example = "28")
    private Integer age;

    @Schema(description = "户籍地址", example = "杭州市西湖区")
    private String address;

    @Schema(description = "最高学历", example = "8")
    @InEnum(value = HrmEmployeeEducationEnum.class, message = "最高学历必须是 {value}")
    private Integer highestEducation;

    @Schema(description = "部门编号", example = "100")
    private Long deptId;

    @Schema(description = "直属上级员工编号", example = "1")
    private Long leaderEmployeeId;

    @Schema(description = "入职状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "入职状态不能为空")
    @InEnum(value = HrmEmployeeEntryStatusEnum.class, message = "入职状态必须是 {value}")
    private Integer entryStatus;

    @Schema(description = "员工状态", example = "1")
    @InEnum(value = HrmEmployeeStatusEnum.class, message = "员工状态必须是 {value}")
    private Integer status;

    @Schema(description = "聘用形式", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "聘用形式不能为空")
    @InEnum(value = HrmEmployeeTypeEnum.class, message = "聘用形式必须是 {value}")
    private Integer type;

    @Schema(description = "入职时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "入职时间不能为空")
    private LocalDateTime entryDate;

    @Schema(description = "试用期，单位月；0 表示无试用期", example = "3")
    @Min(value = 0, message = "试用期不能小于 0 个月")
    @Max(value = 6, message = "试用期不能超过 6 个月")
    private Integer probation;

    @Schema(description = "转正时间")
    private LocalDateTime regularDate;

    @Schema(description = "离职时间")
    private LocalDateTime leaveDate;

    @Schema(description = "职位名称", example = "Java 工程师")
    private String postName;

    @Schema(description = "岗位职级", example = "P6")
    private String postLevel;

    @Schema(description = "工作城市", example = "上海")
    private String workCity;

    @Schema(description = "工作地址", example = "浦东新区")
    private String workAddress;

    @Schema(description = "工作详细地址", example = "张江高科 1 号楼")
    private String workDetailAddress;

    @Schema(description = "招聘渠道编号", example = "10")
    private Long channelId;

    @Schema(description = "司龄开始时间")
    private LocalDateTime companyAgeStartDate;

    @Schema(description = "司龄，单位年", example = "2")
    private Integer companyAge;

    @Schema(description = "关联招聘候选人编号", example = "200")
    private Long candidateId;

    @Schema(description = "备注", example = "首批迁移员工")
    private String remark;

    @AssertTrue(message = "身份证号码格式不正确")
    @JsonIgnore
    public boolean isIdNumberValid() {
        return !HrmEmployeeIdTypeEnum.ID_CARD.getType().equals(idType)
                || StrUtil.isBlank(idNumber) || IdcardUtil.isValidCard(idNumber);
    }

    @AssertTrue(message = "员工状态与聘用形式不匹配")
    @JsonIgnore
    public boolean isStatusValid() {
        return !HrmEmployeeTypeEnum.INFORMAL.getType().equals(type)
                || status == null || HrmEmployeeStatusEnum.INFORMAL_STATUSES.contains(status);
    }

    @AssertTrue(message = "非正式员工状态不能为空")
    @JsonIgnore
    public boolean isStatusRequired() {
        return !HrmEmployeeTypeEnum.INFORMAL.getType().equals(type) || status != null;
    }

    @AssertTrue(message = "在职员工工号不能为空")
    @JsonIgnore
    public boolean isJobNumberValid() {
        return !HrmEmployeeEntryStatusEnum.ACTIVE.getStatus().equals(entryStatus) || StrUtil.isNotBlank(jobNumber);
    }

    @AssertTrue(message = "正式员工试用期不能为空")
    @JsonIgnore
    public boolean isProbationValid() {
        return !HrmEmployeeTypeEnum.FORMAL.getType().equals(type) || probation != null;
    }

    @AssertTrue(message = "司龄起算时间不能晚于入职时间")
    @JsonIgnore
    public boolean isCompanyAgeStartDateValid() {
        return entryDate == null || companyAgeStartDate == null || isBeforeOrEqual(companyAgeStartDate, entryDate);
    }

}
