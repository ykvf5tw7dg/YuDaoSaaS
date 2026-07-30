package cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.slip;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Schema(description = "管理后台 - HRM 工资条分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class HrmSalarySlipPageReqVO extends PageParam {
    @Schema(description = "工资条记录编号")
    private Long sendRecordId;
    @Schema(description = "员工编号")
    private Long employeeId;
    @Schema(description = "员工编号列表")
    private List<Long> employeeIds;
    @Schema(description = "搜索关键字")
    private String search;
    @Schema(description = "部门编号")
    private Long deptId;
    @Schema(description = "已读状态")
    private Integer readStatus;
    @Schema(description = "备注")
    private String remark;
}
