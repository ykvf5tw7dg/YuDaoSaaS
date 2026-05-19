package cn.iocoder.yudao.module.system.controller.admin.org.vo.org;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "管理后台 - 组织架构精简 Response VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrgSimpleRespVO {

    @Schema(description = "组织主键 ID", example = "1")
    private Long orgId;

    @Schema(description = "组织编码", example = "ORG-001")
    private String orgCode;

    @Schema(description = "组织名称", example = "集团总部")
    private String orgName;

    @Schema(description = "上级组织 ID", example = "0")
    private Long parentId;
}
