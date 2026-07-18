package cn.iocoder.yudao.module.report.controller.admin.goview.fun.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 函数库 Response VO")
@Data
public class GoViewFunRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "工作空间编号", example = "1")
    private Long workspaceId;

    @Schema(description = "函数名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "数据格式化")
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

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
