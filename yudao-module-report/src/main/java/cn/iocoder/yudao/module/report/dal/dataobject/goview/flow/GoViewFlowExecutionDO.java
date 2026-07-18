package cn.iocoder.yudao.module.report.dal.dataobject.goview.flow;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

@TableName("report_go_view_flow_execution")
@KeySequence("report_go_view_flow_execution_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewFlowExecutionDO extends BaseDO {
    @TableId
    private Long id;
    private Long flowId;
    private String triggerType;
    private String inputData;
    private String outputData;
    private Integer status;
    private String currentNodeId;
    private String errorMessage;
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;
}
