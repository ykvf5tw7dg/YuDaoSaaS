package cn.iocoder.yudao.module.report.controller.admin.goview.fun.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 函数库 Request VO")
@Data
public class GoViewFunSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "工作空间编号", example = "1")
    private Long workspaceId;

    @Schema(description = "函数名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "数据格式化")
    @jakarta.validation.constraints.NotEmpty(message = "函数名称不能为空")
    private String name;

    @Schema(description = "函数类型", example = "format")
    private String funType;

    @Schema(description = "函数内容", example = "function format(data) { return data; }")
    private String content;

    @Schema(description = "参数", example = "{\"data\":\"Object\"}")
    private String params;

    @Schema(description = "返回类型", example = "Object")
    private String returnType;

    @Schema(description = "备注", example = "数据格式化函数")
    private String remark;
}
