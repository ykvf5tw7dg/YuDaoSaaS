package cn.iocoder.yudao.module.report.service.goview.flow;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.report.controller.admin.goview.data.vo.GoViewDataRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowExecuteReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowExecutionRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo.GoViewFlowNodeLogRespVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.record.vo.GoViewRecordExecuteReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushSendReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.flow.GoViewFlowDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.flow.GoViewFlowExecutionDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.flow.GoViewFlowNodeLogDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.flow.GoViewFlowExecutionMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.flow.GoViewFlowNodeLogMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.ai.GoViewLlmMapper;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewLlmDO;
import cn.iocoder.yudao.module.report.service.goview.data.GoViewDataService;
import cn.iocoder.yudao.module.report.service.goview.pushchannel.GoViewPushRuntimeService;
import cn.iocoder.yudao.module.report.service.goview.record.GoViewRecordService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.time.LocalDateTime;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import cn.iocoder.yudao.module.report.config.DatasourceSecurityConfig;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.*;

@Service
@Validated
@Slf4j
public class GoViewFlowExecutionServiceImpl implements GoViewFlowExecutionService {

    private static final Pattern VARIABLE = Pattern.compile("\\{\\{\\s*([\\w.-]+)\\s*}}");
    private static final int MAX_NODE_STEPS = 100;

    @Resource private GoViewFlowService flowService;
    @Resource(name = "goViewRecordServiceImpl") private GoViewRecordService recordService;
    @Resource private GoViewDataService dataService;
    @Resource private GoViewPushRuntimeService pushRuntimeService;
    @Resource private GoViewFlowExecutionMapper executionMapper;
    @Resource private GoViewFlowNodeLogMapper nodeLogMapper;
    @Resource private GoViewLlmMapper llmMapper;

    @Override
    @SuppressWarnings("unchecked")
    public GoViewFlowExecutionRespVO execute(GoViewFlowExecuteReqVO reqVO) {
        GoViewFlowDO flow = flowService.getFlow(reqVO.getFlowId());
        if (flow == null) throw exception(GO_VIEW_FLOW_NOT_EXISTS);
        if (Objects.equals(flow.getStatus(), 0)) throw exception(GO_VIEW_FLOW_CONFIG_INVALID, "流程已停用");
        Map<String, Object> definition = parseMap(flow.getContent(), "流程内容不是合法 JSON");
        List<Map<String, Object>> nodes = (List<Map<String, Object>>) definition.get("nodes");
        List<Map<String, Object>> edges = (List<Map<String, Object>>) definition.getOrDefault("edges", Collections.emptyList());
        if (nodes == null || nodes.isEmpty()) throw exception(GO_VIEW_FLOW_CONFIG_INVALID, "至少需要一个节点");

        Map<String, Object> input = reqVO.getInput() == null ? new LinkedHashMap<>() : new LinkedHashMap<>(reqVO.getInput());
        GoViewFlowExecutionDO execution = GoViewFlowExecutionDO.builder()
                .flowId(flow.getId()).triggerType(StrUtil.blankToDefault(reqVO.getTriggerType(), "manual"))
                .inputData(JsonUtils.toJsonString(input)).status(0).startedAt(LocalDateTime.now()).build();
        executionMapper.insert(execution);

        Map<String, Map<String, Object>> nodeIndex = new LinkedHashMap<>();
        nodes.forEach(node -> nodeIndex.put(String.valueOf(node.get("id")), node));
        Map<String, Object> context = new LinkedHashMap<>();
        context.put("input", input);
        context.put("nodes", new LinkedHashMap<String, Object>());
        Map<String, Object> current = nodes.stream().filter(n -> "start".equals(n.get("type"))).findFirst().orElse(nodes.get(0));
        Object lastOutput = input;
        try {
            for (int step = 0; current != null && step < MAX_NODE_STEPS; step++) {
                String nodeId = String.valueOf(current.get("id"));
                execution.setCurrentNodeId(nodeId);
                executionMapper.updateById(execution);
                lastOutput = executeNode(execution.getId(), current, context, lastOutput);
                ((Map<String, Object>) context.get("nodes")).put(nodeId, lastOutput);
                context.put("previous", lastOutput);
                if ("end".equals(current.get("type"))) break;
                current = nextNode(current, lastOutput, edges, nodeIndex);
            }
            if (current != null && !"end".equals(current.get("type"))) {
                throw exception(GO_VIEW_FLOW_CONFIG_INVALID, "节点数量超过限制或存在循环");
            }
            execution.setStatus(1);
            execution.setOutputData(JsonUtils.toJsonString(lastOutput));
            execution.setFinishedAt(LocalDateTime.now());
            executionMapper.updateById(execution);
            return toExecutionResp(execution);
        } catch (Exception ex) {
            execution.setStatus(2);
            execution.setErrorMessage(StrUtil.maxLength(ex.getMessage(), 2000));
            execution.setFinishedAt(LocalDateTime.now());
            executionMapper.updateById(execution);
            log.error("GoView 工作流执行失败, flowId={}, executionId={}", flow.getId(), execution.getId(), ex);
            if (ex instanceof cn.iocoder.yudao.framework.common.exception.ServiceException serviceException) throw serviceException;
            throw exception(GO_VIEW_FLOW_EXECUTE_FAILED, ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private Object executeNode(Long executionId, Map<String, Object> node, Map<String, Object> context, Object previous) {
        String nodeId = String.valueOf(node.get("id"));
        String type = String.valueOf(node.getOrDefault("type", ""));
        String name = String.valueOf(node.getOrDefault("name", type));
        Map<String, Object> config = node.get("config") instanceof Map ? (Map<String, Object>) node.get("config") : new LinkedHashMap<>();
        LocalDateTime startedAt = LocalDateTime.now();
        GoViewFlowNodeLogDO nodeLog = GoViewFlowNodeLogDO.builder().executionId(executionId).nodeId(nodeId)
                .nodeType(type).nodeName(name).inputData(JsonUtils.toJsonString(previous)).status(0).startedAt(startedAt).build();
        nodeLogMapper.insert(nodeLog);
        try {
            Object result = switch (type) {
                case "start" -> context.get("input");
                case "end" -> config.containsKey("output") ? resolveValue(config.get("output"), context) : previous;
                case "static" -> resolveValue(config.get("data"), context);
                case "merge" -> new LinkedHashMap<>(context);
                case "dataset" -> executeDataset(config, context);
                case "sql", "db" -> executeSql(config, context);
                case "condition" -> executeCondition(config, context);
                case "notice" -> executeNotice(config, context, previous);
                case "http" -> executeHttp(config, context);
                case "llm" -> executeLlm(config, context);
                default -> throw exception(GO_VIEW_FLOW_CONFIG_INVALID, "不支持的节点类型：" + type);
            };
            finishNodeLog(nodeLog, 1, result, null, startedAt);
            return result;
        } catch (Exception ex) {
            finishNodeLog(nodeLog, 2, null, ex.getMessage(), startedAt);
            throw ex;
        }
    }

    private Object executeDataset(Map<String, Object> config, Map<String, Object> context) {
        Long recordId = toLong(resolveValue(config.get("recordId"), context));
        if (recordId == null) throw exception(GO_VIEW_FLOW_CONFIG_INVALID, "数据集节点缺少 recordId");
        GoViewRecordExecuteReqVO reqVO = new GoViewRecordExecuteReqVO();
        reqVO.setId(recordId);
        reqVO.setVariables(context);
        reqVO.setMaxRows(toInteger(config.get("maxRows"), 1000));
        return recordService.executeRecord(reqVO);
    }

    private GoViewDataRespVO executeSql(Map<String, Object> config, Map<String, Object> context) {
        String sql = String.valueOf(resolveValue(config.get("sql"), context));
        Long datasourceId = toLong(resolveValue(config.get("datasourceId"), context));
        return dataService.getDataBySQL(datasourceId, sql, toInteger(config.get("maxRows"), 1000));
    }

    private boolean executeCondition(Map<String, Object> config, Map<String, Object> context) {
        Object left = resolveValue(config.get("left"), context);
        Object right = resolveValue(config.get("right"), context);
        return switch (String.valueOf(config.getOrDefault("operator", "equals"))) {
            case "notEquals" -> !Objects.equals(String.valueOf(left), String.valueOf(right));
            case "contains" -> String.valueOf(left).contains(String.valueOf(right));
            case "notEmpty" -> left != null && StrUtil.isNotBlank(String.valueOf(left));
            case "gt" -> toDouble(left) > toDouble(right);
            case "gte" -> toDouble(left) >= toDouble(right);
            case "lt" -> toDouble(left) < toDouble(right);
            case "lte" -> toDouble(left) <= toDouble(right);
            default -> Objects.equals(String.valueOf(left), String.valueOf(right));
        };
    }

    private Object executeNotice(Map<String, Object> config, Map<String, Object> context, Object previous) {
        GoViewPushSendReqVO reqVO = new GoViewPushSendReqVO();
        reqVO.setChannelId(toLong(resolveValue(config.get("channelId"), context)));
        reqVO.setTemplateId(toLong(resolveValue(config.get("templateId"), context)));
        reqVO.setTitle(String.valueOf(resolveValue(config.getOrDefault("title", "GoView 工作流通知"), context)));
        reqVO.setContent(String.valueOf(resolveValue(config.getOrDefault("content", "{{previous}}"), context)));
        reqVO.setVariables(context);
        pushRuntimeService.send(reqVO);
        return previous;
    }

    @SuppressWarnings("unchecked")
    private Object executeHttp(Map<String, Object> config, Map<String, Object> context) {
        try {
            URI uri = URI.create(String.valueOf(resolveValue(config.get("url"), context)));
            DatasourceSecurityConfig.validateRemoteUri(uri);
            String method = String.valueOf(config.getOrDefault("method", "GET")).toUpperCase(Locale.ROOT);
            Object body = resolveValue(config.get("body"), context);
            HttpRequest.Builder builder = HttpRequest.newBuilder(uri).timeout(Duration.ofSeconds(30));
            Object headerObject = resolveValue(config.get("headers"), context);
            if (headerObject instanceof Map<?, ?> headers) headers.forEach((key, value) -> builder.header(String.valueOf(key), String.valueOf(value)));
            if ("GET".equals(method)) builder.GET();
            else builder.method(method, HttpRequest.BodyPublishers.ofString(body == null ? "" : body instanceof String ? (String) body : JsonUtils.toJsonString(body)));
            HttpResponse<String> response = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build().send(builder.build(), HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() < 200 || response.statusCode() >= 300) throw new IllegalStateException("HTTP 节点返回 " + response.statusCode());
            try { return JsonUtils.parseObject(response.body(), Object.class); } catch (Exception ignore) { return response.body(); }
        } catch (Exception ex) {
            throw exception(GO_VIEW_FLOW_EXECUTE_FAILED, ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private Object executeLlm(Map<String, Object> config, Map<String, Object> context) {
        try {
            Long llmId = toLong(resolveValue(config.get("llmId"), context));
            GoViewLlmDO llm = llmId == null ? llmMapper.selectOne(new LambdaQueryWrapper<GoViewLlmDO>()
                    .orderByDesc(GoViewLlmDO::getIsDefault).last("LIMIT 1")) : llmMapper.selectById(llmId);
            if (llm == null) throw new IllegalStateException("未找到大模型配置");
            String baseUrl = llm.getBaseUrl().replaceAll("/$", "");
            URI uri = URI.create(baseUrl.endsWith("/chat/completions") ? baseUrl : baseUrl + "/chat/completions");
            DatasourceSecurityConfig.validateRemoteUri(uri);
            String prompt = String.valueOf(resolveValue(config.getOrDefault("prompt", "{{previous}}"), context));
            String system = String.valueOf(resolveValue(config.getOrDefault("system", "你是数据工作流助手。"), context));
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("model", llm.getModelName()); body.put("messages", List.of(Map.of("role", "system", "content", system), Map.of("role", "user", "content", prompt)));
            body.put("temperature", llm.getTemperature() == null ? 0.4 : llm.getTemperature()); body.put("max_tokens", llm.getMaxTokens() == null ? 4000 : llm.getMaxTokens());
            HttpRequest request = HttpRequest.newBuilder(uri).timeout(Duration.ofSeconds(90)).header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + llm.getApiKey()).POST(HttpRequest.BodyPublishers.ofString(JsonUtils.toJsonString(body))).build();
            HttpResponse<String> response = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15)).build().send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() < 200 || response.statusCode() >= 300) throw new IllegalStateException("大模型节点返回 HTTP " + response.statusCode());
            Map<String, Object> result = JsonUtils.parseObject(response.body(), Map.class);
            List<Map<String, Object>> choices = (List<Map<String, Object>>) result.get("choices");
            return ((Map<String, Object>) choices.get(0).get("message")).get("content");
        } catch (Exception ex) {
            throw exception(GO_VIEW_FLOW_EXECUTE_FAILED, ex.getMessage());
        }
    }

    private Map<String, Object> nextNode(Map<String, Object> current, Object output, List<Map<String, Object>> edges,
                                          Map<String, Map<String, Object>> nodeIndex) {
        String source = String.valueOf(current.get("id"));
        List<Map<String, Object>> outgoing = edges.stream().filter(e -> source.equals(String.valueOf(e.get("source")))).toList();
        if (outgoing.isEmpty()) return null;
        Map<String, Object> edge = outgoing.get(0);
        if ("condition".equals(current.get("type"))) {
            edge = outgoing.stream().filter(e -> Objects.equals(Boolean.valueOf(String.valueOf(e.get("condition"))), output))
                    .findFirst().orElse(outgoing.get(0));
        }
        return nodeIndex.get(String.valueOf(edge.get("target")));
    }

    private void finishNodeLog(GoViewFlowNodeLogDO nodeLog, int status, Object output, String error, LocalDateTime startedAt) {
        LocalDateTime finishedAt = LocalDateTime.now();
        nodeLog.setStatus(status);
        nodeLog.setOutputData(output == null ? null : JsonUtils.toJsonString(output));
        nodeLog.setErrorMessage(StrUtil.maxLength(error, 2000));
        nodeLog.setFinishedAt(finishedAt);
        nodeLog.setDurationMs(Duration.between(startedAt, finishedAt).toMillis());
        nodeLogMapper.updateById(nodeLog);
    }

    @SuppressWarnings("unchecked")
    private Object resolveValue(Object value, Map<String, Object> context) {
        if (value instanceof Map<?, ?> map) {
            Map<String, Object> resolved = new LinkedHashMap<>();
            map.forEach((key, item) -> resolved.put(String.valueOf(key), resolveValue(item, context)));
            return resolved;
        }
        if (value instanceof List<?> list) return list.stream().map(item -> resolveValue(item, context)).toList();
        if (!(value instanceof String text)) return value;
        Matcher exact = VARIABLE.matcher(text);
        if (exact.matches()) return readPath(context, exact.group(1));
        StringBuffer result = new StringBuffer();
        Matcher matcher = VARIABLE.matcher(text);
        while (matcher.find()) matcher.appendReplacement(result, Matcher.quoteReplacement(String.valueOf(readPath(context, matcher.group(1)))));
        matcher.appendTail(result);
        return result.toString();
    }

    @SuppressWarnings("unchecked")
    private Object readPath(Object root, String path) {
        Object value = root;
        for (String part : path.split("\\.")) {
            if (value instanceof Map<?, ?> map) value = map.get(part);
            else if (value instanceof GoViewDataRespVO data && "source".equals(part)) value = data.getSource();
            else return null;
        }
        return value;
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> parseMap(String json, String message) {
        try {
            Map<String, Object> result = JsonUtils.parseObject(json, Map.class);
            if (result == null) throw new IllegalArgumentException(message);
            return result;
        } catch (Exception ex) {
            throw exception(GO_VIEW_FLOW_CONFIG_INVALID, message);
        }
    }

    private Long toLong(Object value) {
        if (value == null || StrUtil.isBlank(String.valueOf(value))) return null;
        return Long.valueOf(String.valueOf(value));
    }

    private int toInteger(Object value, int defaultValue) {
        return value == null ? defaultValue : Integer.parseInt(String.valueOf(value));
    }

    private double toDouble(Object value) {
        return value == null ? 0D : Double.parseDouble(String.valueOf(value));
    }

    @Override
    public List<GoViewFlowExecutionRespVO> getExecutionList(Long flowId) {
        return executionMapper.selectList(GoViewFlowExecutionDO::getFlowId, flowId).stream()
                .sorted(Comparator.comparing(GoViewFlowExecutionDO::getId).reversed()).map(this::toExecutionResp).toList();
    }

    @Override
    public List<GoViewFlowNodeLogRespVO> getNodeLogList(Long executionId) {
        return nodeLogMapper.selectList(GoViewFlowNodeLogDO::getExecutionId, executionId).stream()
                .sorted(Comparator.comparing(GoViewFlowNodeLogDO::getId)).map(this::toNodeLogResp).toList();
    }

    @SuppressWarnings("unchecked")
    private GoViewFlowExecutionRespVO toExecutionResp(GoViewFlowExecutionDO data) {
        GoViewFlowExecutionRespVO response = new GoViewFlowExecutionRespVO();
        response.setId(data.getId()); response.setFlowId(data.getFlowId()); response.setTriggerType(data.getTriggerType());
        response.setInput(StrUtil.isBlank(data.getInputData()) ? null : JsonUtils.parseObject(data.getInputData(), Map.class));
        response.setOutput(StrUtil.isBlank(data.getOutputData()) ? null : JsonUtils.parseObject(data.getOutputData(), Object.class));
        response.setStatus(data.getStatus()); response.setCurrentNodeId(data.getCurrentNodeId()); response.setErrorMessage(data.getErrorMessage());
        response.setStartedAt(data.getStartedAt()); response.setFinishedAt(data.getFinishedAt());
        return response;
    }

    private GoViewFlowNodeLogRespVO toNodeLogResp(GoViewFlowNodeLogDO data) {
        GoViewFlowNodeLogRespVO response = new GoViewFlowNodeLogRespVO();
        response.setId(data.getId()); response.setExecutionId(data.getExecutionId()); response.setNodeId(data.getNodeId());
        response.setNodeType(data.getNodeType()); response.setNodeName(data.getNodeName());
        response.setInput(parseAny(data.getInputData())); response.setOutput(parseAny(data.getOutputData())); response.setStatus(data.getStatus());
        response.setErrorMessage(data.getErrorMessage()); response.setStartedAt(data.getStartedAt()); response.setFinishedAt(data.getFinishedAt());
        response.setDurationMs(data.getDurationMs());
        return response;
    }

    private Object parseAny(String value) {
        return StrUtil.isBlank(value) ? null : JsonUtils.parseObject(value, Object.class);
    }
}
