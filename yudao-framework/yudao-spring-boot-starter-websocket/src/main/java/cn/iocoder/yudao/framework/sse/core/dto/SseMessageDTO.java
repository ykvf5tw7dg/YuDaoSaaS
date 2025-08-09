package cn.iocoder.yudao.framework.sse.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * SSE 消息对象
 * 用于在 Redis 发布订阅中传递消息
 *
 * @author xiaoxin
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SseMessageDTO {
    /**
     * 用户类型
     */
    private Integer userType;

    /**
     * 用户ID
     */
    private List<Long> userIds;

    /**
     * 消息内容
     */
    private String message;


}