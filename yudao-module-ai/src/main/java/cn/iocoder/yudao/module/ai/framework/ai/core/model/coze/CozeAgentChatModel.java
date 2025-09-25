package cn.iocoder.yudao.module.ai.framework.ai.core.model.coze;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.ai.enums.chat.MessageTypeEnum;
import cn.iocoder.yudao.module.ai.framework.ai.core.model.coze.dto.KnowledgeDTO;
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

import java.util.*;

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
        log.info("智能体调用：问题-{}",prompt.getContents());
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
                            //ToDO:过滤掉输出节点中的知识库内容防止将结构化数据输出到页面
                            List<KnowledgeDTO> knowledgeDTOS = checkKnowledgeAnswer(event.getMessage().getContent());
                            if(knowledgeDTOS.size()>0){
                                return Mono.empty();
                            }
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

                        else if (ChatEventType.CONVERSATION_MESSAGE_COMPLETED.equals(event.getEvent())) {
                            if( MessageType.ANSWER.equals(event.getMessage().getType())){
                                //ToDO:获取响应的知识库内容
                                List<KnowledgeDTO> knowledgeDTOS = checkKnowledgeAnswer(event.getMessage().getContent());
                                if(knowledgeDTOS.size()>0){
                                    Map<String, Object> metadata = Map.of(
                                            "id", event.getMessage().getId(),
                                            "role", event.getMessage().getRole(),
                                            "msgType", MessageTypeEnum.knowledge.name(),
                                            "finishReason", "",
                                            "reasoningContent", "");
                                    AssistantMessage assistantMessage = new AssistantMessage(JSONUtil.toJsonStr(knowledgeDTOS), metadata, List.of());
                                    ChatGenerationMetadata generationMetadata = ChatGenerationMetadata.builder().build();
                                    generations.add(new Generation(assistantMessage, generationMetadata));
                                    return Mono.just(new ChatResponse(generations));
                                }
                            }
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
    /**
     *
     * @author ywc
     * @date 2025/9/25 15:09
     * @param answerContent [{outputList:[{"documentId":"xxx","sliceId":"xxx", "output":"xxx","score":"xxxx","documentName":"xxx","documentUrl":"http://xxxxxx"},]}]
     * @return java.util.List<com.zyf.fire.module.ai.framework.ai.core.model.coze.dto.KnowledgeDTO>
     */
    List<KnowledgeDTO>  checkKnowledgeAnswer(String answerContent){

        //ToDO:1、判定是否为知识库输出标准为，扣子工作流设置的”输出“节点中的outputList是否包含documenId
        boolean isJson = JsonUtils.isJson(answerContent);
        if (isJson){
            // 解析JSON字符串
            JSONArray jsonArray = JSONUtil.parseArray(answerContent);
            // 使用Map来去重，key为sliceId
            Map<Long, KnowledgeDTO> uniqueMap = new HashMap<>();
            // 遍历所有outputList
            for (Object item : jsonArray) {
                JSONObject jsonObject = (JSONObject) item;
                JSONArray outputList = jsonObject.getJSONArray("outputList");
                // 遍历outputList中的每个KnowledgeDTO
                for (Object outputItem : outputList) {
                    JSONObject outputJson = (JSONObject) outputItem;
                    KnowledgeDTO dto = new KnowledgeDTO();
                    // 填充DTO属性
                    dto.setDocumentId(outputJson.getLong("documentId"));
                    dto.setDocumentName(outputJson.getStr("documentName"));
                    dto.setDocumentUrl(outputJson.getStr("documentUrl"));
                    dto.setOutput(outputJson.getStr("output"));
                    dto.setScore(outputJson.getDouble("score"));
                    dto.setSliceId(outputJson.getLong("sliceId"));

                    // 使用sliceId作为唯一标识进行去重
                    uniqueMap.put(dto.getSliceId(), dto);
                }
            }

            // 返回去重后的列表
            return new ArrayList<>(uniqueMap.values());
        }
        return Collections.emptyList();
    }
    @Override
    public ChatOptions getDefaultOptions() {
        return null;
    }

}
