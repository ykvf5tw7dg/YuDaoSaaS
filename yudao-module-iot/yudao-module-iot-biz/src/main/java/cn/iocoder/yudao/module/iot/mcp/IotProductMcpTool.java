package cn.iocoder.yudao.module.iot.mcp;

import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.iot.controller.admin.product.vo.product.IotProductPageReqVO;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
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
 * IoT 产品信息 MCP 工具：产品列表、产品详情
 */
@Component
public class IotProductMcpTool {

    @Resource
    private IotProductService productService;

    // TODO @AI: 是否可以考虑使用 Spring 的 @Autowired 注解来注入？为什么不能使用@Resource？
    private IotProductService getProductService() {
        if (productService != null) return productService;
        return SpringUtil.getBean(IotProductService.class);
    }

    private Map<String, Object> productToMap(IotProductDO p) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", p.getId());
        m.put("name", p.getName());
        m.put("productKey", p.getProductKey());
        m.put("deviceType", p.getDeviceType());
        m.put("status", p.getStatus());
        m.put("description", p.getDescription());
        m.put("categoryId", p.getCategoryId());
        m.put("registerEnabled", p.getRegisterEnabled());
        m.put("createTime", p.getCreateTime());
        return m;
    }

    // TODO @AI: 分页默认值（pageNo/pageSize）与 IotDeviceMcpTool、IotAlertMcpTool 重复，可抽公共方法或基类
    @Tool(name = "iot_get_product_list", description = "分页查询产品列表。入参：pageNo、pageSize（可选）；name、productKey（可选，模糊）。返回 total 与 list（id、name、productKey、deviceType、status、createTime 等）。")
    public String getProductList(Integer pageNo, Integer pageSize, String name, String productKey) {
        return TenantUtils.executeIgnore((Callable<String>) () -> {
            IotProductPageReqVO req = new IotProductPageReqVO();
            req.setPageNo(pageNo != null && pageNo > 0 ? pageNo : 1);
            req.setPageSize(pageSize != null && pageSize > 0 && pageSize <= 100 ? pageSize : 10);
            if (StringUtils.hasText(name)) req.setName(name.trim());
            if (StringUtils.hasText(productKey)) req.setProductKey(productKey.trim());
            PageResult<IotProductDO> page = getProductService().getProductPage(req);
            List<Map<String, Object>> list = page.getList().stream().map(this::productToMap).collect(Collectors.toList());
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("total", page.getTotal());
            result.put("list", list);
            return JsonUtils.toJsonString(result);
        });
    }

    @Tool(name = "iot_get_product", description = "查询单个产品详情。入参：productId（Long）或 productKey（String）二选一。返回产品元信息（id、name、productKey、deviceType、status 等，不含密钥）。")
    public String getProduct(Long productId, String productKey) {
        return TenantUtils.executeIgnore((Callable<String>) () -> {
            IotProductDO p = null;
            if (productId != null) {
                p = getProductService().getProduct(productId);
            } else if (StringUtils.hasText(productKey)) {
                p = getProductService().getProductByProductKey(productKey.trim());
            }
            if (p == null) {
                return JsonUtils.toJsonString(Map.of("error", "product_not_found", "hint", "请提供 productId 或 productKey，并确保产品存在"));
            }
            return JsonUtils.toJsonString(productToMap(p));
        });
    }
}
