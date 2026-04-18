package cn.iocoder.yudao.module.iot.mcp.tool.alert;

import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.iot.controller.admin.alert.vo.recrod.IotAlertRecordPageReqVO;
import cn.iocoder.yudao.module.iot.dal.dataobject.alert.IotAlertRecordDO;
import cn.iocoder.yudao.module.iot.mcp.support.McpToolUtils;
import cn.iocoder.yudao.module.iot.service.alert.IotAlertRecordService;
import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;
import jakarta.annotation.Resource;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;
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

    private IotDeviceService getDeviceService() {
        return deviceService != null ? deviceService : SpringUtil.getBean(IotDeviceService.class);
    }

    private IotAlertRecordService getAlertRecordService() {
        return alertRecordService != null ? alertRecordService : SpringUtil.getBean(IotAlertRecordService.class);
    }

    private IotProductService getProductService() {
        return productService != null ? productService : SpringUtil.getBean(IotProductService.class);
    }

    private Long resolveDeviceId(String deviceIdStr, String productKey, String deviceName) {
        return McpToolUtils.resolveDeviceId(getDeviceService(), getProductService(), deviceIdStr, productKey, deviceName);
    }

    @Tool(name = "iot_get_alert_records", description = "查询 IoT 告警记录列表。入参：deviceId（可选，设备编号）、或 productKey+deviceName；processStatus（可选，是否已处理）；pageNo、pageSize（可选）。返回告警列表（规则名、级别、时间、处理状态）。")
    public String getAlertRecords(String deviceId, String productKey, String deviceName, Boolean processStatus, Integer pageNo, Integer pageSize) {
        return TenantUtils.executeIgnore(() -> {
            IotAlertRecordPageReqVO req = new IotAlertRecordPageReqVO();
            Long resolvedDeviceId = resolveDeviceId(deviceId, productKey, deviceName);
            if (resolvedDeviceId != null) {
                req.setDeviceId(String.valueOf(resolvedDeviceId));
            }
            req.setProcessStatus(processStatus);
            req.setPageNo(McpToolUtils.defaultPageNo(pageNo));
            req.setPageSize(McpToolUtils.defaultPageSize(pageSize));
            PageResult<IotAlertRecordDO> page = getAlertRecordService().getAlertRecordPage(req);
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("total", page.getTotal());
            result.put("list", page.getList().stream().map(this::toMap).collect(Collectors.toList()));
            return JsonUtils.toJsonString(result);
        });
    }

    /**
     * 告警记录 DO 转 Map
     *
     * @param r 告警记录 DO
     * @return 告警记录信息 Map
     */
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
