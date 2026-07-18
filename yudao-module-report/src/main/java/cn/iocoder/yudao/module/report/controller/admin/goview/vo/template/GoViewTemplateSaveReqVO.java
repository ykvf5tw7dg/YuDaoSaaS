package cn.iocoder.yudao.module.report.controller.admin.goview.vo.template;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 模板 Request VO")
@Data
public class GoViewTemplateSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "管理后台模板")
    @jakarta.validation.constraints.NotEmpty(message = "模板名称不能为空")
    private String name;

    @Schema(description = "缩略图 URL", example = "https://www.iocoder.cn/template.png")
    private String picUrl;

    @Schema(description = "模板类型", example = "管理后台")
    private String type;

    @Schema(description = "是否公开到模板市场", example = "true")
    private Boolean isPublic;

    @Schema(description = "备注", example = "适用于管理后台场景")
    private String remark;
}
