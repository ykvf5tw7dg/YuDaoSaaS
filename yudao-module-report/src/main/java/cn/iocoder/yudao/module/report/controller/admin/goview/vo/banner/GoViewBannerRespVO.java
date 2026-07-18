package cn.iocoder.yudao.module.report.controller.admin.goview.vo.banner;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 轮播 Response VO")
@Data
public class GoViewBannerRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "轮播名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "首页轮播")
    private String name;

    @Schema(description = "展示模式", example = "carousel")
    private String displayMode;

    @Schema(description = "是否自动播放", example = "true")
    private Boolean autoPlay;

    @Schema(description = "每屏播放时长（秒）", example = "30")
    private Integer duration;

    @Schema(description = "切换效果", example = "fade")
    private String effect;

    @Schema(description = "是否显示控制器", example = "true")
    private Boolean showControl;

    @Schema(description = "大屏 ID 集合（JSON 数组）", example = "[1, 2, 3]")
    private String screens;

    @Schema(description = "备注", example = "展示公司核心数据看板")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
