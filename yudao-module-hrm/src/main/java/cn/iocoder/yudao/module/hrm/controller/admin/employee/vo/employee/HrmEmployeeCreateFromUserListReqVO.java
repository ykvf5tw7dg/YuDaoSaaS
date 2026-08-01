package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - HRM 从后台用户批量创建员工 Request VO")
@Data
public class HrmEmployeeCreateFromUserListReqVO {

    // TODO @AI：这种是不是不用套一层？直接 List<HrmEmployeeCreateFromUserReqVO> 作为 controller 参数就好了？
    @Schema(description = "待创建员工列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "待创建员工列表不能为空")
    @Size(max = 100, message = "单次最多创建 100 名员工")
    @Valid
    private List<HrmEmployeeCreateFromUserReqVO> employees;

}
