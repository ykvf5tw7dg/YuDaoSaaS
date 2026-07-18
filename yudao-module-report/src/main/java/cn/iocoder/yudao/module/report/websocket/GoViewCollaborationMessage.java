package cn.iocoder.yudao.module.report.websocket;

import lombok.Data;

@Data
public class GoViewCollaborationMessage {
    private Long projectId;
    private String action;
    private String payload;
    private Long revision;
}
