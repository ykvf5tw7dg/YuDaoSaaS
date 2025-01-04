package cn.iocoder.yudao.module.member.controller.app.gift;

import cn.iocoder.yudao.framework.common.enums.UserTypeEnum;
import cn.iocoder.yudao.module.pay.api.wallet.dto.PayWalletAddBalanceReqDTO;
import cn.iocoder.yudao.module.pay.enums.wallet.PayWalletBizTypeEnum;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.time.LocalDateTime;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

import cn.iocoder.yudao.module.member.controller.admin.gift.vo.*;
import cn.iocoder.yudao.module.member.controller.app.gift.vo.*;
import cn.iocoder.yudao.module.member.dal.dataobject.gift.GiftDO;
import cn.iocoder.yudao.module.member.service.gift.MemberGiftService;
import cn.iocoder.yudao.module.pay.api.wallet.PayWalletApi;

import cn.iocoder.yudao.module.member.enums.gift.*;

@Tag(name = "用户 APP - 礼品卡")
@RestController
@RequestMapping("/member/gift")
@Validated
public class AppGiftController {

    @Resource
    private MemberGiftService giftService;

    @Resource
    private PayWalletApi payWalletApi;

    @PostMapping("/create")
    @Operation(summary = "创建礼品卡")
    public CommonResult<Long> createGift(@Valid @RequestBody AppGiftSaveReqVO createReqVO) {
        return success(giftService.createGift(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新礼品卡")
    public CommonResult<Boolean> updateGift(@Valid @RequestBody AppGiftSaveReqVO updateReqVO) {
        giftService.updateGift(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除礼品卡")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteGift(@RequestParam("id") Long id) {
        giftService.deleteGift(id);
        return success(true);
    }

    @GetMapping("/getCardActiveCount")
    @Operation(summary = "获取激活礼品卡数量")
    public CommonResult<Integer> getCardActiveCount() {
        Integer giftCount = giftService.getCardActiveCount(getLoginUserId(), MemberGiftCardStatusEnum.CARD_GET.getType());
        return success(giftCount);
    }

    @GetMapping("/getEmptyByKey")
    @Operation(summary = "检测空礼品卡")
    @Parameter(name = "key", description = "密钥", required = true, example = "ABCDABCDABCD")
    public CommonResult<AppGiftRespVO> getGift(@RequestParam("key") String key) {
        GiftDO gift = giftService.getEmptyGiftByKey(key);
        return success(BeanUtils.toBean(gift, AppGiftRespVO.class));
    }

    @GetMapping("/getActiveById")
    @Operation(summary = "检测空礼品卡")
    @Parameter(name = "id", description = "id", required = true, example = "ABCDABCDABCD")
    public CommonResult<AppGiftRespVO> getGift(@RequestParam("id") Long id) {
        GiftDO gift = giftService.getGiftById(id);
        if(gift == null || gift.getStatus() != MemberGiftCardStatusEnum.CARD_GET.getType().intValue()) {
            return success(null);
        }
        return success(BeanUtils.toBean(gift, AppGiftRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得礼品卡分页")
    public CommonResult<PageResult<AppGiftRespVO>> getGiftPage(@Valid GiftPageReqVO pageReqVO) {
        PageResult<GiftDO> pageResult = giftService.getGiftPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AppGiftRespVO.class));
    }

    @GetMapping("/pageMy")
    @Operation(summary = "获得礼品卡分页")
    public CommonResult<PageResult<AppGiftRespVO>> getMyGiftPage(@Valid AppGiftPageReqVO pageReqVO) {
        pageReqVO.setActiveUserId(getLoginUserId());
        PageResult<GiftDO> pageResult = giftService.getGiftPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, AppGiftRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出礼品卡 Excel")
    @ApiAccessLog(operateType = EXPORT)
    public void exportGiftExcel(@Valid AppGiftPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GiftDO> list = giftService.getGiftPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "礼品卡.xls", "数据", AppGiftRespVO.class,
                        BeanUtils.toBean(list, AppGiftRespVO.class));
    }

    @PutMapping("/update-gift-active-use")
    @Operation(summary = "空礼品卡绑定+充值")
    public CommonResult<Boolean> updateGiftActiveUse(@RequestParam("key") String key) {
        GiftDO gift = giftService.getEmptyGiftByKey(key);
        if(gift == null || gift.getStatus() != MemberGiftCardStatusEnum.CARD_EMPTY.getType().intValue()) {
            return success(false);
        }
        gift.setActiveUserId(getLoginUserId());
        gift.setUseUserId(getLoginUserId());
        gift.setActiveTime(LocalDateTime.now());
        gift.setUseTime(LocalDateTime.now());
        gift.setStatus(MemberGiftCardStatusEnum.CARD_USE.getType());
        gift.setTakeType(MemberGiftCardTakeTypeEnum.TAKE_TYPE_WORD.getType());
        giftService.updateGiftUse(gift);

        payWalletApi.addWalletBalance(new PayWalletAddBalanceReqDTO()
                .setUserId(getLoginUserId())
                .setUserType(UserTypeEnum.MEMBER.getValue())
                .setBizType(PayWalletBizTypeEnum.CARD_RECHARGE.getType())
                .setBizId(gift.getId().toString())
                .setPrice(gift.getPrice()));

        return success(true);
    }

    @PutMapping("/update-gift-active")
    @Operation(summary = "空礼品卡绑定")
    public CommonResult<Boolean> updateGiftActive(@RequestParam("key") String key) {
        GiftDO gift = giftService.getEmptyGiftByKey(key);
        if(gift == null || gift.getStatus() != MemberGiftCardStatusEnum.CARD_EMPTY.getType().intValue()) {
            return success(false);
        }
        gift.setActiveUserId(getLoginUserId());
        gift.setActiveTime(LocalDateTime.now());
        gift.setStatus(MemberGiftCardStatusEnum.CARD_GET.getType());
        gift.setTakeType(MemberGiftCardTakeTypeEnum.TAKE_TYPE_WORD.getType());
        giftService.updateGiftUse(gift);

        return success(true);
    }

    @PutMapping("/update-gift-use")
    @Operation(summary = "我的礼品卡充值")
    public CommonResult<Boolean> updateGiftUse(@RequestParam("id") Long id) {
        GiftDO gift = giftService.getGiftById(id);

        if(gift == null || gift.getStatus() != MemberGiftCardStatusEnum.CARD_GET.getType().intValue()) {
            return success(false);
        }
        gift.setStatus(MemberGiftCardStatusEnum.CARD_USE.getType());
        gift.setUseUserId(getLoginUserId());
        gift.setUseTime(LocalDateTime.now());
        giftService.updateGiftUse(gift);

        payWalletApi.addWalletBalance(new PayWalletAddBalanceReqDTO()
                .setUserId(getLoginUserId())
                .setUserType(UserTypeEnum.MEMBER.getValue())
                .setBizType(PayWalletBizTypeEnum.CARD_RECHARGE.getType())
                .setBizId(gift.getId().toString())
                .setPrice(gift.getPrice()));

        return success(true);
    }
}