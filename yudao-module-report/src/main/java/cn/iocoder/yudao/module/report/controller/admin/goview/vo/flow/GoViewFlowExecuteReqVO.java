package cn.iocoder.yudao.module.report.controller.admin.goview.vo.flow;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;

@Schema(description = "管理后台 - GoView 数据工作流执行 Request VO")
@Data
public class GoViewFlowExecuteReqVO {
    @NotNull(message = "流程编号不能为空")
    private Long flowId;
    private String triggerType = "manual";
    private Map<String, Object> input;
}
