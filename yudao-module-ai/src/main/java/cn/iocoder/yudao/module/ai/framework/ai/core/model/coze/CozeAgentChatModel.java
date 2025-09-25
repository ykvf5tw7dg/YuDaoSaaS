package cn.iocoder.yudao.module.ai.framework.ai.core.model.coze;

import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import com.coze.openapi.client.chat.CreateChatReq;
import com.coze.openapi.client.chat.model.ChatEvent;
import com.coze.openapi.client.chat.model.ChatEventType;
import com.coze.openapi.client.connversations.message.model.Message;
import com.coze.openapi.client.connversations.message.model.MessageType;
import com.coze.openapi.service.service.CozeAPI;
import io.reactivex.Flowable;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.metadata.ChatGenerationMetadata;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Coze智能体 {@link ChatModel} 实现类
 *
 * @author yanwencheng
 */
@Slf4j
@RequiredArgsConstructor
public class CozeAgentChatModel implements ChatModel {

    public static final String MODEL_DEFAULT = "";


    private final CozeAPI cozeApi;

    @Override
    public ChatResponse call(Prompt prompt) {

        return null;
    }

    @Override
    public Flux<ChatResponse> stream(Prompt prompt) {
        Long loginUserId = SecurityFrameworkUtils.getLoginUser().getId();
        CreateChatReq req =
                CreateChatReq.builder()
                        .botID(prompt.getOptions().getModel())
                        .userID(String.valueOf(loginUserId))

                        .messages(Collections.singletonList(Message.buildUserQuestionText(prompt.getContents())))
                        .build();
        cozeApi.chat().stream(req);
        Flowable<ChatEvent> resp = cozeApi.chat().stream(req);

        return Flux.from(resp)
                .subscribeOn(Schedulers.boundedElastic())
                .concatMap(event -> {
                    List<Generation> generations = new ArrayList<>();
                    try {
                        log.info("扣子事件=============type:{},messageType:{},content:{}",event.getEvent().getValue(),event.getMessage()!=null?event.getMessage().getType().getValue():"",event.getMessage()!=null?event.getMessage().getContent():"");
                        if (ChatEventType.CONVERSATION_MESSAGE_DELTA.equals(event.getEvent())) {
                            Map<String, Object> metadata = Map.of(
                                    "id", event.getMessage().getId(),
                                    "role", event.getMessage().getRole(),
                                    "finishReason", "",
                                    "reasoningContent", "");
                            // 增量消息
                            AssistantMessage assistantMessage = new AssistantMessage(event.getMessage().getContent(), metadata, List.of());

                            ChatGenerationMetadata generationMetadata = ChatGenerationMetadata.builder().build();
                            generations.add(new Generation(assistantMessage, generationMetadata));
                            return Mono.just(new ChatResponse(generations));
                        }
                        //推荐
                        else if (ChatEventType.CONVERSATION_MESSAGE_COMPLETED.equals(event.getEvent())) {
                            if( MessageType.FOLLOW_UP.equals(event.getMessage().getType())) {
                                Map<String, Object> metadata = Map.of(
                                        "id", event.getMessage().getId(),
                                        "role", event.getMessage().getRole(),
                                        "msgType", event.getMessage().getType(),
                                        "finishReason", "",
                                        "reasoningContent", "");
                                AssistantMessage assistantMessage = new AssistantMessage(event.getMessage().getContent(), metadata, List.of());
                                ChatGenerationMetadata generationMetadata = ChatGenerationMetadata.builder().build();
                                generations.add(new Generation(assistantMessage, generationMetadata));
                                return Mono.just(new ChatResponse(generations));
                            }
                        } else if (ChatEventType.DONE.equals(event.getEvent())) {
                            cozeApi.shutdownExecutor();
                            return Mono.empty();
                        }
                        return Mono.empty();
                    } catch (Exception e) {
                        log.error("Error processing chat event", e);
                        return Mono.error(e);
                    }
                })
                .doOnError(e -> log.error("Chat stream error", e))
                .onErrorResume(e -> Flux.error(new RuntimeException("Chat stream failed", e)));


    }

    @Override
    public ChatOptions getDefaultOptions() {
        return null;
    }

}
