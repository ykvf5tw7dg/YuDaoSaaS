package cn.iocoder.yudao.module.iot.mcp.support;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * MCP 工具公共方法：分页参数规范化、设备解析等，供各 Tool 复用。
 */
public final class McpToolUtils {

    private McpToolUtils() {
    }

    /** 默认页码 */
    public static final int DEFAULT_PAGE_NO = 1;
    /** 默认每页条数，最大 100 */
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_PAGE_SIZE = 100;

    /**
     * 规范化页码，null 或 <=0 时为 {@link #DEFAULT_PAGE_NO}
     */
    public static int defaultPageNo(Integer pageNo) {
        return pageNo != null && pageNo > 0 ? pageNo : DEFAULT_PAGE_NO;
    }

    /**
     * 规范化每页条数，null 或 <=0 或 >100 时为 {@link #DEFAULT_PAGE_SIZE}，上限 {@link #MAX_PAGE_SIZE}
     */
    public static int defaultPageSize(Integer pageSize) {
        return pageSize != null && pageSize > 0 && pageSize <= MAX_PAGE_SIZE ? pageSize : DEFAULT_PAGE_SIZE;
    }

    /**
     * 解析设备 ID：deviceId 优先，否则 productKey/产品名称 + deviceName。与 IotDeviceMcpTool、IotAlertMcpTool 共用。
     *
     * @param deviceService  设备服务
     * @param productService 产品服务
     * @param deviceId       设备 ID，可为 null
     * @param productKey     产品 Key 或产品名称
     * @param deviceName     设备名称
     * @return 设备 ID，未找到或参数不足时返回 null
     */
    public static Long resolveDeviceId(IotDeviceService deviceService, IotProductService productService,
                                       Long deviceId, String productKey, String deviceName) {
        if (deviceId != null) {
            IotDeviceDO d = deviceService.getDevice(deviceId);
            return d != null ? d.getId() : null;
        }
        if (!StringUtils.hasText(productKey) || !StringUtils.hasText(deviceName)) {
            return null;
        }
        String pk = productKey.trim();
        String dn = deviceName.trim();
        // 1. 先按 productKey 查
        IotDeviceDO d = deviceService.getDeviceFromCache(pk, dn);
        if (d != null) {
            return d.getId();
        }
        // 2. 再按产品名称查
        List<IotProductDO> byName = productService.getProductListByName(pk);
        if (CollUtil.isEmpty(byName)) {
            return null;
        }
        for (IotProductDO product : byName) {
            if (product.getProductKey() == null) {
                continue;
            }
            d = deviceService.getDeviceFromCache(product.getProductKey(), dn);
            if (d != null) {
                return d.getId();
            }
        }
        return null;
    }

    /**
     * 解析设备 ID：deviceIdStr 为字符串形式的 Long，其余同 {@link #resolveDeviceId(IotDeviceService, IotProductService, Long, String, String)}
     */
    public static Long resolveDeviceId(IotDeviceService deviceService, IotProductService productService,
                                       String deviceIdStr, String productKey, String deviceName) {
        if (StringUtils.hasText(deviceIdStr)) {
            try {
                Long id = Long.parseLong(deviceIdStr.trim());
                return resolveDeviceId(deviceService, productService, id, productKey, deviceName);
            } catch (NumberFormatException ignored) {
                return null;
            }
        }
        return resolveDeviceId(deviceService, productService, (Long) null, productKey, deviceName);
    }
}
