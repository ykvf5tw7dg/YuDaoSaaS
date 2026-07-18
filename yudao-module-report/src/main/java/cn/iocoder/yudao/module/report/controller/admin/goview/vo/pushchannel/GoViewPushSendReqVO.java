package cn.iocoder.yudao.module.report.controller.admin.goview.vo.pushchannel;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.Map;

@Data
public class GoViewPushSendReqVO {
    @NotNull(message = "推送渠道编号不能为空")
    private Long channelId;
    private Long templateId;
    private String title;
    private String content;
    private Map<String, Object> variables;
}
