package cn.iocoder.yudao.module.member.controller.app.giftrecord;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.member.controller.app.giftrecord.vo.AppMemberGiftRecordPageReqVO;
import cn.iocoder.yudao.module.member.controller.app.giftrecord.vo.AppMemberGiftRecordRespVO;
import cn.iocoder.yudao.module.member.dal.dataobject.giftrecord.MemberGiftRecordDO;
import cn.iocoder.yudao.module.member.service.giftrecord.MemberGiftRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "用户 App - 礼品卡记录")
@RestController
@RequestMapping("/member/gift/record")
@Validated
public class AppMemberGiftRecordController {

    @Resource
    private MemberGiftRecordService giftRecordService;

    @GetMapping("/page")
    @Operation(summary = "获得用户余额记录分页")
    public CommonResult<PageResult<AppMemberGiftRecordRespVO>> getGiftRecordPage(
            @Valid AppMemberGiftRecordPageReqVO pageReqVO) {
        PageResult<MemberGiftRecordDO> pageResult = giftRecordService.getGiftRecordPage(getLoginUserId(), pageReqVO);
        return success(BeanUtils.toBean(pageResult, AppMemberGiftRecordRespVO.class));
    }

//    @GetMapping("/get-summary")
//    @Operation(summary = "获得流水统计")
//    @Parameter(name = "times", description = "时间段", required = true)
//    public CommonResult<AppMemberGiftRecordSummaryRespVO> getWalletTransactionSummary(
//            @RequestParam("createTime") @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND) LocalDateTime[] createTime) {
//        AppMemberGiftRecordSummaryRespVO summary = giftRecordService.getWalletTransactionSummary(
//                getLoginUserId(), UserTypeEnum.MEMBER.getValue(), createTime);
//        return success(summary);
//    }
}
