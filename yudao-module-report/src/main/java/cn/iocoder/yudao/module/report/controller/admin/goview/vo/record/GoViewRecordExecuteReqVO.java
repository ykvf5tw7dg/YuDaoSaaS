package cn.iocoder.yudao.module.report.controller.admin.goview.vo.record;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.Map;

@Schema(description = "管理后台 - GoView 数据集执行 Request VO")
@Data
public class GoViewRecordExecuteReqVO {
    @NotNull(message = "数据集编号不能为空")
    private Long id;
    private Map<String, Object> variables;
    private Integer maxRows;
}
