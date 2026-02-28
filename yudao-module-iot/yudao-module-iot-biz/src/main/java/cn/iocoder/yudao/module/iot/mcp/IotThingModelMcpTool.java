package cn.iocoder.yudao.module.iot.mcp;

import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.IotThingModelDO;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotThingModelTypeEnum;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;
import cn.iocoder.yudao.module.iot.service.thingmodel.IotThingModelService;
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
 * IoT 物模型 MCP 工具
 * TODO @AI: 与 IotProductMcpTool、IotDeviceMcpTool 等共用「getXxxService + SpringUtil 兜底」模式，可抽公共基类统一依赖获取与 error JSON 格式。
 */
@Component
public class IotThingModelMcpTool {

    @Resource
    private IotThingModelService thingModelService;
    @Resource
    private IotProductService productService;

    // TODO @AI: 是否可以考虑使用 Spring 的 @Autowired 注解来注入？为什么不能使用@Resource？
    private IotProductService getProductService() {
        if (productService != null) return productService;
        return SpringUtil.getBean(IotProductService.class);
    }

    private IotThingModelService getThingModelService() {
        if (thingModelService != null) return thingModelService;
        return SpringUtil.getBean(IotThingModelService.class);
    }

    @Tool(name = "iot_get_thing_model", description = "查询产品的物模型定义（属性、服务、事件）。入参：productId（Long）、productKey（String）、productName（String）三选一，方便按名称或 Key 查询。返回属性/服务/事件列表，包含标识符、名称、类型、访问模式等。")
    public String getThingModel(Long productId, String productKey, String productName) {
        return TenantUtils.executeIgnore((Callable<String>) () -> {
            ProductResolveResult resolved = resolveProduct(productId, productKey, productName);
            if (resolved.errorJson != null) {
                return JsonUtils.toJsonString(resolved.errorJson);
            }
            if (resolved.product == null) {
                return JsonUtils.toJsonString(Map.of("error", "product_required", "hint", "请提供 productId、productKey 或 productName 其中之一"));
            }
            IotProductDO product = resolved.product;
            Long resolvedProductId = product.getId();
            List<IotThingModelDO> list = getThingModelService().getThingModelListByProductId(resolvedProductId);
            List<Map<String, Object>> items = list.stream().map(this::toMap).collect(Collectors.toList());
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("productId", resolvedProductId);
            result.put("productKey", product.getProductKey());
            result.put("productName", product.getName());
            result.put("items", items);
            return JsonUtils.toJsonString(result);
        });
    }

    private static class ProductResolveResult {
        IotProductDO product;
        Map<String, Object> errorJson;
    }

    /**
     * 解析产品：productId → productKey → productName。返回 null product 表示未传任何有效参数；errorJson 非空时表示未找到或多条，调用方直接返回该 JSON。
     */
    private ProductResolveResult resolveProduct(Long productId, String productKey, String productName) {
        ProductResolveResult out = new ProductResolveResult();
        if (productId != null) {
            IotProductDO p = getProductService().getProduct(productId);
            if (p == null) {
                out.errorJson = Map.of("error", "product_not_found", "productId", productId, "hint", "未找到该产品");
                return out;
            }
            out.product = p;
            return out;
        }
        if (StringUtils.hasText(productKey)) {
            IotProductDO p = getProductService().getProductByProductKey(productKey.trim());
            if (p == null) {
                out.errorJson = Map.of("error", "product_not_found", "productKey", productKey.trim(), "hint", "未找到该产品");
                return out;
            }
            out.product = p;
            return out;
        }
        if (StringUtils.hasText(productName)) {
            List<IotProductDO> list = getProductService().getProductListByName(productName.trim());
            if (list == null || list.isEmpty()) {
                out.errorJson = Map.of("error", "product_not_found", "productName", productName.trim(), "hint", "未找到该名称的产品");
                return out;
            }
            if (list.size() > 1) {
                List<String> keys = list.stream().map(IotProductDO::getProductKey).collect(Collectors.toList());
                out.errorJson = new LinkedHashMap<>();
                out.errorJson.put("error", "multiple_products");
                out.errorJson.put("productName", productName.trim());
                out.errorJson.put("productKeys", keys);
                out.errorJson.put("hint", "存在多个同名产品，请使用 productKey 或 productId 指定");
                return out;
            }
            out.product = list.get(0);
            return out;
        }
        return out;
    }

    private Map<String, Object> toMap(IotThingModelDO m) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", m.getId());
        map.put("identifier", m.getIdentifier());
        map.put("name", m.getName());
        map.put("description", m.getDescription());
        map.put("type", m.getType());
        map.put("typeName", m.getType() != null ? (IotThingModelTypeEnum.PROPERTY.getType().equals(m.getType()) ? "属性" : IotThingModelTypeEnum.SERVICE.getType().equals(m.getType()) ? "服务" : IotThingModelTypeEnum.EVENT.getType().equals(m.getType()) ? "事件" : "未知") : null);
        if (m.getProperty() != null) {
            map.put("property", m.getProperty());
        }
        if (m.getService() != null) {
            map.put("service", m.getService());
        }
        if (m.getEvent() != null) {
            map.put("event", m.getEvent());
        }
        return map;
    }

}
