package cn.iocoder.yudao.module.system.controller.admin.tenant.vo.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

@Schema(description = "管理后台 - 租户添加笔记数量 Request VO")
@Data
public class TenantAddNoteCountReqVO {
    @Schema(description = "租户编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long tenantId;

    @Schema(description = "笔记数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "笔记数量不能为空")
    private Long noteCount;
}