package cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Schema(description = "管理后台 - GoView 数据工作流执行 Response VO")
@Data
public class GoViewFlowExecutionRespVO {
    private Long id;
    private Long flowId;
    private String triggerType;
    private Map<String, Object> input;
    private Object output;
    private Integer status;
    private String currentNodeId;
    private String errorMessage;
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;
}
