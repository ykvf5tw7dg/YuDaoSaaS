package cn.iocoder.yudao.module.system.controller.admin.org.vo.org;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 组织架构列表 Request VO")
@Data
public class OrgListReqVO {

    @Schema(description = "组织编码，精确匹配", example = "HR-001")
    private String orgCode;

    @Schema(description = "组织名称，模糊匹配", example = "华东工厂")
    private String orgName;

    @Schema(description = "上级组织 ID", example = "0")
    private Long parentId;

    @Schema(description = "组织层级", example = "2")
    private Integer orgLevel;

    @Schema(description = "组织类型", example = "1")
    private Integer orgType;

    @Schema(description = "组织状态", example = "1")
    private Integer orgStatus;
}
