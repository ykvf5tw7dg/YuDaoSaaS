package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.contact;

import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - HRM 员工联系人保存 Request VO")
@Data
public class HrmEmployeeContactSaveReqVO {

    @Schema(description = "联系人编号", example = "1024")
    private Long id;

    @Schema(description = "员工编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "员工编号不能为空")
    private Long employeeId;

    @Schema(description = "联系人名称", example = "李四")
    @DiffLogField(name = "联系人名称")
    private String name;

    @Schema(description = "关系", example = "配偶")
    @DiffLogField(name = "关系")
    private String relation;

    @Schema(description = "联系人电话", example = "15601691301")
    @DiffLogField(name = "联系人电话")
    private String phone;

    @Schema(description = "联系人工作单位", example = "示例科技")
    @DiffLogField(name = "联系人工作单位")
    private String workUnit;

    @Schema(description = "联系人职务", example = "产品经理")
    @DiffLogField(name = "联系人职务")
    private String postName;

    @Schema(description = "联系人地址", example = "杭州市西湖区")
    @DiffLogField(name = "联系人地址")
    private String address;

    @Schema(description = "排序", example = "1")
    @DiffLogField(name = "排序")
    private Integer sort;

}
