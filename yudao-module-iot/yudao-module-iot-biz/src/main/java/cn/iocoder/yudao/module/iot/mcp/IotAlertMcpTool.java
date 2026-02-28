package cn.iocoder.yudao.module.iot.mcp;

import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.iot.controller.admin.alert.vo.recrod.IotAlertRecordPageReqVO;
import cn.iocoder.yudao.module.iot.dal.dataobject.alert.IotAlertRecordDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
import cn.iocoder.yudao.module.iot.service.alert.IotAlertRecordService;
import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;
import jakarta.annotation.Resource;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.stream.Collectors;

/**
 * IoT 告警记录 MCP 工具
 */
@Component
public class IotAlertMcpTool {

    @Resource
    private IotAlertRecordService alertRecordService;
    @Resource
    private IotDeviceService deviceService;
    @Resource
    private IotProductService productService;

    // TODO @AI: 是否可以考虑使用 Spring 的 @Autowired 注解来注入？为什么不能使用@Resource？
    private IotDeviceService getDeviceService() {
        if (deviceService != null) return deviceService;
        return SpringUtil.getBean(IotDeviceService.class);
    }

    private IotAlertRecordService getAlertRecordService() {
        if (alertRecordService != null) return alertRecordService;
        return SpringUtil.getBean(IotAlertRecordService.class);
    }

    private IotProductService getProductService() {
        if (productService != null) return productService;
        return SpringUtil.getBean(IotProductService.class);
    }

    /**
     * 解析设备：deviceId（字符串形式的 Long）优先，否则 productKey/产品名称 + deviceName。与 IotDeviceMcpTool 行为一致。
     *
     * @param deviceIdStr 设备 ID 字符串，可为 Long
     * @param productKey  产品 Key 或产品名称
     * @param deviceName  设备名称
     * @return 设备 ID，未找到或参数不足时返回 null
     */
    private Long resolveDeviceId(String deviceIdStr, String productKey, String deviceName) {
        IotDeviceService svc = getDeviceService();
        // 1. 优先按 deviceId 解析
        if (StringUtils.hasText(deviceIdStr)) {
            try {
                Long id = Long.parseLong(deviceIdStr.trim());
                IotDeviceDO d = svc.getDevice(id);
                return d != null ? d.getId() : null;
            } catch (NumberFormatException ignored) {
                return null;
            }
        }
        if (!StringUtils.hasText(productKey) || !StringUtils.hasText(deviceName)) {
            return null;
        }
        String pk = productKey.trim();
        String dn = deviceName.trim();
        // 2. 按 productKey 查设备
        IotDeviceDO d = svc.getDeviceFromCache(pk, dn);
        if (d != null) {
            return d.getId();
        }
        // 3. 按产品名称查：用 productKey 当名称查产品列表，再逐个用真实 productKey 查设备
        List<IotProductDO> byName = getProductService().getProductListByName(pk);
        if (byName != null) {
            for (IotProductDO product : byName) {
                if (product.getProductKey() == null) {
                    continue;
                }
                d = svc.getDeviceFromCache(product.getProductKey(), dn);
                if (d != null) {
                    return d.getId();
                }
            }
        }
        return null;
    }

    // TODO @AI: 分页默认值与错误 JSON 格式与 IotProductMcpTool、IotDeviceMcpTool 一致，可抽公共方法或基类
    @Tool(name = "iot_get_alert_records", description = "查询 IoT 告警记录列表。入参：deviceId（可选，设备编号）、或 productKey+deviceName；processStatus（可选，是否已处理）；pageNo、pageSize（可选）。返回告警列表（规则名、级别、时间、处理状态）。")
    public String getAlertRecords(String deviceId, String productKey, String deviceName, Boolean processStatus, Integer pageNo, Integer pageSize) {
        return TenantUtils.executeIgnore((Callable<String>) () -> {
            IotAlertRecordPageReqVO req = new IotAlertRecordPageReqVO();
            Long resolvedDeviceId = resolveDeviceId(deviceId, productKey, deviceName);
            if (resolvedDeviceId != null) {
                req.setDeviceId(String.valueOf(resolvedDeviceId));
            }
            req.setProcessStatus(processStatus);
            req.setPageNo(pageNo != null && pageNo > 0 ? pageNo : 1);
            req.setPageSize(pageSize != null && pageSize > 0 && pageSize <= 100 ? pageSize : 10);
            PageResult<IotAlertRecordDO> page = getAlertRecordService().getAlertRecordPage(req);
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("total", page.getTotal());
            result.put("list", page.getList().stream().map(this::toMap).collect(Collectors.toList()));
            return JsonUtils.toJsonString(result);
        });
    }

    private Map<String, Object> toMap(IotAlertRecordDO r) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", r.getId());
        m.put("configName", r.getConfigName());
        m.put("configLevel", r.getConfigLevel());
        m.put("deviceId", r.getDeviceId());
        m.put("processStatus", r.getProcessStatus());
        m.put("processRemark", r.getProcessRemark());
        m.put("createTime", r.getCreateTime());
        return m;
    }

}
