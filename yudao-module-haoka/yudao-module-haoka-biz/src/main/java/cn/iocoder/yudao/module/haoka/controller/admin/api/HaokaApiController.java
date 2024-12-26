package cn.iocoder.yudao.module.haoka.controller.admin.api;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.haoka.api.HaokaAllSuperiorApiService;
import cn.iocoder.yudao.module.haoka.api.liantong.model.ZopResponse;
import cn.iocoder.yudao.module.haoka.api.liantong.model.request.KingNumSelectRequest;
import cn.iocoder.yudao.module.haoka.api.liantong.model.response.KingNumSelectResponse;
import cn.iocoder.yudao.module.haoka.controller.admin.demo.vo.HaokaDemoPageReqVO;
import cn.iocoder.yudao.module.haoka.controller.admin.demo.vo.HaokaDemoRespVO;
import cn.iocoder.yudao.module.haoka.controller.admin.demo.vo.HaokaDemoSaveReqVO;
import cn.iocoder.yudao.module.haoka.dal.dataobject.demo.HaokaDemoDO;
import cn.iocoder.yudao.module.haoka.service.demo.HaokaDemoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "上游接口")
@RestController
@RequestMapping("/haoka/api")
@Validated
public class HaokaApiController {

    @Resource
    private HaokaAllSuperiorApiService haokaAllSuperiorApiService;

    @PostMapping("/lian-tong/select-number")
    @Operation(summary = "联通选号接口")
    public CommonResult<KingNumSelectResponse> lianTongSelectNumber(@RequestBody KingNumSelectRequest kingNumSelectRequest) {
        KingNumSelectResponse zopResponse = haokaAllSuperiorApiService.lianTongSelectNumber(kingNumSelectRequest);
        return success(zopResponse);
    }

}
