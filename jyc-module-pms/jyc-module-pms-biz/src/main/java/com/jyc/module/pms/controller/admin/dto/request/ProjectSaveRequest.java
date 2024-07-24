package com.jyc.module.pms.controller.admin.dto.request;

import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

@Schema(description = "管理后台 - PMS 项目创建/更新 Request")
@Data
public class ProjectSaveRequest {
    @Schema(description = "项目编号")
    private Long id;

    @Schema(description = "项目名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "项目名称")
    @NotEmpty(message = "项目名称不能为空")
    private String name;

    @Schema(description = "项目类型", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "项目类型")
    @NotEmpty(message = "项目类型不能为空")
    private String type;

    @Schema(description = "项目描述", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "项目描述")
    @NotEmpty(message = "项目描述不能为空")
    private String description;

    @Schema(description = "客户编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "客户编号")
//    @NotNull(message = "客户编号不能为空")
    private Long customerId;

    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "客户名称")
    @NotEmpty(message = "客户名称不能为空")
    private String customer;

    @Schema(description = "项目状态", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "项目状态")
//    @NotEmpty(message = "项目状态不能为空")
    private String status;

    @Schema(description = "项目预计启动日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "项目预计启动日期")
    @NotNull(message = "项目预计启动日期不能为空")
    private Date estBeginDate;

    @Schema(description = "项目预计结项日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "项目预计结项日期")
    @NotNull(message = "项目预计结项日期不能为空")
    private Date estEndDate;

    @Schema(description = "预估项目收入", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "预估项目收入")
    @NotNull(message = "预估项目收入不能为空")
    private BigDecimal estAmount;

    @Schema(description = "预估项目费用")
    @DiffLogField(name = "预估项目收入")
    private BigDecimal estFee;

    @Schema(description = "项目负责人", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "项目负责人")
    @NotNull(message = "项目负责人不能为空")
    private Long leaderId;

    @Schema(description = "项目PD", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "项目PD")
    @NotNull(message = "PD不能为空")
    private Long pdId;

    @Schema(description = "项目PM", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "项目PM")
    @NotNull(message = "PM不能为空")
    private Long pmId;

    @Schema(description = "项目BD", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "项目BD")
    @NotNull(message = "BD不能为空")
    private Long bdId;

    @Schema(description = "专家支持", requiredMode = Schema.RequiredMode.REQUIRED)
    @DiffLogField(name = "专家支持")
    @NotNull(message = "专家支持不能为空")
    private Long expertId;
}
