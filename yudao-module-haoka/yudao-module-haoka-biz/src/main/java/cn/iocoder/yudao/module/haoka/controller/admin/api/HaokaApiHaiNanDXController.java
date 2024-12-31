package cn.iocoder.yudao.module.haoka.controller.admin.api;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.haoka.api.ApiHaiNanDXService;
import cn.iocoder.yudao.module.haoka.api.hainandianxin.HaiNanDianXinApi;
import cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo.SuperiorApiLogSaveReqVO;
import com.mashape.unirest.http.exceptions.UnirestException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "API----------上游接口-------海南电信")
@RestController
@RequestMapping("/haoka/api/hainan-dx")
@Validated
public class HaokaApiHaiNanDXController {

    @Resource
    private ApiHaiNanDXService apiHaiNanDXService;

    @PermitAll
    @PostMapping("/qryNbrList")
    @Operation(summary = "海南电信-选号接口")
    public CommonResult<HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.QryNbrListResponse>>
    lianTongSelectNumber(@RequestBody HaiNanDianXinApi.QryNbrListRequest param) throws UnirestException {
        return success(apiHaiNanDXService.qryNbrList(new SuperiorApiLogSaveReqVO(), param));
    }

    @PostMapping("/fraudCheck")
    @Operation(summary = "海南电信-防诈校验接口")
    public CommonResult<HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.FraudCheckResponse>>
    fraudCheck(@RequestBody HaiNanDianXinApi.FraudCheckRequest param) throws UnirestException {
        return success(apiHaiNanDXService.fraudCheck(new SuperiorApiLogSaveReqVO(), param));
    }

    @PostMapping("/queryOrderInfo")
    @Operation(summary = "海南电信-订单信息查询接口")
    public CommonResult<HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.QueryOrderInfoResponse>>
    queryOrderInfo(@RequestBody HaiNanDianXinApi.QueryOrderInfoRequest param) throws UnirestException {
        return success(apiHaiNanDXService.queryOrderInfo(new SuperiorApiLogSaveReqVO(), param));
    }

    @PostMapping("/getLogisticsTrajectory")
    @Operation(summary = "海南电信-物流轨迹查询接口")
    public CommonResult<HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.GetLogisticsTrajectoryResponse>>
    getLogisticsTrajectory(@RequestBody HaiNanDianXinApi.GetLogisticsTrajectoryRequest param) throws UnirestException {
        return success(apiHaiNanDXService.getLogisticsTrajectory(new SuperiorApiLogSaveReqVO(), param));
    }

    @PostMapping("/synOrderInfo")
    @Operation(summary = "海南电信-号卡订单收敛接口")
    public CommonResult<HaiNanDianXinApi.HaiNanResponseInfo<HaiNanDianXinApi.SynOrderInfoResponse>>
    synOrderInfo(@RequestBody HaiNanDianXinApi.SynOrderInfoRequest param) throws UnirestException {
        return success(apiHaiNanDXService.synOrderInfo(new SuperiorApiLogSaveReqVO(), param));
    }
}
