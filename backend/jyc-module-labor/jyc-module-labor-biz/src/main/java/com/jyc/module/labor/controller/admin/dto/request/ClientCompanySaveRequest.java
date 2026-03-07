package com.jyc.module.labor.controller.admin.dto.request;

import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Schema(description = "管理后台 - 用工单位创建/更新 Request")
@Data
public class ClientCompanySaveRequest {
    @Schema(description = "用工单位编号")
    private Long id;

    @Schema(description = "用工单位名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "用工单位名称")
    @NotEmpty(message = "用工单位名称不能为空")
    private String name;

    @Schema(description = "负责人", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "负责人")
    @NotEmpty(message = "负责人不能为空")
    private String leader;

    @Schema(description = "联系电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "联系电话")
    @NotEmpty(message = "联系电话不能为空")
    private String phone;

    @Schema(description = "邮箱地址")
    @DiffLogField(name = "邮箱地址")
    private String email;

    @Schema(description = "员工数量")
    @DiffLogField(name = "员工数量")
    private String employeeCount;

    @Schema(description = "单位地址")
    @DiffLogField(name = "单位地址")
    private String address;

    @Schema(description = "备注信息")
    @DiffLogField(name = "备注信息")
    private String remark;
}
