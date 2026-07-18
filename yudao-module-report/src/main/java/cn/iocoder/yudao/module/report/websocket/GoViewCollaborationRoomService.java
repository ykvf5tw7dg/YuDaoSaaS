package cn.iocoder.yudao.module.report.websocket;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.websocket.core.sender.WebSocketMessageSender;
import cn.iocoder.yudao.framework.websocket.core.util.WebSocketFrameworkUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.socket.WebSocketSession;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GoViewCollaborationRoomService {
    private final ConcurrentHashMap<Long, Set<WebSocketSession>> rooms = new ConcurrentHashMap<>();
    @Autowired(required = false)
    private WebSocketMessageSender sender;

    public void join(Long projectId, WebSocketSession session) {
        rooms.computeIfAbsent(projectId, key -> ConcurrentHashMap.newKeySet()).add(session);
        broadcast(projectId, session, "presence", "join", null);
    }

    public boolean contains(Long projectId, WebSocketSession session) {
        return rooms.getOrDefault(projectId, Set.of()).contains(session);
    }

    public void broadcast(Long projectId, WebSocketSession source, String action, String payload, Long revision) {
        Set<WebSocketSession> sessions = rooms.get(projectId);
        if (sessions == null || sender == null) return;
        sessions.removeIf(session -> !session.isOpen());
        GoViewCollaborationMessage message = new GoViewCollaborationMessage();
        message.setProjectId(projectId); message.setAction(action); message.setPayload(payload); message.setRevision(revision);
        java.util.Map<String, Object> envelope = new java.util.LinkedHashMap<>();
        envelope.put("message", message); envelope.put("userId", WebSocketFrameworkUtils.getLoginUserId(source)); envelope.put("sessionId", source.getId());
        String content = JsonUtils.toJsonString(envelope);
        sessions.stream().filter(session -> !session.getId().equals(source.getId()))
                .forEach(session -> sender.send(session.getId(), "goview-collaboration-receive", content));
    }
}
