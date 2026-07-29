package cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.option;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - HRM 薪资项值 VO")
@Data
public class HrmSalaryOptionValueVO {

    @Schema(description = "编码")
    private Integer code;

    @Schema(description = "薪资选项值名称")
    private String name;

    @Schema(description = "值")
    private BigDecimal value;

}
