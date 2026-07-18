package cn.iocoder.yudao.module.report.controller.admin.goview.global.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 全局变量 Request VO")
@Data
public class GoViewGlobalSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "工作空间编号", example = "1")
    private Long workspaceId;

    @Schema(description = "变量名", requiredMode = Schema.RequiredMode.REQUIRED, example = "apiUrl")
    @jakarta.validation.constraints.NotEmpty(message = "变量名不能为空")
    private String name;

    @Schema(description = "变量值", example = "http://api.example.com")
    private String value;

    @Schema(description = "变量类型", example = "string")
    private String varType;

    @Schema(description = "备注", example = "API 基础地址")
    private String remark;
}
