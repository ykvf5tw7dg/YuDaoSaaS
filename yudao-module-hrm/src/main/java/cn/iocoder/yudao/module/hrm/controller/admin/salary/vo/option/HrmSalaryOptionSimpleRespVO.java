package cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.option;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

// TODO @AI：不要抽这样的类，只通过候选设置需要的字段噢。
@Schema(description = "管理后台 - HRM 薪资项精简 Response VO")
@Data
public class HrmSalaryOptionSimpleRespVO {

    @Schema(description = "薪资项编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "10101")
    private Integer code;

    @Schema(description = "父薪资项编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Integer parentCode;

    @Schema(description = "薪资项名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "基本工资")
    private String name;

    @Schema(description = "是否参与计算", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    private Boolean calculateEnabled;

}
