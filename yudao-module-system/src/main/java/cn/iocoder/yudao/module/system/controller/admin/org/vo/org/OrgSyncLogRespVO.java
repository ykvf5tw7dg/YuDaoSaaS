package cn.iocoder.yudao.module.system.controller.admin.org.vo.org;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 组织 HR 同步日志 Response VO")
@Data
public class OrgSyncLogRespVO {

    @Schema(description = "日志编号", example = "1")
    private Long id;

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

    @Schema(description = "同步明细")
    private List<OrgSyncLogDetailRespVO> details;

    @Schema(description = "同步时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}
