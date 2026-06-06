package cn.iocoder.yudao.module.system.controller.admin.org.vo.org;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 组织 HR 同步日志明细 Response VO")
@Data
public class OrgSyncLogDetailRespVO {

    @Schema(description = "日志批次 ID", example = "1")
    private Long logId;

    @Schema(description = "动作类型", example = "created")
    private String actionType;

    @Schema(description = "组织编码", example = "1001001")
    private String orgCode;

    @Schema(description = "组织名称", example = "总装一车间")
    private String orgName;

    @Schema(description = "上级编码", example = "1001")
    private String parentCode;

    @Schema(description = "组织层级", example = "3")
    private Integer orgLevel;

    @Schema(description = "组织状态", example = "1")
    private Integer orgStatus;

    @Schema(description = "变更说明", example = "名称: 老名称 -> 新名称")
    private String changeSummary;
}
