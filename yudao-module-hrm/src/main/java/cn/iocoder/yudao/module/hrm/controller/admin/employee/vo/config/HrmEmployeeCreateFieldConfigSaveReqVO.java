package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.config;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - HRM 新建员工字段配置保存 Request VO")
@Data
public class HrmEmployeeCreateFieldConfigSaveReqVO {

    @Schema(description = "入职状态：1 在职，2 待入职", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "入职状态不能为空")
    private Integer entryStatus;

    @Schema(description = "字段配置列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotEmpty(message = "字段配置列表不能为空")
    private List<HrmEmployeeFieldConfigSaveReqVO> fields;

}
