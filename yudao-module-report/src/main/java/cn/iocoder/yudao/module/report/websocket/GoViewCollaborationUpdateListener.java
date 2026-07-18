package cn.iocoder.yudao.module.report.websocket;

import cn.iocoder.yudao.framework.websocket.core.listener.WebSocketMessageListener;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

@Component
public class GoViewCollaborationUpdateListener implements WebSocketMessageListener<GoViewCollaborationMessage> {
    @Resource private GoViewCollaborationRoomService roomService;

    @Override
    public void onMessage(WebSocketSession session, GoViewCollaborationMessage message) {
        if (message.getProjectId() == null || !roomService.contains(message.getProjectId(), session)) return;
        roomService.broadcast(message.getProjectId(), session, message.getAction(), message.getPayload(), message.getRevision());
    }

    @Override
    public String getType() { return "goview-collaboration-update"; }
}
