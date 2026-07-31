package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.educationexperience;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.LocalDateTimeUtils.isAfterOrEqual;

@Schema(description = "管理后台 - HRM 员工教育经历保存 Request VO")
@Data
public class HrmEmployeeEducationExperienceSaveReqVO {

    @Schema(description = "教育经历编号", example = "1024")
    private Long id;

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工编号不能为空")
    private Long employeeId;

    @Schema(description = "学历", example = "8")
    @DiffLogField(name = "学历")
    private Integer education;

    @Schema(description = "毕业院校", example = "浙江大学")
    @DiffLogField(name = "毕业院校")
    private String graduateSchool;

    @Schema(description = "专业", example = "软件工程")
    @DiffLogField(name = "专业")
    private String major;

    @Schema(description = "入学时间")
    @DiffLogField(name = "入学时间")
    private LocalDateTime admissionTime;

    @Schema(description = "毕业时间")
    @DiffLogField(name = "毕业时间")
    private LocalDateTime graduationTime;

    @Schema(description = "教学方式", example = "1")
    @DiffLogField(name = "教学方式")
    private Integer teachingMethods;

    @Schema(description = "是否第一学历", example = "true")
    @DiffLogField(name = "是否第一学历")
    private Boolean firstDegree;

    @Schema(description = "排序", example = "1")
    @DiffLogField(name = "排序")
    private Integer sort;

    @AssertTrue(message = "毕业时间不能早于入学时间")
    @JsonIgnore
    public boolean isTimeRangeValid() {
        return admissionTime == null || graduationTime == null
                || isAfterOrEqual(graduationTime, admissionTime);
    }

}
