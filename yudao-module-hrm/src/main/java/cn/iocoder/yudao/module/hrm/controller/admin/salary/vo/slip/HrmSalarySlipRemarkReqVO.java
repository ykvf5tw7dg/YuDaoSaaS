package cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.slip;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - HRM 工资条备注 Request VO")
@Data
public class HrmSalarySlipRemarkReqVO {

    @NotNull(message = "工资条编号不能为空")
    @Schema(description = "工资条编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "备注", example = "本月绩效奖金已计入")
    private String remark;

}
