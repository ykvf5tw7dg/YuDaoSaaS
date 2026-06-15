package cn.iocoder.yudao.module.system.controller.admin.org.vo.org;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 组织架构创建/修改 Request VO")
@Data
public class OrgSaveReqVO {

    @Schema(description = "组织主键 ID", example = "1")
    private Long orgId;

    @Schema(description = "组织编码", example = "ORG-001")
    @Size(max = 255, message = "组织编码长度不能超过 255 个字符")
    private String orgCode;

    @Schema(description = "组织名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "集团总部")
    @NotBlank(message = "组织名称不能为空")
    @Size(max = 64, message = "组织名称长度不能超过 64 个字符")
    private String orgName;

    @Schema(description = "上级组织 ID", example = "0")
    private Long parentId;

    @Schema(description = "上级组织编码", example = "ROOT")
    @Size(max = 30, message = "上级组织编码长度不能超过 30 个字符")
    private String parentCode;

    @Schema(description = "组织层级", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "组织层级不能为空")
    private Integer orgLevel;

    @Schema(description = "组织类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "组织类型不能为空")
    private Integer orgType;

    @Schema(description = "组织状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "组织状态不能为空")
    private Integer orgStatus;

    @Schema(description = "组织有效截止日期")
    private LocalDateTime endDate;
}
