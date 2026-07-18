package cn.iocoder.yudao.module.report.controller.admin.goview.threed.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 3D大屏 Request VO")
@Data
public class GoView3dSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "工作空间编号", example = "1")
    private Long workspaceId;

    @Schema(description = "文件夹编号", example = "0")
    private Long folderId;

    @Schema(description = "3D大屏名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "智慧工厂3D大屏")
    @jakarta.validation.constraints.NotEmpty(message = "3D大屏名称不能为空")
    private String name;

    @Schema(description = "图标", example = "icon-factory")
    private String icon;

    @Schema(description = "模型文件 URL")
    private String modelUrl;

    @Schema(description = "模型文件大小")
    private Long fileSize;

    @Schema(description = "分类", example = "1")
    private Integer category;

    @Schema(description = "访问密码", example = "123456")
    private String password;

    @Schema(description = "版本号", example = "1.0.0")
    private String version;

    @Schema(description = "状态（0-未发布 1-已发布）", example = "1")
    private Integer status;

    @Schema(description = "来源类型", example = "created")
    private String sourceType;

    @Schema(description = "排序", example = "0")
    private Integer sort;

    @Schema(description = "备注", example = "展示工厂生产数据")
    private String remark;
}
