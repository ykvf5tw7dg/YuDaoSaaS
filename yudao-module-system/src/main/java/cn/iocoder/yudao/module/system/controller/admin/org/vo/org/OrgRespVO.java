package cn.iocoder.yudao.module.system.controller.admin.org.vo.org;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 组织架构 Response VO")
@Data
public class OrgRespVO {

    @Schema(description = "组织主键 ID", example = "1")
    private Long orgId;

    @Schema(description = "组织编码", example = "ORG-001")
    private String orgCode;

    @Schema(description = "组织名称", example = "集团总部")
    private String orgName;

    @Schema(description = "上级组织 ID", example = "0")
    private Long parentId;

    @Schema(description = "上级组织编码", example = "ROOT")
    private String parentCode;

    @Schema(description = "组织层级", example = "1")
    private Integer orgLevel;

    @Schema(description = "组织类型", example = "1")
    private Integer orgType;

    @Schema(description = "组织状态", example = "1")
    private Integer orgStatus;

    @Schema(description = "有效截止日期")
    private LocalDateTime endDate;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
