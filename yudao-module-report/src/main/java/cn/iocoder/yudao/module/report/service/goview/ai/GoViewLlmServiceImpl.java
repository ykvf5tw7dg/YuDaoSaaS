package cn.iocoder.yudao.module.report.service.goview.ai;

import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewLlmSaveReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo.GoViewLlmModelsReqVO;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.report.config.DatasourceSecurityConfig;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import cn.iocoder.yudao.module.report.convert.goview.ai.GoViewLlmConvert;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.ai.GoViewLlmDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.ai.GoViewLlmMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.GO_VIEW_LLM_NOT_EXISTS;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 大模型配置 Service 实现类
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewLlmServiceImpl implements GoViewLlmService {

    @Resource
    private GoViewLlmMapper goViewLlmMapper;

    @Override
    public Long createLlm(GoViewLlmSaveReqVO reqVO) {
        if (Boolean.TRUE.equals(reqVO.getIsDefault())) clearDefault(null);
        GoViewLlmDO llm = GoViewLlmConvert.INSTANCE.convert(reqVO);
        goViewLlmMapper.insert(llm);
        return llm.getId();
    }

    @Override
    public void updateLlm(GoViewLlmSaveReqVO reqVO) {
        GoViewLlmDO old = validateLlmExists(reqVO.getId());
        if (Boolean.TRUE.equals(reqVO.getIsDefault())) clearDefault(reqVO.getId());
        GoViewLlmDO updateObj = GoViewLlmConvert.INSTANCE.convert(reqVO);
        if (reqVO.getApiKey() == null || reqVO.getApiKey().isBlank()) {
            updateObj.setApiKey(old.getApiKey());
        }
        if (reqVO.getSecretKey() == null || reqVO.getSecretKey().isBlank()) {
            updateObj.setSecretKey(old.getSecretKey());
        }
        goViewLlmMapper.updateById(updateObj);
    }

    @Override
    public void deleteLlm(Long id) {
        validateLlmExists(id);
        goViewLlmMapper.deleteById(id);
    }

    @Override
    public GoViewLlmDO getLlm(Long id) {
        return goViewLlmMapper.selectById(id);
    }

    @Override
    public List<GoViewLlmDO> getLlmList() {
        return goViewLlmMapper.selectList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<String> getRemoteModels(GoViewLlmModelsReqVO reqVO) {
        try {
            GoViewLlmDO saved = reqVO.getId() == null ? null : validateLlmExists(reqVO.getId());
            String apiKey = reqVO.getApiKey();
            if ((apiKey == null || apiKey.isBlank()) && saved != null) apiKey = saved.getApiKey();
            String baseUrl = reqVO.getBaseUrl().replaceAll("/$", "");
            String type = reqVO.getModelType().toLowerCase();
            URI uri;
            if ("ollama".equals(type)) {
                uri = URI.create(baseUrl.endsWith("/api/tags") ? baseUrl : baseUrl + "/api/tags");
            } else if ("huggingface".equals(type)) {
                uri = URI.create("https://huggingface.co/api/models?limit=100&sort=downloads&direction=-1");
            } else {
                uri = URI.create(baseUrl.endsWith("/models") ? baseUrl : baseUrl + "/models");
            }
            validateModelUri(uri, type);
            HttpRequest.Builder builder = HttpRequest.newBuilder(uri).timeout(Duration.ofSeconds(30)).GET()
                    .header("Accept", "application/json");
            if (apiKey != null && !apiKey.isBlank()) {
                if ("anthropic".equals(type)) {
                    builder.header("x-api-key", apiKey).header("anthropic-version", "2023-06-01");
                } else {
                    builder.header("Authorization", "Bearer " + apiKey);
                }
            }
            HttpResponse<String> response = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build()
                    .send(builder.build(), HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new IllegalStateException("模型厂家返回 HTTP " + response.statusCode());
            }
            Object rows;
            if ("huggingface".equals(type)) {
                rows = JsonUtils.parseArray(response.body(), Map.class);
            } else {
                Map<String, Object> root = JsonUtils.parseObject(response.body(), Map.class);
                rows = "ollama".equals(type) ? root.get("models") : root.get("data");
            }
            List<String> result = new ArrayList<>();
            if (rows instanceof List<?>) {
                for (Object row : (List<?>) rows) {
                    if (!(row instanceof Map<?, ?>)) continue;
                    Map<String, Object> model = (Map<String, Object>) row;
                    Object name = model.get("ollama".equals(type) ? "name" : "huggingface".equals(type) ? "modelId" : "id");
                    if (name != null && !String.valueOf(name).isBlank()) result.add(String.valueOf(name));
                }
            }
            return result.stream().distinct().sorted().toList();
        } catch (Exception ex) {
            log.error("拉取大模型列表失败, modelType={}", reqVO.getModelType(), ex);
            throw new IllegalArgumentException("拉取模型失败：" + ex.getMessage(), ex);
        }
    }

    @Override
    public void disableAi() {
        clearDefault(null);
    }

    private void clearDefault(Long exceptId) {
        LambdaUpdateWrapper<GoViewLlmDO> wrapper = new LambdaUpdateWrapper<GoViewLlmDO>()
                .eq(GoViewLlmDO::getIsDefault, true)
                .set(GoViewLlmDO::getIsDefault, false);
        if (exceptId != null) wrapper.ne(GoViewLlmDO::getId, exceptId);
        goViewLlmMapper.update(null, wrapper);
    }

    private void validateModelUri(URI uri, String type) {
        String host = uri.getHost();
        boolean localOllama = "ollama".equals(type) && host != null
                && ("localhost".equalsIgnoreCase(host) || "127.0.0.1".equals(host) || "::1".equals(host));
        if (!localOllama) DatasourceSecurityConfig.validateRemoteUri(uri);
    }

    private GoViewLlmDO validateLlmExists(Long id) {
        GoViewLlmDO llm = goViewLlmMapper.selectById(id);
        if (llm == null) {
            throw exception(GO_VIEW_LLM_NOT_EXISTS);
        }
        return llm;
    }
}
