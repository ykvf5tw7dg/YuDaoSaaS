package cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.change;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - HRM 调薪模板修改 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class HrmSalaryChangeTemplateUpdateReqVO extends HrmSalaryChangeTemplateSaveReqVO {

    @Schema(description = "调薪模板编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "调薪模板编号不能为空")
    private Long id;

}
