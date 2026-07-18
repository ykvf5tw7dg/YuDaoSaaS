package cn.iocoder.yudao.module.report.controller.admin.goview.project.vo;

import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 项目 Response VO")
@Data
public class GoViewProjectRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "18993")
    @ExcelProperty("项目编号")
    private Long id;

    @Schema(description = "项目名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("项目名称")
    private String name;

    @Schema(description = "发布状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("发布状态")
    private Integer status;

    @Schema(description = "报表内容")
    private String content;

    @Schema(description = "预览图片 URL", example = "https://www.iocoder.cn")
    private String picUrl;

    @Schema(description = "项目备注", example = "你猜")
    @ExcelProperty("项目备注")
    private String remark;

    @Schema(description = "公开预览短码", example = "abc123")
    private String code;

    @Schema(description = "工作空间编号", example = "1")
    @ExcelProperty("工作空间编号")
    private Long workspaceId;

    @Schema(description = "文件夹编号", example = "0")
    private Long folderId;

    @Schema(description = "画布宽度", example = "1920")
    private Integer width;

    @Schema(description = "画布高度", example = "1080")
    private Integer height;

    @Schema(description = "来源类型", example = "created")
    @ExcelProperty("来源类型")
    private String sourceType;

    @Schema(description = "排序", example = "0")
    private Integer sort;

    @Schema(description = "分类 ID", example = "1")
    private Long categoryId;

    @Schema(description = "大屏背景图 URL")
    private String backgroundUrl;

    @Schema(description = "查看次数", example = "0")
    private Integer viewCount;

    @Schema(description = "编辑次数", example = "0")
    private Integer editCount;

    @Schema(description = "发布时间")
    private LocalDateTime publishedAt;

    @Schema(description = "创建人编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "当前用户的项目权限：owner/edit/view")
    private String permission;

    @Schema(description = "当前用户是否可管理项目协作者")
    private Boolean canManage;
}
