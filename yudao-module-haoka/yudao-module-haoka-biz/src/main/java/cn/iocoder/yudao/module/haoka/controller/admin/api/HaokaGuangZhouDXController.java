package cn.iocoder.yudao.module.haoka.controller.admin.api;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.haoka.api.ApiGuangZhouDXService;
import cn.iocoder.yudao.module.haoka.api.guangdong.GdOrderCreateRequestParam;
import cn.iocoder.yudao.module.haoka.api.guangdong.inner.GdOrderQueryRequestParam;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "API---上游接口---广州电信")
@RestController
@RequestMapping("/haoka/api/guangzhou-dx")
@Validated
public class HaokaGuangZhouDXController {

    @Resource
    private ApiGuangZhouDXService apiGuangZhouDXService;

//    @PostMapping("/createOrder")
//    @Operation(summary = "广州电信-创建订单接口")
//    public CommonResult<String> createOrder(@RequestBody GdOrderCreateRequestParam param) throws Exception {
//        return success(apiGuangZhouDXService.createOrder(null, param));
//    }

//    @PostMapping("/queryOrder")
//    @Operation(summary = "广州电信-查询订单接口")
//    public CommonResult<String> queryOrder(@RequestBody GdOrderQueryRequestParam param) throws Exception {
//        return success(apiGuangZhouDXService.queryOrder(null,param));
//    }
}
