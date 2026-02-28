package cn.iocoder.yudao.module.iot.mcp.tool.device;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.iot.controller.admin.device.vo.device.IotDevicePageReqVO;
import cn.iocoder.yudao.module.iot.controller.admin.device.vo.property.IotDevicePropertyHistoryListReqVO;
import cn.iocoder.yudao.module.iot.controller.admin.device.vo.property.IotDevicePropertyRespVO;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.enums.device.IotDeviceStateEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDevicePropertyDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.IotThingModelDO;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotThingModelTypeEnum;
import cn.iocoder.yudao.module.iot.mcp.config.IotMcpProperties;
import cn.iocoder.yudao.module.iot.mcp.support.McpToolUtils;
import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.service.device.message.IotDeviceMessageService;
import cn.iocoder.yudao.module.iot.service.device.property.IotDevicePropertyService;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;
import cn.iocoder.yudao.module.iot.service.thingmodel.IotThingModelService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * IoT 设备相关 MCP 工具：设备状态查询、属性历史、下发指令。
 * MCP 调用链中若 Tool 非 Spring 创建则 @Resource 可能为空，getXxxService() 中 SpringUtil 兜底保证可用。
 */
@Slf4j
@Component
public class IotDeviceMcpTool {

    @Resource
    private IotDeviceService deviceService;
    @Resource
    private IotDevicePropertyService devicePropertyService;
    @Resource
    private IotDeviceMessageService deviceMessageService;
    @Resource
    private IotProductService productService;
    @Resource
    private IotThingModelService thingModelService;
    @Resource
    private IotMcpProperties mcpProperties;

    private IotDeviceService getDeviceService() {
        return deviceService != null ? deviceService : SpringUtil.getBean(IotDeviceService.class);
    }

    private IotDevicePropertyService getDevicePropertyService() {
        return devicePropertyService != null ? devicePropertyService : SpringUtil.getBean(IotDevicePropertyService.class);
    }

    private IotDeviceMessageService getDeviceMessageService() {
        return deviceMessageService != null ? deviceMessageService : SpringUtil.getBean(IotDeviceMessageService.class);
    }

    private IotProductService getProductService() {
        return productService != null ? productService : SpringUtil.getBean(IotProductService.class);
    }

    private IotThingModelService getThingModelService() {
        return thingModelService != null ? thingModelService : SpringUtil.getBean(IotThingModelService.class);
    }

    private IotMcpProperties getMcpProperties() {
        return mcpProperties != null ? mcpProperties : SpringUtil.getBean(IotMcpProperties.class);
    }

    private Long resolveDeviceId(Long deviceId, String productKey, String deviceName) {
        return McpToolUtils.resolveDeviceId(getDeviceService(), getProductService(), deviceId, productKey, deviceName);
    }

    /**
     * 设备元信息转 Map（不含属性快照、不含 deviceSecret）。
     * 当前不脱敏；若有合规需求可在 IotMcpProperties 增加脱敏开关后在此处对 deviceName/nickname 做脱敏。
     *
     * @param d           设备 DO
     * @param productName 产品名称，可为 null
     * @return 设备信息 Map，不含 deviceSecret
     */
    private Map<String, Object> deviceToMap(IotDeviceDO d, String productName) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", d.getId());
        m.put("deviceName", d.getDeviceName());
        m.put("nickname", d.getNickname());
        m.put("productId", d.getProductId());
        m.put("productKey", d.getProductKey());
        m.put("productName", productName);
        m.put("state", d.getState());
        m.put("stateName", IotDeviceStateEnum.getStateName(d.getState()));
        m.put("onlineTime", d.getOnlineTime());
        m.put("offlineTime", d.getOfflineTime());
        m.put("deviceType", d.getDeviceType());
        m.put("gatewayId", d.getGatewayId());
        m.put("createTime", d.getCreateTime());
        return m;
    }

    @Tool(name = "iot_get_device_list", description = "分页查询设备列表。入参：pageNo、pageSize（可选）；productId、deviceName、status（可选，不传则不过滤状态查全部）。返回 total 与 list（id、deviceName、nickname、productId、productKey、productName、state、onlineTime 等，不含属性快照）。")
    public String getDeviceList(Integer pageNo, Integer pageSize, Long productId, String deviceName, Integer status) {
        return TenantUtils.executeIgnore(() -> {
            IotDevicePageReqVO req = new IotDevicePageReqVO();
            req.setPageNo(McpToolUtils.defaultPageNo(pageNo));
            req.setPageSize(McpToolUtils.defaultPageSize(pageSize));
            // 1. productId 为 0 或 null 时视为未传，不按产品筛选
            if (productId != null && productId > 0) req.setProductId(productId);
            if (StrUtil.isNotEmpty(deviceName)) req.setDeviceName(deviceName.trim());
            // 2. status 为 null 时不设置，即不过滤状态，可查全部设备
            if (status != null) req.setStatus(status);
            PageResult<IotDeviceDO> page = getDeviceService().getDevicePage(req);
            Set<Long> productIds = page.getList().stream().map(IotDeviceDO::getProductId).filter(Objects::nonNull).collect(Collectors.toSet());
            Map<Long, IotProductDO> productMap = productIds.isEmpty() ? Map.of() : getProductService().getProductMap(productIds);
            List<Map<String, Object>> list = new ArrayList<>();
            for (IotDeviceDO d : page.getList()) {
                Long pid = d.getProductId();
                IotProductDO product = pid != null ? productMap.get(pid) : null;
                if (pid != null && product == null) {
                    log.warn("[getDeviceList][设备关联的产品已不存在，数据一致性检查] deviceId={}, productId={}", d.getId(), pid);
                }
                list.add(deviceToMap(d, product != null ? product.getName() : null));
            }
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("total", page.getTotal());
            result.put("list", list);
            return JsonUtils.toJsonString(result);
        });
    }

    @Tool(name = "iot_get_device", description = "查询单个设备基本信息。入参：deviceId（Long）或 productKey+deviceName。返回设备元信息（id、deviceName、nickname、productId、productName、state 等，不含最新属性）。")
    public String getDevice(Long deviceId, String productKey, String deviceName) {
        return TenantUtils.executeIgnore(() -> {
            Long resolvedId = resolveDeviceId(deviceId, productKey, deviceName);
            if (resolvedId == null) {
                return JsonUtils.toJsonString(Map.of("error", "device_not_found", "hint", "请提供 deviceId 或 productKey+deviceName，并确保设备存在"));
            }
            IotDeviceDO device = getDeviceService().getDevice(resolvedId);
            if (device == null) {
                return JsonUtils.toJsonString(Map.of("error", "device_not_found", "hint", "设备不存在"));
            }
            IotProductDO product = device.getProductId() != null ? getProductService().getProduct(device.getProductId()) : null;
            return JsonUtils.toJsonString(deviceToMap(device, product != null ? product.getName() : null));
        });
    }

    @Tool(name = "iot_get_device_status", description = "查询设备当前状态和关键属性。入参：仅传 deviceName（设备名称）即可；若存在多个同名设备则返回候选列表，需再传 productKey 或产品名称指定产品。也可传 deviceId，或 productKey+deviceName。返回设备名称、产品名、在线状态、最近属性快照、latestPropertyTime（属性最新上报时间，ISO）；多设备时返回 multiple_choices 与 candidates 供选择。")
    public String getDeviceStatus(Long deviceId, String productKey, String deviceName) {
        // 1. MCP 工具可能经 SSE 调用，无独立 HTTP 请求，租户上下文常为空；用 executeIgnore 保证可执行，租户由 api-keys[].tenant-id 在请求经 /sse、/mcp/* 时注入
        return TenantUtils.executeIgnore(() -> doGetDeviceStatus(deviceId, productKey, deviceName));
    }

    private String doGetDeviceStatus(Long deviceId, String productKey, String deviceName) {
        Long resolvedId;
        // 1. 仅传设备名称：先按名称查，0 条未找到，1 条直接返回，多条返回候选让用户指定产品
        if (deviceId == null && StrUtil.isEmpty(productKey) && StrUtil.isNotEmpty(deviceName)) {
            String dn = deviceName.trim();
            List<IotDeviceDO> byName = getDeviceService().getDeviceListByDeviceName(dn);
            if (CollUtil.isEmpty(byName)) {
                return JsonUtils.toJsonString(Map.of("error", "device_not_found", "hint", "未找到设备名称 \"" + dn + "\""));
            }
            if (byName.size() == 1) {
                resolvedId = byName.get(0).getId();
            } else {
                List<Map<String, Object>> candidates = new ArrayList<>();
                for (IotDeviceDO d : byName) {
                    IotProductDO p = d.getProductId() != null ? getProductService().getProduct(d.getProductId()) : null;
                    Map<String, Object> c = new LinkedHashMap<>();
                    c.put("productKey", d.getProductKey());
                    c.put("productName", p != null ? p.getName() : null);
                    c.put("deviceName", d.getDeviceName());
                    c.put("deviceId", d.getId());
                    candidates.add(c);
                }
                return JsonUtils.toJsonString(Map.of(
                        "multiple_choices", true,
                        "candidates", candidates,
                        "hint", "找到 " + candidates.size() + " 个同名设备，请指定 productKey 或产品名称后重试"));
            }
        } else {
            resolvedId = resolveDeviceId(deviceId, productKey, deviceName);
            if (resolvedId == null) {
                return JsonUtils.toJsonString(Map.of("error", "device_not_found", "hint", "请提供 deviceId，或 productKey/产品名称+deviceName，并确保设备存在"));
            }
        }
        IotDeviceDO device = getDeviceService().getDevice(resolvedId);
        if (device == null) {
            return JsonUtils.toJsonString(Map.of("error", "device_not_found", "hint", "设备不存在"));
        }
        IotProductDO product = device.getProductId() != null ? getProductService().getProduct(device.getProductId()) : null;
        Map<String, IotDevicePropertyDO> latest = getDevicePropertyService().getLatestDeviceProperties(resolvedId);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("deviceId", resolvedId);
        result.put("deviceName", device.getDeviceName());
        result.put("nickname", device.getNickname());
        result.put("productId", device.getProductId());
        result.put("productName", product != null ? product.getName() : null);
        result.put("state", device.getState());
        result.put("stateName", IotDeviceStateEnum.getStateName(device.getState()));
        result.put("online", IotDeviceStateEnum.ONLINE.getState().equals(device.getState()));
        result.put("onlineTime", device.getOnlineTime());
        result.put("offlineTime", device.getOfflineTime());

        Map<String, Object> properties = new LinkedHashMap<>();
        LocalDateTime latestPropertyTime = null;
        if (latest != null) {
            for (Map.Entry<String, IotDevicePropertyDO> e : latest.entrySet()) {
                IotDevicePropertyDO prop = e.getValue();
                Map<String, Object> p = new HashMap<>();
                LocalDateTime ut = prop.getUpdateTime();
                p.put("value", prop.getValue());
                p.put("updateTime", ut != null ? ut.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) : null);
                properties.put(e.getKey(), p);
                if (ut != null && (latestPropertyTime == null || ut.isAfter(latestPropertyTime))) {
                    latestPropertyTime = ut;
                }
            }
        }
        result.put("properties", properties);
        result.put("latestPropertyTime", latestPropertyTime != null ? latestPropertyTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) : null);
        return JsonUtils.toJsonString(result);
    }

    @Tool(name = "iot_get_device_property_history", description = "查询设备属性历史数据。入参：deviceId（Long）或 productKey+deviceName；identifier（属性标识符，可选，不传则查询所有属性）；startTime、endTime（ISO8601，可选，默认过去 24 小时）。返回时间序列数据列表。")
    public String getDevicePropertyHistory(Long deviceId, String productKey, String deviceName, String identifier, String startTime, String endTime) {
        return TenantUtils.executeIgnore(() -> {
            Long resolvedId = resolveDeviceId(deviceId, productKey, deviceName);
            if (resolvedId == null) {
                return JsonUtils.toJsonString(Map.of("error", "device_not_found", "hint", "请提供 deviceId 或 productKey+deviceName，并确保设备存在"));
            }
            IotDeviceDO device = getDeviceService().getDevice(resolvedId);
            if (device == null) {
                return JsonUtils.toJsonString(Map.of("error", "device_not_found", "hint", "设备不存在"));
            }
            // 1. 解析时间参数：支持完整 ISO8601（含 Z 时区），并限制最大查询范围 31 天
            LocalDateTime start;
            LocalDateTime end;
            ZoneId zone = ZoneId.systemDefault();
            try {
                if (StrUtil.isNotEmpty(startTime)) {
                    start = LocalDateTime.ofInstant(Instant.parse(startTime.trim()), zone);
                } else {
                    start = LocalDateTime.now().minusHours(24);
                }
                if (StrUtil.isNotEmpty(endTime)) {
                    end = LocalDateTime.ofInstant(Instant.parse(endTime.trim()), zone);
                } else {
                    end = LocalDateTime.now();
                }
                if (!end.isAfter(start)) {
                    return JsonUtils.toJsonString(Map.of("error", "invalid_time_range", "hint", "endTime 须大于 startTime"));
                }
                long days = java.time.temporal.ChronoUnit.DAYS.between(start, end);
                if (days > 31) {
                    return JsonUtils.toJsonString(Map.of("error", "time_range_too_large", "hint", "查询时间范围不得超过 31 天"));
                }
            } catch (DateTimeParseException e) {
                return JsonUtils.toJsonString(Map.of(
                        "error", "invalid_time_format",
                        "hint", "startTime/endTime 请使用 ISO8601 格式，如 2025-01-01T00:00:00 或 2025-01-01T00:00:00Z"));
            }
            
            // 2. identifier 不传时，查询所有属性
            if (StrUtil.isEmpty(identifier)) {
                // 2.1 查询产品的物模型，获取所有属性标识符
                List<IotThingModelDO> thingModels = getThingModelService().getThingModelListByProductId(device.getProductId());
                List<String> identifiers = thingModels.stream()
                        .filter(m -> m.getType() != null && m.getType() == IotThingModelTypeEnum.PROPERTY.getType())
                        .map(IotThingModelDO::getIdentifier)
                        .collect(Collectors.toList());
                
                if (CollUtil.isEmpty(identifiers)) {
                    return JsonUtils.toJsonString(Map.of(
                            "error", "no_properties",
                            "hint", "该产品未定义任何属性"));
                }
                
                // 2.2 循环查询每个属性的历史数据
                Map<String, List<IotDevicePropertyRespVO>> result = new LinkedHashMap<>();
                for (String id : identifiers) {
                    IotDevicePropertyHistoryListReqVO req = new IotDevicePropertyHistoryListReqVO();
                    req.setDeviceId(resolvedId);
                    req.setIdentifier(id);
                    req.setTimes(new LocalDateTime[]{start, end});
                    List<IotDevicePropertyRespVO> historyList = getDevicePropertyService().getHistoryDevicePropertyList(req);
                    result.put(id, historyList);
                }
                return JsonUtils.toJsonString(result);
            }
            
            // 3. 查询单个属性的历史数据
            IotDevicePropertyHistoryListReqVO req = new IotDevicePropertyHistoryListReqVO();
            req.setDeviceId(resolvedId);
            req.setIdentifier(identifier);
            req.setTimes(new LocalDateTime[]{start, end});
            return JsonUtils.toJsonString(getDevicePropertyService().getHistoryDevicePropertyList(req));
        });
    }

    @Tool(name = "iot_send_device_message", description = "向设备下发控制指令（属性设置或服务调用）。入参：deviceId（Long）或 productKey+deviceName；type（property_set 或 service_invoke）；identifier；params（JSON 对象字符串）。受配置开关控制，默认关闭。")
    public String sendDeviceMessage(Long deviceId, String productKey, String deviceName, String type, String identifier, String params) {
        return TenantUtils.executeIgnore(() -> {
            if (!getMcpProperties().isEnableControlTools()) {
                return JsonUtils.toJsonString(Map.of("accepted", false, "message", "控制类工具未开放，请检查 yudao.iot.mcp.enable-control-tools 配置"));
            }
            Long resolvedId = resolveDeviceId(deviceId, productKey, deviceName);
            if (resolvedId == null) {
                return JsonUtils.toJsonString(Map.of("accepted", false, "error", "device_not_found", "hint", "请提供 deviceId 或 productKey+deviceName，并确保设备存在"));
            }
            IotDeviceDO device = getDeviceService().getDevice(resolvedId);
            if (device == null) {
                return JsonUtils.toJsonString(Map.of("accepted", false, "error", "device_not_found", "hint", "设备不存在"));
            }
            Object paramsObj = null;
            if (StrUtil.isNotEmpty(params)) {
                try {
                    paramsObj = JsonUtils.parseObject(params, Map.class);
                } catch (Exception e) {
                    return JsonUtils.toJsonString(Map.of("accepted", false, "error", "invalid_params_json", "hint", "params 须为合法 JSON 对象"));
                }
            }
            String method;
            if ("property_set".equalsIgnoreCase(type)) {
                method = IotDeviceMessageMethodEnum.PROPERTY_SET.getMethod();
                paramsObj = paramsObj != null ? Map.of("properties", paramsObj) : Map.of();
            } else if ("service_invoke".equalsIgnoreCase(type)) {
                method = IotDeviceMessageMethodEnum.SERVICE_INVOKE.getMethod();
                if (StrUtil.isEmpty(identifier)) {
                    return JsonUtils.toJsonString(Map.of("accepted", false, "error", "invalid_identifier", "hint", "service_invoke 时 identifier 不能为空"));
                }
                paramsObj = paramsObj != null ? Map.of("identifier", identifier, "params", paramsObj) : Map.of("identifier", identifier, "params", Map.of());
            } else {
                return JsonUtils.toJsonString(Map.of("accepted", false, "message", "type 仅支持 property_set 或 service_invoke"));
            }
            IotDeviceMessage message = IotDeviceMessage.requestOf(method, paramsObj);
            message.setDeviceId(resolvedId);
            try {
                IotDeviceMessage sent = getDeviceMessageService().sendDeviceMessage(message);
                // 1. 仅记录 deviceId/type/identifier，不记录 params 避免泄露控制参数
                log.info("[sendDeviceMessage][mcp 下发指令成功] deviceId={}, type={}, identifier={}", resolvedId, type, identifier);
                return JsonUtils.toJsonString(Map.of("accepted", true, "messageId", sent.getId() != null ? sent.getId() : ""));
            } catch (Exception e) {
                return JsonUtils.toJsonString(Map.of("accepted", false, "message", e.getMessage()));
            }
        });
    }

}
