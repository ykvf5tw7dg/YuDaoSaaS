package cn.iocoder.yudao.module.haoka.controller.admin.api;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.haoka.api.ApiHuNanDXService;
import cn.iocoder.yudao.module.haoka.api.hunandianxin.HaiNanDxInfo;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "API---上游接口---湖南电信")
@RestController
@RequestMapping("/haoka/api/hunan-dx")
@Validated
public class HaokaHuNanDXController {

    @Resource
    private ApiHuNanDXService apiHuNanDXService;

//    @PostMapping("/checkInternetCardQualification")
//    @Operation(summary = "湖南电信-校验互联网卡下单资格")
//    public CommonResult<HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.InternetCardQualificationResp>>
//    checkInternetCardQualification(@RequestBody HaiNanDxInfo.InternetCardQualificationParam param) throws Exception {
//        return success(apiHuNanDXService.checkInternetCardQualification(new SuperiorApiLogSaveReqVO(), param));
//    }
//
//    @PostMapping("/syncOrder")
//    @Operation(summary = "湖南电信-同步订单信息")
//    public CommonResult<HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SyncOrderResp>>
//    syncOrder(@RequestBody HaiNanDxInfo.SyncOrderParam param) throws Exception {
//        return success(apiHuNanDXService.syncOrder(new SuperiorApiLogSaveReqVO(), param));
//    }

//    @PostMapping("/queryOrder")
//    @Operation(summary = "湖南电信-查询订单详情")
//    public CommonResult<HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryOrderResp>>
//    queryOrder(@RequestBody HaiNanDxInfo.QueryOrderParam param) throws Exception {
//        return success(apiHuNanDXService.queryOrder(new SuperiorApiLogSaveReqVO(), param));
//    }

//    @PostMapping("/sendSmsCode")
//    @Operation(summary = "湖南电信-发送短信验证码")
//    public CommonResult<HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.SendSmsCodeResp>>
//    sendSmsCode(@RequestBody HaiNanDxInfo.SendSmsCodeParam param) throws Exception {
//        return success(apiHuNanDXService.sendSmsCode(new SuperiorApiLogSaveReqVO(), param));
//    }

//    @PostMapping("/verifySmsCode")
//    @Operation(summary = "湖南电信-验证短信验证码")
//    public CommonResult<HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.VerifySmsCodeResp>>
//    verifySmsCode(@RequestBody HaiNanDxInfo.VerifySmsCodeParam param) throws Exception {
//        return success(apiHuNanDXService.verifySmsCode(new SuperiorApiLogSaveReqVO(), param));
//    }

    @PermitAll
    @PostMapping("/queryPhoneNumber")
    @Operation(summary = "湖南电信-查询号码")
    public CommonResult<HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.QueryPhoneNumberResp>>
    queryPhoneNumber(@RequestBody HaiNanDxInfo.NeedSignQueryParam<HaiNanDxInfo.QueryPhoneNumberParam> param) throws Exception {
        return success(apiHuNanDXService.queryPhoneNumber(new SuperiorApiLogSaveReqVO(),param.getData().getHaokaSuperiorApiId(), param));
    }

//    @PostMapping("/possessPhoneNumber")
//    @Operation(summary = "湖南电信-占用号码")
//    public CommonResult<HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.PossessPhoneNumberResp>>
//    possessPhoneNumber(@RequestBody HaiNanDxInfo.NeedSignQueryParam<HaiNanDxInfo.PossessPhoneNumberParam>  param) throws Exception {
//        return success(apiHuNanDXService.possessPhoneNumber(new SuperiorApiLogSaveReqVO(),param));
//    }

//    @PostMapping("/checkBlackList")
//    @Operation(summary = "湖南电信-检查黑名单")
//    public CommonResult<HaiNanDxInfo.ResponseInfo<HaiNanDxInfo.BlackListCheckResp>>
//    checkBlackList(@RequestBody HaiNanDxInfo.BlackListCheckParam param) throws Exception {
//        return success(apiHuNanDXService.checkBlackList(new SuperiorApiLogSaveReqVO(),param));
//    }
}
