package cn.iocoder.yudao.module.report.service.goview.ai;

import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiGenerateScreenReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiGenerateComponentReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewAiDatasourceReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewAiSessionDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.ai.GoViewAiSessionMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.ai.GoViewLlmMapper;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewLlmDO;
import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.GoViewProjectCreateReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.project.vo.GoViewProjectUpdateReqVO;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.report.config.DatasourceSecurityConfig;
import cn.iocoder.yudao.module.report.service.goview.project.GoViewProjectService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.*;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_AI_GENERATE_FAILED;


/**
 * GoView AI 会话 Service 实现类
 */
@Service
@Validated
@Slf4j
public class GoViewAiSessionServiceImpl implements GoViewAiSessionService {

    @Resource
    private GoViewAiSessionMapper goViewAiSessionMapper;
    @Resource private GoViewLlmMapper goViewLlmMapper;
    @Resource private GoViewProjectService goViewProjectService;

    @Override
    public GoViewAiSessionDO generateScreen(GoViewAiGenerateScreenReqVO reqVO) {
        GoViewAiSessionDO session = GoViewAiSessionDO.builder()
                .workspaceId(reqVO.getWorkspaceId())
                .prompt(reqVO.getPrompt())
                .title(reqVO.getPrompt())
                .status(0)
                .build();
        goViewAiSessionMapper.insert(session);
        try {
            GoViewLlmDO llm = requireActiveLlm();
            String content = requestScreenJson(llm, reqVO);
            // 在落库前确认模型返回的是合法 JSON，防止编辑器打开时损坏。
            if (JsonUtils.parseObject(content, Map.class) == null) throw new IllegalStateException("模型未返回合法 GoView JSON");
            GoViewProjectCreateReqVO createReqVO = new GoViewProjectCreateReqVO();
            createReqVO.setName(shortTitle(reqVO.getPrompt())); createReqVO.setWorkspaceId(reqVO.getWorkspaceId());
            createReqVO.setFolderId(reqVO.getFolderId()); createReqVO.setWidth(defaultInt(reqVO.getWidth(), 1920)); createReqVO.setHeight(defaultInt(reqVO.getHeight(), 1080));
            Long projectId = goViewProjectService.createProject(createReqVO);
            GoViewProjectUpdateReqVO updateReqVO = new GoViewProjectUpdateReqVO();
            updateReqVO.setId(projectId); updateReqVO.setName(createReqVO.getName()); updateReqVO.setStatus(CommonStatusEnum.DISABLE.getStatus()); updateReqVO.setContent(content);
            goViewProjectService.updateProject(updateReqVO);
            session.setProjectId(projectId); session.setResultContent(content); session.setStatus(1);
            goViewAiSessionMapper.updateById(session);
            return session;
        } catch (Exception ex) {
            session.setStatus(2); session.setErrorMsg(ex.getMessage()); goViewAiSessionMapper.updateById(session);
            log.error("GoView AI 生成大屏失败, sessionId={}", session.getId(), ex);
            throw exception(GO_VIEW_AI_GENERATE_FAILED, friendlyAiError(ex));
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public String generateComponent(GoViewAiGenerateComponentReqVO reqVO) {
        try {
            GoViewLlmDO llm = requireActiveLlm();
            String system = "你是 GoView 单组件配置助手。只返回 JSON 对象，不要 Markdown。" +
                    "只能返回 title、option、styles 三个字段；保持原数据结构，不返回脚本，不修改组件 ID、坐标、请求和事件。";
            String user = "当前配置：" + reqVO.getCurrentConfig() + "\n定制需求：" + reqVO.getPrompt();
            String content = stripFence(requestLlmText(llm, system, user, 4000));
            Map<String, Object> config = JsonUtils.parseObject(content, Map.class);
            if (config == null || config.keySet().stream().anyMatch(key -> !Set.of("title", "option", "styles").contains(key))) {
                throw new IllegalStateException("模型返回的组件配置不合法");
            }
            return content;
        } catch (Exception ex) {
            log.error("GoView AI 生成组件配置失败", ex);
            throw exception(GO_VIEW_AI_GENERATE_FAILED, friendlyAiError(ex));
        }
    }

    @Override
    public String processDatasource(GoViewAiDatasourceReqVO reqVO) {
        try {
            GoViewLlmDO llm = requireActiveLlm();
            if ("describe".equals(reqVO.getMode())) {
                String system = "你是数据库元数据专家。根据输入的一张表结构生成准确简短的中文说明。" +
                        "只返回 JSON：{\"tableName\":\"\",\"comment\":\"\",\"fields\":[{\"name\":\"\",\"remark\":\"\"}]}，不要 Markdown，不虚构字段。";
                return stripFence(requestLlmText(llm, system, reqVO.getSchemaJson(), 3000));
            }
            if ("analyze".equals(reqVO.getMode())) {
                String system = "你是数据库架构分析助手。基于用户提供的真实表结构回答问题，指出表、字段和关系依据；不得虚构不存在的结构。";
                String user = "数据库结构：" + reqVO.getSchemaJson() + "\n问题：" + Objects.toString(reqVO.getPrompt(), "请概括数据库结构");
                return requestLlmText(llm, system, user, 5000);
            }
            throw new IllegalArgumentException("不支持的 AI 操作类型");
        } catch (Exception ex) {
            log.error("GoView AI 数据源处理失败, mode={}", reqVO.getMode(), ex);
            throw exception(GO_VIEW_AI_GENERATE_FAILED, friendlyAiError(ex));
        }
    }

    @SuppressWarnings("unchecked")
    private String requestScreenJson(GoViewLlmDO llm, GoViewAiGenerateScreenReqVO reqVO) throws Exception {
        String system = "你是 GoView 数据大屏设计器。只返回一个紧凑 JSON 对象，不要 Markdown、注释或额外说明。对象必须包含 detail 和 component；" +
                "detail 至少包含 width、height、backgroundColor；component 是 4 到 8 个 GoView 组件的数组。布局清晰，组件数据使用静态 ECharts dataset，不能返回脚本。";
        String user = "需求：" + reqVO.getPrompt() + "；行业：" + Objects.toString(reqVO.getIndustry(), "通用") +
                "；主题：" + Objects.toString(reqVO.getTheme(), "dark-blue") + "；尺寸：" + defaultInt(reqVO.getWidth(), 1920) + "x" + defaultInt(reqVO.getHeight(), 1080);
        return stripFence(requestLlmText(llm, system, user, 8000));
    }

    private GoViewLlmDO requireActiveLlm() {
        GoViewLlmDO llm = goViewLlmMapper.selectOne(new LambdaQueryWrapper<GoViewLlmDO>()
                .eq(GoViewLlmDO::getIsDefault, true).last("LIMIT 1"));
        if (llm == null) throw new IllegalStateException("AI 功能未启用，请先选择并保存默认模型");
        return llm;
    }

    @SuppressWarnings("unchecked")
    private String requestLlmText(GoViewLlmDO llm, String system, String user, int fallbackTokens) throws Exception {
        String type = Objects.toString(llm.getModelType(), "openai").toLowerCase();
        String baseUrl = llm.getBaseUrl().replaceAll("/$", "");
        Map<String, Object> body = new LinkedHashMap<>();
        URI uri;
        HttpRequest.Builder builder;
        if ("ollama".equals(type)) {
            uri = URI.create(baseUrl.endsWith("/api/chat") ? baseUrl : baseUrl + (baseUrl.endsWith("/api") ? "/chat" : "/api/chat"));
            body.put("model", llm.getModelName());
            body.put("stream", false);
            body.put("messages", List.of(Map.of("role", "system", "content", system), Map.of("role", "user", "content", user)));
            builder = HttpRequest.newBuilder(uri).header("Content-Type", "application/json");
        } else if ("anthropic".equals(type)) {
            uri = URI.create(baseUrl.endsWith("/messages") ? baseUrl : baseUrl + "/messages");
            body.put("model", llm.getModelName()); body.put("system", system);
            body.put("messages", List.of(Map.of("role", "user", "content", user)));
            body.put("max_tokens", resolveMaxTokens(llm.getMaxTokens(), fallbackTokens));
            body.put("temperature", llm.getTemperature() == null ? 0.3 : llm.getTemperature());
            builder = HttpRequest.newBuilder(uri).header("Content-Type", "application/json")
                    .header("x-api-key", Objects.toString(llm.getApiKey(), ""))
                    .header("anthropic-version", "2023-06-01");
        } else {
            uri = URI.create(baseUrl.endsWith("/chat/completions") ? baseUrl : baseUrl + "/chat/completions");
            body.put("model", llm.getModelName());
            body.put("messages", List.of(Map.of("role", "system", "content", system), Map.of("role", "user", "content", user)));
            body.put("temperature", llm.getTemperature() == null ? 0.3 : llm.getTemperature());
            body.put("max_tokens", resolveMaxTokens(llm.getMaxTokens(), fallbackTokens));
            builder = HttpRequest.newBuilder(uri).header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + Objects.toString(llm.getApiKey(), ""));
        }
        String host = uri.getHost();
        boolean localOllama = "ollama".equals(type) && host != null
                && ("localhost".equalsIgnoreCase(host) || "127.0.0.1".equals(host) || "::1".equals(host));
        if (!localOllama) DatasourceSecurityConfig.validateRemoteUri(uri);
        HttpRequest request = builder.timeout(Duration.ofSeconds(90))
                .POST(HttpRequest.BodyPublishers.ofString(JsonUtils.toJsonString(body))).build();
        HttpResponse<String> response = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15)).build()
                .send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) throw new IllegalStateException("模型接口返回 HTTP " + response.statusCode());
        Map<String, Object> result = JsonUtils.parseObject(response.body(), Map.class);
        if ("ollama".equals(type)) {
            if ("length".equals(String.valueOf(result.get("done_reason")))) throw new IllegalStateException("模型输出达到 Token 上限并被截断");
            return String.valueOf(((Map<String, Object>) result.get("message")).get("content"));
        }
        if ("anthropic".equals(type)) {
            if ("max_tokens".equals(String.valueOf(result.get("stop_reason")))) throw new IllegalStateException("模型输出达到 Token 上限并被截断");
            List<Map<String, Object>> content = (List<Map<String, Object>>) result.get("content");
            if (content == null || content.isEmpty()) throw new IllegalStateException("模型接口未返回 content");
            return String.valueOf(content.get(0).get("text"));
        }
        List<Map<String, Object>> choices = (List<Map<String, Object>>) result.get("choices");
        if (choices == null || choices.isEmpty()) throw new IllegalStateException("模型接口未返回 choices");
        if ("length".equals(String.valueOf(choices.get(0).get("finish_reason")))) throw new IllegalStateException("模型输出达到 Token 上限并被截断");
        Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
        return String.valueOf(message.get("content"));
    }

    private String stripFence(String value) {
        String result = value.trim();
        if (result.startsWith("```")) result = result.replaceFirst("^```(?:json)?\\s*", "").replaceFirst("\\s*```$", "");
        return result.trim();
    }

    private int defaultInt(Integer value, int fallback) { return value == null ? fallback : value; }
    static int resolveMaxTokens(Integer configured, int required) {
        return Math.max(configured == null ? required : configured, required);
    }
    static String friendlyAiError(Throwable error) {
        String message = Objects.toString(error == null ? null : error.getMessage(), "未知错误");
        if (message.contains("Unexpected end-of-input") || message.contains("Token 上限") || message.contains("合法 GoView JSON")) {
            return "模型返回的 JSON 不完整，请重试或选择支持更长输出的模型";
        }
        return message.length() > 180 ? message.substring(0, 180) : message;
    }
    private String shortTitle(String prompt) { return prompt.length() > 40 ? prompt.substring(0, 40) : prompt; }
}
