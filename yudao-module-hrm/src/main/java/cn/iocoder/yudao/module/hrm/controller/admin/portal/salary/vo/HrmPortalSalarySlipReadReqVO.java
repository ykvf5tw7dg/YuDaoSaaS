package cn.iocoder.yudao.module.hrm.controller.admin.portal.salary.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

// TODO @AI：换行
// TODO @AI：这个直接拼写 ids；不用参数是不是可以哈？
@Schema(description = "管理后台 - HRM 员工端工资条已读 Request VO")
@Data
public class HrmPortalSalarySlipReadReqVO {

    @Schema(description = "工资条编号列表", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1, 2]")
    @NotEmpty(message = "工资条编号列表不能为空")
    private List<Long> ids;

}
