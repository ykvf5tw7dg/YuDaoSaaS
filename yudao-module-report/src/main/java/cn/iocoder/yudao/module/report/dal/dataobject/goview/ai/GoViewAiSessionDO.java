package cn.iocoder.yudao.module.report.dal.dataobject.goview.ai;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView AI 会话表
 */
@TableName(value = "report_go_view_ai_session", autoResultMap = true)
@KeySequence("report_go_view_ai_session_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewAiSessionDO extends BaseDO {

    @TableId
    private Long id;

    private Long workspaceId;

    private Long projectId;

    private String title;

    private String prompt;

    private String resultContent;

    private Integer status;

    private String errorMsg;
}
