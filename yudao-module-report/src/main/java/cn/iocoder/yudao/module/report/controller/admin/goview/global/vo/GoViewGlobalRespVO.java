package cn.iocoder.yudao.module.report.controller.admin.goview.global.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 全局变量 Response VO")
@Data
public class GoViewGlobalRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "工作空间编号", example = "1")
    private Long workspaceId;

    @Schema(description = "变量名", requiredMode = Schema.RequiredMode.REQUIRED, example = "apiUrl")
    private String name;

    @Schema(description = "变量值", example = "http://api.example.com")
    private String value;

    @Schema(description = "变量类型", example = "string")
    private String varType;

    @Schema(description = "备注", example = "API 基础地址")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
