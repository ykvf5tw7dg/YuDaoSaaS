package cn.iocoder.yudao.module.iot.mcp.tool.device;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.iot.controller.admin.device.vo.device.IotDevicePageReqVO;
import cn.iocoder.yudao.module.iot.controller.admin.device.vo.property.IotDevicePropertyHistoryListReqVO;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.enums.device.IotDeviceStateEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDevicePropertyDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
import cn.iocoder.yudao.module.iot.mcp.support.McpToolUtils;
import cn.iocoder.yudao.module.iot.mcp.config.IotMcpProperties;
import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.service.device.message.IotDeviceMessageService;
import cn.iocoder.yudao.module.iot.service.device.property.IotDevicePropertyService;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.concurrent.Callable;
import java.util.stream.Collectors;

/**
 * IoT 设备相关 MCP 工具：设备状态查询、属性历史、下发指令
 * TODO @AI: 若 MCP 调用链保证 Tool 均由 Spring 管理，可评估移除 SpringUtil 兜底并补充说明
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

    private IotMcpProperties getMcpProperties() {
        return mcpProperties != null ? mcpProperties : SpringUtil.getBean(IotMcpProperties.class);
    }

    /**
     * 解析设备：deviceId 优先，否则 productKey/产品名称 + deviceName。支持 productKey 或产品名称（如「智能电表」）查询。
     * TODO @AI: 将 resolveDeviceId 抽到 McpToolUtils 或共用 Helper，与 IotAlertMcpTool 统一，减少重复
     */
    private Long resolveDeviceId(Long deviceId, String productKey, String deviceName) {
        IotDeviceService svc = getDeviceService();
        if (deviceId != null) {
            IotDeviceDO d = svc.getDevice(deviceId);
            return d != null ? d.getId() : null;
        }
        if (!StringUtils.hasText(productKey) || !StringUtils.hasText(deviceName)) {
            return null;
        }
        String pk = productKey.trim();
        String dn = deviceName.trim();
        // 1) 先按 productKey 查
        IotDeviceDO d = svc.getDeviceFromCache(pk, dn);
        if (d != null) return d.getId();
        // 2) 再按产品名称查：用 productKey 当名称查产品列表，再逐个用真实 productKey 查设备
        List<IotProductDO> byName = getProductService().getProductListByName(pk);
        if (CollUtil.isEmpty(byName)) {
            return null;
        }
        for (IotProductDO product : byName) {
            if (product.getProductKey() == null) continue;
            d = svc.getDeviceFromCache(product.getProductKey(), dn);
            if (d != null) return d.getId();
        }
        return null;
    }

    /**
     * 设备元信息转 Map（不含属性快照、不含 deviceSecret）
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
        // TODO @AI: state 转 stateName 抽到 IotDeviceStateEnum 或 McpToolUtils，与 getDeviceStatus 共用
        m.put("stateName", d.getState() != null ? (IotDeviceStateEnum.ONLINE.getState().equals(d.getState()) ? "在线" : IotDeviceStateEnum.OFFLINE.getState().equals(d.getState()) ? "离线" : "未激活") : null);
        m.put("onlineTime", d.getOnlineTime());
        m.put("offlineTime", d.getOfflineTime());
        m.put("deviceType", d.getDeviceType());
        m.put("gatewayId", d.getGatewayId());
        m.put("createTime", d.getCreateTime());
        return m;
    }

    @Tool(name = "iot_get_device_list", description = "分页查询设备列表。入参：pageNo、pageSize（可选）；productId、deviceName、status（可选）。返回 total 与 list（id、deviceName、nickname、productId、productKey、productName、state、onlineTime 等，不含属性快照）。")
    public String getDeviceList(Integer pageNo, Integer pageSize, Long productId, String deviceName, Integer status) {
        return TenantUtils.executeIgnore((Callable<String>) () -> {
            IotDevicePageReqVO req = new IotDevicePageReqVO();
            req.setPageNo(McpToolUtils.defaultPageNo(pageNo));
            req.setPageSize(McpToolUtils.defaultPageSize(pageSize));
            // productId 为 0 或 null 时视为未传，不按产品筛选
            if (productId != null && productId > 0) req.setProductId(productId);
            if (StringUtils.hasText(deviceName)) req.setDeviceName(deviceName.trim());
            // TODO @AI: 将 status 改为可选入参（不传则不按状态筛选），或提供 all/不传语义，避免客户端分三次查询
            if (status != null) req.setStatus(status);
            PageResult<IotDeviceDO> page = getDeviceService().getDevicePage(req);
            Set<Long> productIds = page.getList().stream().map(IotDeviceDO::getProductId).filter(java.util.Objects::nonNull).collect(Collectors.toSet());
            Map<Long, IotProductDO> productMap = productIds.isEmpty() ? Map.of() : getProductService().getProductMap(productIds);
            List<Map<String, Object>> list = page.getList().stream()
                    .map(d -> deviceToMap(d, productMap.get(d.getProductId()) != null ? productMap.get(d.getProductId()).getName() : null))
                    .collect(Collectors.toList());
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("total", page.getTotal());
            result.put("list", list);
            return JsonUtils.toJsonString(result);
        });
    }

    @Tool(name = "iot_get_device", description = "查询单个设备基本信息。入参：deviceId（Long）或 productKey+deviceName。返回设备元信息（id、deviceName、nickname、productId、productName、state 等，不含最新属性）。")
    public String getDevice(Long deviceId, String productKey, String deviceName) {
        return TenantUtils.executeIgnore((Callable<String>) () -> {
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
        // MCP 工具可能经 SSE 调用，无独立 HTTP 请求，租户上下文常为空；用 executeIgnore 保证可执行，租户由 api-keys[].tenant-id 在请求经 /sse、/mcp/* 时注入
        return TenantUtils.executeIgnore((Callable<String>) () -> doGetDeviceStatus(deviceId, productKey, deviceName));
    }

    private String doGetDeviceStatus(Long deviceId, String productKey, String deviceName) {
        Long resolvedId;
        // 仅传设备名称：先按名称查，0 条未找到，1 条直接返回，多条返回候选让用户指定产品
        if ((deviceId == null) && !StringUtils.hasText(productKey) && StringUtils.hasText(deviceName)) {
            String dn = deviceName.trim();
            List<IotDeviceDO> byName = getDeviceService().getDeviceListByDeviceName(dn);
            if (byName == null || byName.isEmpty()) {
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
        result.put("stateName", device.getState() != null ? (IotDeviceStateEnum.ONLINE.getState().equals(device.getState()) ? "在线" : IotDeviceStateEnum.OFFLINE.getState().equals(device.getState()) ? "离线" : "未激活") : null);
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

    @Tool(name = "iot_get_device_property_history", description = "查询设备属性历史数据。入参：deviceId（Long）或 productKey+deviceName；identifier（属性标识符）；startTime、endTime（ISO8601，可选）。返回时间序列数据列表。")
    public String getDevicePropertyHistory(Long deviceId, String productKey, String deviceName, String identifier, String startTime, String endTime) {
        return TenantUtils.executeIgnore((Callable<String>) () -> {
            Long resolvedId = resolveDeviceId(deviceId, productKey, deviceName);
            if (resolvedId == null) {
                return JsonUtils.toJsonString(Map.of("error", "device_not_found", "hint", "请提供 deviceId 或 productKey+deviceName，并确保设备存在"));
            }
            IotDeviceDO device = getDeviceService().getDevice(resolvedId);
            if (device == null) {
                return JsonUtils.toJsonString(Map.of("error", "device_not_found", "hint", "设备不存在"));
            }
            // 1. 解析时间参数，失败时返回统一错误 JSON
            LocalDateTime start;
            LocalDateTime end;
            try {
                start = StrUtil.isNotBlank(startTime) ? LocalDateTime.parse(startTime.replace("Z", "")) : LocalDateTime.now().minusHours(24);
                end = StrUtil.isNotBlank(endTime) ? LocalDateTime.parse(endTime.replace("Z", "")) : LocalDateTime.now();
            } catch (DateTimeParseException e) {
                return JsonUtils.toJsonString(Map.of(
                        "error", "invalid_time_format",
                        "hint", "startTime/endTime 请使用 ISO8601 格式，如 2025-01-01T00:00:00"));
            }
            IotDevicePropertyHistoryListReqVO req = new IotDevicePropertyHistoryListReqVO();
            req.setDeviceId(resolvedId);
            req.setIdentifier(identifier);
            req.setTimes(new LocalDateTime[]{start, end});
            return JsonUtils.toJsonString(getDevicePropertyService().getHistoryDevicePropertyList(req));
        });
    }

    @Tool(name = "iot_send_device_message", description = "向设备下发控制指令（属性设置或服务调用）。入参：deviceId（Long）或 productKey+deviceName；type（property_set 或 service_invoke）；identifier；params（JSON 对象字符串）。受配置开关控制，默认关闭。")
    public String sendDeviceMessage(Long deviceId, String productKey, String deviceName, String type, String identifier, String params) {
        return TenantUtils.executeIgnore((Callable<String>) () -> {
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
            if (StrUtil.isNotBlank(params)) {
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
                if (StrUtil.isBlank(identifier)) {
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
                // TODO @AI: 控制类指令避免在日志中输出完整 params，仅记录 messageId/deviceId
                log.info("[sendDeviceMessage][mcp 下发指令成功] source=mcp, deviceId={}, type={}, identifier={}", resolvedId, type, identifier);
                return JsonUtils.toJsonString(Map.of("accepted", true, "messageId", sent.getId() != null ? sent.getId() : ""));
            } catch (Exception e) {
                return JsonUtils.toJsonString(Map.of("accepted", false, "message", e.getMessage()));
            }
        });
    }

}
