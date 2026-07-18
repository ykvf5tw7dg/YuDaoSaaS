package cn.iocoder.yudao.module.report.websocket;

import cn.iocoder.yudao.framework.websocket.core.listener.WebSocketMessageListener;
import cn.iocoder.yudao.module.report.service.goview.project.GoViewProjectService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

@Component
public class GoViewCollaborationJoinListener implements WebSocketMessageListener<GoViewCollaborationMessage> {
    @Resource private GoViewCollaborationRoomService roomService;
    @Resource private GoViewProjectService projectService;

    @Override
    public void onMessage(WebSocketSession session, GoViewCollaborationMessage message) {
        if (message.getProjectId() == null || projectService.getProject(message.getProjectId()) == null) return;
        roomService.join(message.getProjectId(), session);
    }

    @Override
    public String getType() { return "goview-collaboration-join"; }
}
