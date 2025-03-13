package cn.iocoder.yudao.module.haoka.controller.admin.api;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.haoka.api.ApiLianTongService;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongArea;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongAreaUtils;
import cn.iocoder.yudao.module.haoka.api.liantong.area.LianTongAreaVo;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.*;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@PermitAll
@Tag(name = "API---上游接口---联通-集团")
@RestController
@RequestMapping("/haoka/api/lian-tong")
@Validated
public class HaokaApiLianTongController {

    @Resource
    private ApiLianTongService haokaAllSuperiorApiService;

    @PermitAll
    @PostMapping("/select-number")
    @Operation(summary = "联通选号接口")
    public CommonResult<KingNumSelectResponse> lianTongSelectNumber(@RequestBody KingNumSelectRequest kingNumSelectRequest) {
        KingNumSelectResponse zopResponse = haokaAllSuperiorApiService.lianTongSelectNumber(kingNumSelectRequest.getHaokaSuperiorApiId(),kingNumSelectRequest);
        return success(zopResponse);
    }


    @PermitAll
    @PostMapping("/upload-request")
    @Operation(summary = "资源上传接口")
    public CommonResult<KingResourceUploadResponse> lianTongUploadRequest(@RequestBody KingResourceUploadRequest request) {
        return success(haokaAllSuperiorApiService.lianTongUploadRequest(request.getHaokaSuperiorApiId(), request));
    }

//    @PermitAll
//
//    @PostMapping("/zhan-hao")
//    @Operation(summary = "联通占号接口")
//    public CommonResult<KingNumStateChangeResponse> lianTongZhanHao(@RequestBody KingNumStateChangeRequest request) {
//        KingNumStateChangeResponse response = haokaAllSuperiorApiService.lianTongZhanHao(request);
//        return success(response);
//    }

//    @PermitAll
//    @PostMapping("/submit-user-info")
//    @Operation(summary = "联通资料提交接口")
//    public CommonResult<KingIdentityCustV2Response> lianTongSubmitUserInfo(@RequestBody KingIdentityCustV2Request request) {
//        KingIdentityCustV2Response response = haokaAllSuperiorApiService.lianTongSubmitUserInfo(request);
//        return success(response);
//    }
//
//    @PostMapping("/order-sync-v2")
//    @Operation(summary = "联通订单同步接口")
//    public CommonResult<KingOrderSyncResponse> lianTongOrderSyncV2(@RequestBody KingOrderSyncV2Request request) {
//        KingOrderSyncResponse response = haokaAllSuperiorApiService.lianTongOrderSyncV2(request);
//        return success(response);
//    }
//
//    @GetMapping("/message-get")
//    @Operation(summary = "联通消息获取接口")
//    public CommonResult<KingMessageGetResponse> lianTongMessageGet(@RequestParam String type) {
//        KingMessageGetResponse response = haokaAllSuperiorApiService.lianTongMessageGet(type);
//        return success(response);
//    }
//
//    @PostMapping("/message-del")
//    @Operation(summary = "联通消息删除接口")
//    public CommonResult<KingMessageDelResponse> lianTongMessageDel(@RequestParam String type, @RequestParam String megIds) {
//        KingMessageDelResponse response = haokaAllSuperiorApiService.lianTongMessageDel(type, megIds);
//        return success(response);
//    }
//
//    @PostMapping("/pre-order-sync")
//    @Operation(summary = "联通意向单同步接口")
//    public CommonResult<KingPreOrderSyncResponse> lianTongPreOrderSync(@RequestBody KingPreOrderSyncRequest request) {
//        KingPreOrderSyncResponse response = haokaAllSuperiorApiService.lianTongPreOrderSync(request);
//        return success(response);
//    }
//
//    @PermitAll
//    @PostMapping("/post-info-query")
//    @Operation(summary = "联通收货地址和号码信息查询接口")
//    public CommonResult<KingPostInfoResponse> lianTongPostInfoQuery(@RequestBody KingPostInfoRequest request) {
//        KingPostInfoResponse response = haokaAllSuperiorApiService.lianTongPostInfoQuery(request);
//        return success(response);
//    }
//
//    @PermitAll
//    @PostMapping("/token-select-number")
//    @Operation(summary = "联通token选号接口")
//    public CommonResult<KingNumSelectResponse> lianTongTokenSelectNumber(@RequestBody KingNumTokenSelectRequest request) {
//        KingNumSelectResponse response = haokaAllSuperiorApiService.lianTongTokenSelectNumber(request);
//        return success(response);
//    }
//
//    @PermitAll
//    @PostMapping("/select-area")
//    @Operation(summary = "联通-地址-归属地查询")
//    public CommonResult<List<LianTongAreaVo>> lianTongAreaInfo(@RequestParam(required = false, defaultValue = "1") String code) {
//        LianTongArea area = LianTongAreaUtils.getArea(code);
//        return success(BeanUtils.toBean(area.getChildren(), LianTongAreaVo.class));
//    }
}
