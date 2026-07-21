package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - HRM 员工字段配置保存 Request VO")
@Data
public class HrmEmployeeFieldConfigSaveReqVO {

    @Schema(description = "字段名", requiredMode = Schema.RequiredMode.REQUIRED, example = "employeeName")
    @NotBlank(message = "字段名不能为空")
    private String fieldName;

    @Schema(description = "是否显示", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "是否显示不能为空")
    private Boolean visible;

    @Schema(description = "是否允许员工编辑", example = "true")
    private Boolean editable;

}
