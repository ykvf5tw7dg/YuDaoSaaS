package cn.iocoder.yudao.module.report.service.goview.record;

import cn.iocoder.yudao.module.report.controller.admin.goview.record.vo.GoViewRecordSaveReqVO;
import cn.iocoder.yudao.module.report.service.goview.data.GoViewDataService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import cn.iocoder.yudao.module.report.controller.admin.goview.record.vo.GoViewRecordExecuteReqVO;
import cn.iocoder.yudao.module.report.controller.admin.goview.data.vo.GoViewDataRespVO;
import cn.iocoder.yudao.module.report.config.DatasourceSecurityConfig;
import cn.iocoder.yudao.module.report.convert.goview.record.GoViewRecordConvert;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.fill.GoViewFillDataDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.record.GoViewRecordDO;
import cn.iocoder.yudao.module.report.dal.mysql.goview.fill.GoViewFillDataMapper;
import cn.iocoder.yudao.module.report.dal.mysql.goview.record.GoViewRecordMapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.net.URI;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.*;
import lombok.extern.slf4j.Slf4j;


/**
 * GoView 数据集 Service 实现类
 *
 * 对标 avue-data blade_visual_record，提供数据集的全生命周期管理
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@Service
@Validated
@Slf4j
public class GoViewRecordServiceImpl implements GoViewRecordService {

    @Resource
    private GoViewRecordMapper goViewRecordMapper;

    @Resource
    private GoViewFillDataMapper fillDataMapper;

    @Resource
    private GoViewDataService goViewDataService;

    @Resource
    private RestTemplate restTemplate;

    @Override
    public Long createRecord(GoViewRecordSaveReqVO reqVO) {
        GoViewRecordDO record = GoViewRecordConvert.INSTANCE.convert(reqVO);
        goViewRecordMapper.insert(record);
        return record.getId();
    }

    @Override
    public void updateRecord(GoViewRecordSaveReqVO reqVO) {
        validateRecordExists(reqVO.getId());
        GoViewRecordDO updateObj = GoViewRecordConvert.INSTANCE.convert(reqVO);
        goViewRecordMapper.updateById(updateObj);
    }

    @Override
    public void deleteRecord(Long id) {
        validateRecordExists(id);
        goViewRecordMapper.deleteById(id);
    }

    @Override
    public GoViewRecordDO getRecord(Long id) {
        return goViewRecordMapper.selectById(id);
    }

    @Override
    public List<GoViewRecordDO> getRecordList(Long workspaceId) {
        return goViewRecordMapper.selectList(new LambdaQueryWrapper<GoViewRecordDO>()
                .eq(workspaceId != null, GoViewRecordDO::getWorkspaceId, workspaceId)
                .orderByDesc(GoViewRecordDO::getUpdateTime));
    }

    @Override
    public GoViewDataRespVO executeRecord(GoViewRecordExecuteReqVO reqVO) {
        GoViewRecordDO record = goViewRecordMapper.selectById(reqVO.getId());
        if (record == null) throw exception(GO_VIEW_RECORD_NOT_EXISTS);
        if (record.getStatus() != null && record.getStatus() == 0) {
            throw exception(GO_VIEW_RECORD_EXECUTE_FAILED, "数据集已停用");
        }
        try {
            return switch (record.getDataType() == null ? -1 : record.getDataType()) {
                case 0 -> executeStatic(record);
                case 1 -> executeApi(record, reqVO.getVariables());
                case 2 -> goViewDataService.getDataBySQL(record.getDatasourceId(), record.getDataData(), reqVO.getMaxRows());
                case 8 -> executeFill(record, reqVO.getMaxRows());
                default -> throw exception(GO_VIEW_RECORD_TYPE_NOT_SUPPORTED, record.getDataType());
            };
        } catch (cn.iocoder.yudao.framework.common.exception.ServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("执行数据集失败, id={}", record.getId(), e);
            throw exception(GO_VIEW_RECORD_EXECUTE_FAILED, e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private GoViewDataRespVO executeStatic(GoViewRecordDO record) {
        Object parsed = JsonUtils.parseObject(record.getDataData(), Object.class);
        List<Map<String, Object>> rows = new ArrayList<>();
        if (parsed instanceof List<?> list) {
            for (Object item : list) {
                if (item instanceof Map<?, ?> map) rows.add((Map<String, Object>) map);
            }
        } else if (parsed instanceof Map<?, ?> map) {
            Object source = map.get("source");
            if (source instanceof List<?> list) {
                for (Object item : list) if (item instanceof Map<?, ?> row) rows.add((Map<String, Object>) row);
            } else {
                rows.add((Map<String, Object>) map);
            }
        }
        return buildResponse(rows);
    }

    private GoViewDataRespVO executeFill(GoViewRecordDO record, Integer maxRows) {
        Long fillId = resolveConfigId(record, "fillId");
        if (fillId == null) throw exception(GO_VIEW_RECORD_EXECUTE_FAILED, "未配置 fillId");
        int limit = Math.max(1, Math.min(maxRows == null ? 1000 : maxRows, 10000));
        List<GoViewFillDataDO> dataList = fillDataMapper.selectList(Wrappers.<GoViewFillDataDO>lambdaQuery()
                .eq(GoViewFillDataDO::getFillId, fillId).eq(GoViewFillDataDO::getStatus, 1)
                .orderByDesc(GoViewFillDataDO::getId).last("LIMIT " + limit));
        List<Map<String, Object>> rows = new ArrayList<>();
        for (GoViewFillDataDO data : dataList) {
            Map<String, Object> row = JsonUtils.parseObject(data.getDataJson(), LinkedHashMap.class);
            if (row != null) rows.add(row);
        }
        return buildResponse(rows);
    }

    @SuppressWarnings("unchecked")
    private GoViewDataRespVO executeApi(GoViewRecordDO record, Map<String, Object> variables) {
        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(record.getUrl());
        Map<String, Object> query = JsonUtils.parseObject(record.getDataQuery(), Map.class);
        if (query != null) query.forEach((key, value) -> builder.queryParam(key, resolveVariable(value, variables)));
        URI uri = builder.build(true).toUri();
        DatasourceSecurityConfig.validateRemoteUri(uri);
        HttpHeaders headers = new HttpHeaders();
        Map<String, Object> headerValues = JsonUtils.parseObject(record.getDataHeader(), Map.class);
        if (headerValues != null) headerValues.forEach((key, value) -> headers.set(key, String.valueOf(resolveVariable(value, variables))));
        HttpMethod method;
        try { method = HttpMethod.valueOf(record.getDataMethod() == null ? "GET" : record.getDataMethod().toUpperCase()); }
        catch (Exception e) { method = HttpMethod.GET; }
        Object body = null;
        if (record.getDataData() != null && !record.getDataData().isBlank() && method != HttpMethod.GET) {
            try { body = JsonUtils.parseObject(record.getDataData(), Object.class); }
            catch (Exception ignored) { body = record.getDataData(); }
        }
        ResponseEntity<Object> response = restTemplate.exchange(uri, method, new HttpEntity<>(body, headers), Object.class);
        return normalizeApiResponse(response.getBody());
    }

    @SuppressWarnings("unchecked")
    private GoViewDataRespVO normalizeApiResponse(Object body) {
        Object data = body;
        if (body instanceof Map<?, ?> map && map.containsKey("data")) data = map.get("data");
        List<Map<String, Object>> rows = new ArrayList<>();
        if (data instanceof List<?> list) {
            for (Object item : list) {
                if (item instanceof Map<?, ?> map) rows.add((Map<String, Object>) map);
                else rows.add(new LinkedHashMap<>(Map.of("value", item)));
            }
        } else if (data instanceof Map<?, ?> map) {
            Object source = map.get("source");
            if (source instanceof List<?> list) {
                for (Object item : list) if (item instanceof Map<?, ?> row) rows.add((Map<String, Object>) row);
            } else rows.add((Map<String, Object>) map);
        } else if (data != null) rows.add(new LinkedHashMap<>(Map.of("value", data)));
        return buildResponse(rows);
    }

    private Object resolveVariable(Object value, Map<String, Object> variables) {
        if (!(value instanceof String text) || variables == null) return value;
        String result = text;
        for (Map.Entry<String, Object> entry : variables.entrySet()) {
            result = result.replace("${" + entry.getKey() + "}", String.valueOf(entry.getValue()));
        }
        return result;
    }

    @SuppressWarnings("unchecked")
    private Long resolveConfigId(GoViewRecordDO record, String key) {
        if (record.getSourceConfig() != null && !record.getSourceConfig().isBlank()) {
            Map<String, Object> config = JsonUtils.parseObject(record.getSourceConfig(), Map.class);
            Object value = config == null ? null : config.get(key);
            if (value instanceof Number number) return number.longValue();
            if (value != null) return Long.valueOf(value.toString());
        }
        if (record.getDataData() != null && record.getDataData().matches("\\d+")) return Long.valueOf(record.getDataData());
        return null;
    }

    private GoViewDataRespVO buildResponse(List<Map<String, Object>> rows) {
        GoViewDataRespVO response = new GoViewDataRespVO();
        Set<String> dimensions = new java.util.LinkedHashSet<>();
        rows.forEach(row -> dimensions.addAll(row.keySet()));
        response.setDimensions(new ArrayList<>(dimensions));
        response.setSource(rows);
        return response;
    }

    private void validateRecordExists(Long id) {
        if (goViewRecordMapper.selectById(id) == null) {
            throw exception(GO_VIEW_RECORD_NOT_EXISTS);
        }
    }
}
