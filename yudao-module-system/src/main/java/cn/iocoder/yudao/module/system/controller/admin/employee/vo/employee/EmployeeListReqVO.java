package cn.iocoder.yudao.module.system.controller.admin.employee.vo.employee;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Collection;

@Schema(description = "管理后台 - 员工信息列表 Request VO")
@Data
public class EmployeeListReqVO {

    @Schema(description = "关键字，支持工号/姓名/手机号/考勤号", example = "张三")
    private String keyword;

    @Schema(description = "员工状态", example = "1")
    private Integer status;

    @Schema(description = "组织 ID", example = "1001")
    private Long orgId;

    @Schema(description = "组织 ID 集合", hidden = true)
    private Collection<Long> orgIds;
}
