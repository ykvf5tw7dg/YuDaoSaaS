package cn.iocoder.yudao.module.iot.mcp.support;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * MCP 工具公共方法：分页参数规范化、设备/产品解析等，供各 Tool 复用。
 */
public final class McpToolUtils {

    /**
     * 产品解析结果：product 与 errorJson 二选一，errorJson 非空时直接返回给调用方
     */
    public static class ProductResolveResult {
        public IotProductDO product;
        public Map<String, Object> errorJson;
    }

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
        if (StrUtil.isEmpty(productKey) || StrUtil.isEmpty(deviceName)) {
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
        if (StrUtil.isNotEmpty(deviceIdStr)) {
            try {
                Long id = Long.parseLong(deviceIdStr.trim());
                return resolveDeviceId(deviceService, productService, id, productKey, deviceName);
            } catch (NumberFormatException ignored) {
                return null;
            }
        }
        return resolveDeviceId(deviceService, productService, (Long) null, productKey, deviceName);
    }

    /**
     * 解析产品：productId → productKey → productName。返回 null product 表示未传任何有效参数；errorJson 非空时表示未找到或多条。
     *
     * @param productService 产品服务
     * @param productId      产品 ID
     * @param productKey     产品 Key
     * @param productName    产品名称
     * @return 解析结果，调用方需先判断 errorJson 再使用 product
     */
    public static ProductResolveResult resolveProduct(IotProductService productService,
                                                      Long productId, String productKey, String productName) {
        ProductResolveResult out = new ProductResolveResult();
        if (productId != null) {
            IotProductDO p = productService.getProduct(productId);
            if (p == null) {
                out.errorJson = Map.of("error", "product_not_found", "productId", productId, "hint", "未找到该产品");
                return out;
            }
            out.product = p;
            return out;
        }
        if (StrUtil.isNotEmpty(productKey)) {
            IotProductDO p = productService.getProductByProductKey(productKey.trim());
            if (p == null) {
                out.errorJson = Map.of("error", "product_not_found", "productKey", productKey.trim(), "hint", "未找到该产品");
                return out;
            }
            out.product = p;
            return out;
        }
        if (StrUtil.isNotEmpty(productName)) {
            List<IotProductDO> list = productService.getProductListByName(productName.trim());
            if (CollUtil.isEmpty(list)) {
                out.errorJson = Map.of("error", "product_not_found", "productName", productName.trim(), "hint", "未找到该名称的产品");
                return out;
            }
            if (list.size() > 1) {
                List<String> keys = list.stream().map(IotProductDO::getProductKey).collect(Collectors.toList());
                Map<String, Object> err = new LinkedHashMap<>();
                err.put("error", "multiple_products");
                err.put("productName", productName.trim());
                err.put("productKeys", keys);
                err.put("hint", "存在多个同名产品，请使用 productKey 或 productId 指定");
                out.errorJson = err;
                return out;
            }
            out.product = list.get(0);
            return out;
        }
        return out;
    }
}
