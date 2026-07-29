package cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.changetemplate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - HRM 调薪模板新增/修改 Request VO")
@Data
public class HrmSalaryChangeTemplateSaveReqVO {

    @Schema(description = "调薪模板编号", example = "1024")
    private Long id;

    @Schema(description = "模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "研发调薪模板")
    @NotBlank(message = "模板名称不能为空")
    private String name;

    @Schema(description = "是否默认模板", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "是否默认模板不能为空")
    private Boolean defaultStatus;

    @Schema(description = "调薪项配置", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotEmpty(message = "调薪项配置不能为空")
    private List<HrmSalaryChangeOptionVO> options;

}
