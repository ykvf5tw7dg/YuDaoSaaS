package cn.iocoder.yudao.module.report.controller.admin.goview.vo.flow;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GoViewFlowNodeLogRespVO {
    private Long id;
    private Long executionId;
    private String nodeId;
    private String nodeType;
    private String nodeName;
    private Object input;
    private Object output;
    private Integer status;
    private String errorMessage;
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;
    private Long durationMs;
}
