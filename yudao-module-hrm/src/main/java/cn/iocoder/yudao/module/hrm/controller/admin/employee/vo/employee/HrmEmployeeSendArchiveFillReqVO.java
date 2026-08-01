package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

// TODO @AI：直接 ids 参数，是不是就 ok 了哈；
@Schema(description = "管理后台 - HRM 发送填写员工档案通知 Request VO")
@Data
public class HrmEmployeeSendArchiveFillReqVO {

    @Schema(description = "员工编号列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "员工不能为空")
    @Size(max = 100, message = "单次最多通知 100 名员工")
    private List<Long> employeeIds;

}
