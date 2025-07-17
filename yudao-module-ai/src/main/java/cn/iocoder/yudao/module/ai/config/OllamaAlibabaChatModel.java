package cn.iocoder.yudao.module.ai.config;

import com.fasterxml.jackson.core.type.TypeReference;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.ToolResponseMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.metadata.ChatGenerationMetadata;
import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.ai.chat.metadata.DefaultUsage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.model.MessageAggregator;
import org.springframework.ai.chat.observation.ChatModelObservationContext;
import org.springframework.ai.chat.observation.ChatModelObservationConvention;
import org.springframework.ai.chat.observation.ChatModelObservationDocumentation;
import org.springframework.ai.chat.observation.DefaultChatModelObservationConvention;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.model.ModelOptionsUtils;
import org.springframework.ai.model.tool.*;
import org.springframework.ai.observation.conventions.AiProvider;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.ai.ollama.api.OllamaOptions;
import org.springframework.ai.ollama.api.common.OllamaApiConstants;
import org.springframework.ai.ollama.management.ModelManagementOptions;
import org.springframework.ai.ollama.management.OllamaModelManager;
import org.springframework.ai.ollama.management.PullModelStrategy;
import org.springframework.ai.tool.definition.ToolDefinition;
import org.springframework.ai.util.json.JsonParser;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.*;


/**
 * @author: Bi
 * @date: 2025/6/2
 */
@Slf4j
public class OllamaAlibabaChatModel implements ChatModel {
    private static final Logger logger = LoggerFactory.getLogger(OllamaAlibabaChatModel.class);
    private static final String DONE = "done";
    private static final String METADATA_PROMPT_EVAL_COUNT = "prompt-eval-count";
    private static final String METADATA_EVAL_COUNT = "eval-count";
    private static final String METADATA_CREATED_AT = "created-at";
    private static final String METADATA_TOTAL_DURATION = "total-duration";
    private static final String METADATA_LOAD_DURATION = "load-duration";
    private static final String METADATA_PROMPT_EVAL_DURATION = "prompt-eval-duration";
    private static final String METADATA_EVAL_DURATION = "eval-duration";
    private static final ChatModelObservationConvention DEFAULT_OBSERVATION_CONVENTION = new DefaultChatModelObservationConvention();
    private static final ToolCallingManager DEFAULT_TOOL_CALLING_MANAGER = ToolCallingManager.builder().build();
    private final OllamaApi chatApi;
    private final OllamaOptions defaultOptions;
    private final ObservationRegistry observationRegistry;
    private final OllamaModelManager modelManager;
    private final ToolCallingManager toolCallingManager;
    private final ToolExecutionEligibilityPredicate toolExecutionEligibilityPredicate;
    private ChatModelObservationConvention observationConvention;

    public OllamaAlibabaChatModel(OllamaApi ollamaApi, OllamaOptions defaultOptions, ToolCallingManager toolCallingManager, ObservationRegistry observationRegistry, ModelManagementOptions modelManagementOptions) {
        this(ollamaApi, defaultOptions, toolCallingManager, observationRegistry, modelManagementOptions, new DefaultToolExecutionEligibilityPredicate());
    }

    public OllamaAlibabaChatModel(OllamaApi ollamaApi, OllamaOptions defaultOptions, ToolCallingManager toolCallingManager, ObservationRegistry observationRegistry, ModelManagementOptions modelManagementOptions, ToolExecutionEligibilityPredicate toolExecutionEligibilityPredicate) {
        this.observationConvention = DEFAULT_OBSERVATION_CONVENTION;
        Assert.notNull(ollamaApi, "ollamaApi must not be null");
        Assert.notNull(defaultOptions, "defaultOptions must not be null");
        Assert.notNull(toolCallingManager, "toolCallingManager must not be null");
        Assert.notNull(observationRegistry, "observationRegistry must not be null");
        Assert.notNull(modelManagementOptions, "modelManagementOptions must not be null");
        Assert.notNull(toolExecutionEligibilityPredicate, "toolExecutionEligibilityPredicate must not be null");
        this.chatApi = ollamaApi;
        this.defaultOptions = defaultOptions;
        this.toolCallingManager = toolCallingManager;
        this.observationRegistry = observationRegistry;
        this.modelManager = new OllamaModelManager(this.chatApi, modelManagementOptions);
        this.toolExecutionEligibilityPredicate = toolExecutionEligibilityPredicate;
        this.initializeModel(defaultOptions.getModel(), modelManagementOptions.pullModelStrategy());
    }

    public static Builder builder() {
        return new Builder();
    }

    static ChatResponseMetadata from(OllamaApi.ChatResponse response, ChatResponse previousChatResponse) {
        Assert.notNull(response, "OllamaApi.ChatResponse must not be null");
        DefaultUsage newUsage = getDefaultUsage(response);
        Integer promptTokens = newUsage.getPromptTokens();
        Integer generationTokens = newUsage.getCompletionTokens();
        int totalTokens = newUsage.getTotalTokens();
        Duration evalDuration = response.getEvalDuration();
        Duration promptEvalDuration = response.getPromptEvalDuration();
        Duration loadDuration = response.getLoadDuration();
        Duration totalDuration = response.getTotalDuration();
        if (previousChatResponse != null && previousChatResponse.getMetadata() != null) {
            if (previousChatResponse.getMetadata().get("eval-duration") != null && evalDuration != null) {
                evalDuration = evalDuration.plus((Duration) Objects.requireNonNull(previousChatResponse.getMetadata().get("eval-duration")));
            }

            if (previousChatResponse.getMetadata().get("prompt-eval-duration") != null && promptEvalDuration != null) {
                promptEvalDuration = promptEvalDuration.plus((Duration) Objects.requireNonNull(previousChatResponse.getMetadata().get("prompt-eval-duration")));
            }

            if (previousChatResponse.getMetadata().get("load-duration") != null && loadDuration != null) {
                loadDuration = loadDuration.plus((Duration) Objects.requireNonNull(previousChatResponse.getMetadata().get("load-duration")));
            }

            if (previousChatResponse.getMetadata().get("total-duration") != null && totalDuration != null) {
                totalDuration = totalDuration.plus((Duration) Objects.requireNonNull(previousChatResponse.getMetadata().get("total-duration")));
            }

            if (previousChatResponse.getMetadata().getUsage() != null) {
                promptTokens = promptTokens + previousChatResponse.getMetadata().getUsage().getPromptTokens();
                generationTokens = generationTokens + previousChatResponse.getMetadata().getUsage().getCompletionTokens();
                totalTokens += previousChatResponse.getMetadata().getUsage().getTotalTokens();
            }
        }

        DefaultUsage aggregatedUsage = new DefaultUsage(promptTokens, generationTokens, totalTokens);
        return ChatResponseMetadata.builder().usage(aggregatedUsage).model(response.model()).keyValue("created-at", response.createdAt()).keyValue("eval-duration", evalDuration).keyValue("eval-count", aggregatedUsage.getCompletionTokens()).keyValue("load-duration", loadDuration).keyValue("prompt-eval-duration", promptEvalDuration).keyValue("prompt-eval-count", aggregatedUsage.getPromptTokens()).keyValue("total-duration", totalDuration).keyValue("done", response.done()).build();
    }

    private static DefaultUsage getDefaultUsage(OllamaApi.ChatResponse response) {
        return new DefaultUsage((Integer)Optional.ofNullable(response.promptEvalCount()).orElse(0), (Integer)Optional.ofNullable(response.evalCount()).orElse(0));
    }

    public ChatResponse call(Prompt prompt) {
        Prompt requestPrompt = this.buildRequestPrompt(prompt);
        return this.internalCall(requestPrompt, (ChatResponse)null);
    }

    private ChatResponse internalCall(Prompt prompt, ChatResponse previousChatResponse) {
        OllamaApi.ChatRequest request = this.ollamaChatRequest(prompt, false);
        ChatModelObservationContext observationContext = ChatModelObservationContext.builder().prompt(prompt).provider(OllamaApiConstants.PROVIDER_NAME).build();
        ChatResponse response = (ChatResponse)ChatModelObservationDocumentation.CHAT_MODEL_OPERATION.observation(this.observationConvention, DEFAULT_OBSERVATION_CONVENTION, () -> observationContext, this.observationRegistry).observe(() -> {
            OllamaApi.ChatResponse ollamaResponse = this.chatApi.chat(request);
            List<AssistantMessage.ToolCall> toolCalls = ollamaResponse.message().toolCalls() == null ? List.of() : ollamaResponse.message().toolCalls().stream().map((toolCall) -> new AssistantMessage.ToolCall("", "function", toolCall.function().name(), ModelOptionsUtils.toJsonString(toolCall.function().arguments()))).toList();
            AssistantMessage assistantMessage = new AssistantMessage(ollamaResponse.message().content(), Map.of(), toolCalls);
            ChatGenerationMetadata generationMetadata = ChatGenerationMetadata.NULL;
            if (ollamaResponse.promptEvalCount() != null && ollamaResponse.evalCount() != null) {
                generationMetadata = ChatGenerationMetadata.builder().finishReason(ollamaResponse.doneReason()).build();
            }

            Generation generator = new Generation(assistantMessage, generationMetadata);
            ChatResponse chatResponse = new ChatResponse(List.of(generator), from(ollamaResponse, previousChatResponse));
            observationContext.setResponse(chatResponse);
            return chatResponse;
        });
        if (this.toolExecutionEligibilityPredicate.isToolExecutionRequired(prompt.getOptions(), response)) {
            ToolExecutionResult toolExecutionResult = this.toolCallingManager.executeToolCalls(prompt, response);
            return toolExecutionResult.returnDirect() ? ChatResponse.builder().from(response).generations(ToolExecutionResult.buildGenerations(toolExecutionResult)).build() : this.internalCall(new Prompt(toolExecutionResult.conversationHistory(), prompt.getOptions()), response);
        } else {
            return response;
        }
    }

    public Flux<ChatResponse> stream(Prompt prompt) {
        Prompt requestPrompt = this.buildRequestPrompt(prompt);
        return this.internalStream(requestPrompt, (ChatResponse)null);
    }

    private Flux<ChatResponse> internalStream(Prompt prompt, ChatResponse previousChatResponse) {
        return Flux.deferContextual((contextView) -> {
            OllamaApi.ChatRequest request = this.ollamaChatRequest(prompt, true);
            ChatModelObservationContext observationContext = ChatModelObservationContext.builder().prompt(prompt).provider(AiProvider.OLLAMA.value()).build();
            Observation observation = ChatModelObservationDocumentation.CHAT_MODEL_OPERATION.observation(this.observationConvention, DEFAULT_OBSERVATION_CONVENTION, () -> observationContext, this.observationRegistry);
            observation.parentObservation((Observation)contextView.getOrDefault("micrometer.observation", (Object)null)).start();
            Flux<OllamaApi.ChatResponse> ollamaResponse = this.chatApi.streamingChat(request);
            Flux<ChatResponse> chatResponse = ollamaResponse.map((chunk) -> {
                String content = chunk.message() != null ? chunk.message().content() : "";
                List<AssistantMessage.ToolCall> toolCalls = List.of();
                if (chunk.message() != null && chunk.message().toolCalls() != null) {
                    toolCalls = chunk.message().toolCalls().stream().map((toolCall) -> new AssistantMessage.ToolCall("", "function", toolCall.function().name(), ModelOptionsUtils.toJsonString(toolCall.function().arguments()))).toList();
                }

                AssistantMessage assistantMessage = new AssistantMessage(content, Map.of(), toolCalls);
                ChatGenerationMetadata generationMetadata = ChatGenerationMetadata.NULL;
                if (chunk.promptEvalCount() != null && chunk.evalCount() != null) {
                    generationMetadata = ChatGenerationMetadata.builder().finishReason(chunk.doneReason()).build();
                }

                Generation generator = new Generation(assistantMessage, generationMetadata);
                return new ChatResponse(List.of(generator), from(chunk, previousChatResponse));
            });
            Flux<ChatResponse> chatResponseFlux = chatResponse.flatMap((response) -> {
                if (prompt.getOptions() instanceof ToolCallingChatOptions &&
                        ToolCallingChatOptions.isInternalToolExecutionEnabled(prompt.getOptions()) &&
                        response.hasToolCalls()) {
                    logger.debug("Executing tool calls in stream for response: {}", response);
                    try {
                        ToolExecutionResult toolExecutionResult = this.toolCallingManager.executeToolCalls(prompt, response);
                        logger.debug("Tool execution result in stream: returnDirect={}, conversationHistory.size={}",
                                toolExecutionResult.returnDirect(),
                                toolExecutionResult.conversationHistory().size());

                        if (toolExecutionResult.returnDirect()) {
                            return Flux.just(ChatResponse.builder().from(response).generations(ToolExecutionResult.buildGenerations(toolExecutionResult)).build());
                        } else {
                            // 防止无限递归，最多递归3次
                            if (previousChatResponse != null && getRecursionDepth(previousChatResponse) >= 3) {
                                logger.warn("Tool execution recursion depth limit reached in stream, returning current response");
                                return Flux.just(response);
                            }
                            return this.internalStream(new Prompt(toolExecutionResult.conversationHistory(), prompt.getOptions()), response);
                        }
                    } catch (Exception e) {
                        logger.error("Error executing tool calls in stream", e);
                        return Flux.just(response);
                    }
                } else {
                    return Flux.just(response);
                }
            }).doOnError(observation::error).doFinally((s) -> observation.stop()).contextWrite((ctx) -> ctx.put("micrometer.observation", observation));
            MessageAggregator var10 = new MessageAggregator();
            Objects.requireNonNull(observationContext);
            return var10.aggregate(chatResponseFlux, observationContext::setResponse);
        });
    }
    private int getRecursionDepth(ChatResponse response) {
        int depth = 0;
        ChatResponse current = response;
        while (current != null && current.getMetadata() != null && current.getMetadata().get("previous_response") != null) {
            depth++;
            current = (ChatResponse) current.getMetadata().get("previous_response");
        }
        return depth;
    }
    Prompt buildRequestPrompt(Prompt prompt) {
        OllamaOptions runtimeOptions = null;
        if (prompt.getOptions() != null) {
            ChatOptions var4 = prompt.getOptions();
            if (var4 instanceof ToolCallingChatOptions) {
                ToolCallingChatOptions toolCallingChatOptions = (ToolCallingChatOptions)var4;
                runtimeOptions = (OllamaOptions)ModelOptionsUtils.copyToTarget(toolCallingChatOptions, ToolCallingChatOptions.class, OllamaOptions.class);
            } else {
                runtimeOptions = (OllamaOptions)ModelOptionsUtils.copyToTarget(prompt.getOptions(), ChatOptions.class, OllamaOptions.class);
            }
        }

        OllamaOptions requestOptions = (OllamaOptions)ModelOptionsUtils.merge(runtimeOptions, this.defaultOptions, OllamaOptions.class);
        if (runtimeOptions != null) {
            requestOptions.setInternalToolExecutionEnabled((Boolean)ModelOptionsUtils.mergeOption(runtimeOptions.getInternalToolExecutionEnabled(), this.defaultOptions.getInternalToolExecutionEnabled()));
            requestOptions.setToolNames(ToolCallingChatOptions.mergeToolNames(runtimeOptions.getToolNames(), this.defaultOptions.getToolNames()));
            requestOptions.setToolCallbacks(ToolCallingChatOptions.mergeToolCallbacks(runtimeOptions.getToolCallbacks(), this.defaultOptions.getToolCallbacks()));
            requestOptions.setToolContext(ToolCallingChatOptions.mergeToolContext(runtimeOptions.getToolContext(), this.defaultOptions.getToolContext()));
        } else {
            requestOptions.setInternalToolExecutionEnabled(this.defaultOptions.getInternalToolExecutionEnabled());
            requestOptions.setToolNames(this.defaultOptions.getToolNames());
            requestOptions.setToolCallbacks(this.defaultOptions.getToolCallbacks());
            requestOptions.setToolContext(this.defaultOptions.getToolContext());
        }

        if (!StringUtils.hasText(requestOptions.getModel())) {
            throw new IllegalArgumentException("model cannot be null or empty");
        } else {
            ToolCallingChatOptions.validateToolCallbacks(requestOptions.getToolCallbacks());
            return new Prompt(prompt.getInstructions(), requestOptions);
        }
    }

    OllamaApi.ChatRequest ollamaChatRequest(Prompt prompt, boolean stream) {
        List<OllamaApi.Message> ollamaMessages = prompt.getInstructions().stream().map((message) -> {
            if (message instanceof UserMessage userMessage) {
                OllamaApi.Message.Builder messageBuilder = OllamaApi.Message.builder(OllamaApi.Message.Role.USER).content(message.getText());
                if (!CollectionUtils.isEmpty(userMessage.getMedia())) {
                    messageBuilder.images(userMessage.getMedia().stream().map((media) -> this.fromMediaData(media.getData())).toList());
                }

                return List.of(messageBuilder.build());
            } else if (message instanceof SystemMessage systemMessage) {
                return List.of(OllamaApi.Message.builder(OllamaApi.Message.Role.SYSTEM).content(systemMessage.getText()).build());
            } else if (message instanceof AssistantMessage assistantMessage) {
                List<OllamaApi.Message.ToolCall> toolCalls = null;
                if (!CollectionUtils.isEmpty(assistantMessage.getToolCalls())) {
                    toolCalls = assistantMessage.getToolCalls().stream().map((toolCall) -> {
                        OllamaApi.Message.ToolCallFunction function = new OllamaApi.Message.ToolCallFunction(toolCall.name(), (Map)JsonParser.fromJson(toolCall.arguments(), new TypeReference<Map<String, Object>>() {
                        }));
                        return new OllamaApi.Message.ToolCall(function);
                    }).toList();
                }

                return List.of(OllamaApi.Message.builder(OllamaApi.Message.Role.ASSISTANT).content(assistantMessage.getText()).toolCalls(toolCalls).build());
            } else if (message instanceof ToolResponseMessage toolMessage) {
                return toolMessage.getResponses().stream().map((tr) -> OllamaApi.Message.builder(OllamaApi.Message.Role.TOOL).content(tr.responseData()).build()).toList();
            } else {
                throw new IllegalArgumentException("Unsupported message type: " + String.valueOf(message.getMessageType()));
            }
        }).flatMap(Collection::stream).toList();
        OllamaOptions requestOptions = (OllamaOptions)prompt.getOptions();
        OllamaApi.ChatRequest.Builder requestBuilder = OllamaApi.ChatRequest.builder(requestOptions.getModel()).stream(stream).messages(ollamaMessages).options(requestOptions);
        if (requestOptions.getFormat() != null) {
            requestBuilder.format(requestOptions.getFormat());
        }

        if (requestOptions.getKeepAlive() != null) {
            requestBuilder.keepAlive(requestOptions.getKeepAlive());
        }

        List<ToolDefinition> toolDefinitions = this.toolCallingManager.resolveToolDefinitions(requestOptions);
        if (!CollectionUtils.isEmpty(toolDefinitions)) {
            requestBuilder.tools(this.getTools(toolDefinitions));
        }

        return requestBuilder.build();
    }

    private String fromMediaData(Object mediaData) {
        if (mediaData instanceof byte[] bytes) {
            return Base64.getEncoder().encodeToString(bytes);
        } else if (mediaData instanceof String text) {
            return text;
        } else {
            throw new IllegalArgumentException("Unsupported media data type: " + mediaData.getClass().getSimpleName());
        }
    }

    private List<OllamaApi.ChatRequest.Tool> getTools(List<ToolDefinition> toolDefinitions) {
        return toolDefinitions.stream().map((toolDefinition) -> {
            OllamaApi.ChatRequest.Tool.Function tool = new OllamaApi.ChatRequest.Tool.Function(toolDefinition.name(), toolDefinition.description(), toolDefinition.inputSchema());
            return new OllamaApi.ChatRequest.Tool(tool);
        }).toList();
    }

    public ChatOptions getDefaultOptions() {
        return OllamaOptions.fromOptions(this.defaultOptions);
    }

    private void initializeModel(String model, PullModelStrategy pullModelStrategy) {
        if (pullModelStrategy != null && !PullModelStrategy.NEVER.equals(pullModelStrategy)) {
            this.modelManager.pullModel(model, pullModelStrategy);
        }

    }

    public void setObservationConvention(ChatModelObservationConvention observationConvention) {
        Assert.notNull(observationConvention, "observationConvention cannot be null");
        this.observationConvention = observationConvention;
    }

    public static final class Builder {
        private OllamaApi ollamaApi;
        private OllamaOptions defaultOptions;
        private ToolCallingManager toolCallingManager;
        private ToolExecutionEligibilityPredicate toolExecutionEligibilityPredicate;
        private ObservationRegistry observationRegistry;
        private ModelManagementOptions modelManagementOptions;

        private Builder() {
            this.defaultOptions = OllamaOptions.builder().model(OllamaModel.MISTRAL.id()).build();
            this.toolExecutionEligibilityPredicate = new DefaultToolExecutionEligibilityPredicate();
            this.observationRegistry = ObservationRegistry.NOOP;
            this.modelManagementOptions = ModelManagementOptions.defaults();
        }

        public Builder ollamaApi(OllamaApi ollamaApi) {
            this.ollamaApi = ollamaApi;
            return this;
        }

        public Builder defaultOptions(OllamaOptions defaultOptions) {
            this.defaultOptions = defaultOptions;
            return this;
        }

        public Builder toolCallingManager(ToolCallingManager toolCallingManager) {
            this.toolCallingManager = toolCallingManager;
            return this;
        }

        public Builder toolExecutionEligibilityPredicate(ToolExecutionEligibilityPredicate toolExecutionEligibilityPredicate) {
            this.toolExecutionEligibilityPredicate = toolExecutionEligibilityPredicate;
            return this;
        }

        public Builder observationRegistry(ObservationRegistry observationRegistry) {
            this.observationRegistry = observationRegistry;
            return this;
        }

        public Builder modelManagementOptions(ModelManagementOptions modelManagementOptions) {
            this.modelManagementOptions = modelManagementOptions;
            return this;
        }

        public OllamaAlibabaChatModel build() {
            return this.toolCallingManager != null ? new OllamaAlibabaChatModel(this.ollamaApi, this.defaultOptions, this.toolCallingManager, this.observationRegistry, this.modelManagementOptions, this.toolExecutionEligibilityPredicate) : new OllamaAlibabaChatModel(this.ollamaApi, this.defaultOptions, OllamaAlibabaChatModel.DEFAULT_TOOL_CALLING_MANAGER, this.observationRegistry, this.modelManagementOptions, this.toolExecutionEligibilityPredicate);
        }
    }
}
