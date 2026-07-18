package cn.iocoder.yudao.module.report.controller.admin.goview.vo.component;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 自定义组件 Request VO")
@Data
public class GoViewComponentSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "组件名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "柱状图")
    @jakarta.validation.constraints.NotEmpty(message = "组件名称不能为空")
    private String name;

    @Schema(description = "组件内容", example = "{\"type\":\"bar\"}")
    private String content;

    @Schema(description = "组件图片", example = "https://example.com/img.png")
    private String img;

    @Schema(description = "组件类型", example = "1")
    private Integer type;

    @Schema(description = "是否公开", example = "true")
    private Boolean isPublic;

    @Schema(description = "备注", example = "自定义柱状图组件")
    private String remark;
}
