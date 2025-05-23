package cn.iocoder.yudao.module.bpm.framework.flowable.core.listener;

/**
 * @Author whc
 * @Date 2025/5/21 11:30
 */
import org.flowable.common.engine.impl.interceptor.Command;
import org.flowable.common.engine.impl.interceptor.CommandContext;
import org.flowable.engine.impl.persistence.entity.ExecutionEntity;
import org.flowable.engine.impl.persistence.entity.ExecutionEntityManager;
import org.flowable.engine.impl.util.CommandContextUtil;

public class DeleteExecutionCommand implements Command<Void> {

    private final String executionId;
    private final String reason;

    public DeleteExecutionCommand(String executionId, String reason) {
        this.executionId = executionId;
        this.reason = reason;
    }

    @Override
    public Void execute(CommandContext commandContext) {
        ExecutionEntityManager executionEntityManager = CommandContextUtil.getExecutionEntityManager(commandContext);
        ExecutionEntity execution = executionEntityManager.findById(executionId);
        if (execution != null) {
            executionEntityManager.deleteExecutionAndRelatedData(execution, reason, false);
        }
        return null;
    }
}

