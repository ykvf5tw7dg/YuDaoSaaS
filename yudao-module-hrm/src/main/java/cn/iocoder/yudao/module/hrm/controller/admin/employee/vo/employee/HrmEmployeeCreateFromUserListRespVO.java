package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

// TODO @AI：直接 List<Long> 返回 controller 返回，是不是好了？
@Schema(description = "管理后台 - HRM 从后台用户批量创建员工 Response VO")
@Data
@Accessors(chain = true)
public class HrmEmployeeCreateFromUserListRespVO {

    @Schema(description = "已创建员工编号列表")
    private List<Long> employeeIds;

}
