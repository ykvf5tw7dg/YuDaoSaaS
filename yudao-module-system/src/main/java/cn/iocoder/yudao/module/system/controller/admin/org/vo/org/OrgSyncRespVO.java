package cn.iocoder.yudao.module.system.controller.admin.org.vo.org;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 组织 HR 同步结果 Response VO")
@Data
public class OrgSyncRespVO {

    @Schema(description = "同步模式", example = "increment")
    private String mode;

    @Schema(description = "编码校验结果", example = "组织编码校验通过")
    private String codeCheck;

    @Schema(description = "新增数量", example = "10")
    private Integer created;

    @Schema(description = "修改数量", example = "8")
    private Integer updated;

    @Schema(description = "失效数量", example = "2")
    private Integer disabled;

    @Schema(description = "提示消息", example = "已完成 HR 增量同步")
    private String message;
}
