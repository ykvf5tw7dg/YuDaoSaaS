package cn.iocoder.yudao.module.member.controller.admin.gift;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.*;
import jakarta.servlet.http.*;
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

import cn.iocoder.yudao.module.member.controller.admin.gift.vo.*;
import cn.iocoder.yudao.module.member.dal.dataobject.gift.GiftDO;
import cn.iocoder.yudao.module.member.service.gift.MemberGiftService;

@Tag(name = "管理后台 - 礼品卡")
@RestController
@RequestMapping("/member/gift")
@Validated
public class GiftController {

    @Resource
    private MemberGiftService giftService;

//    @PostMapping("/create")
//    @Operation(summary = "创建礼品卡")
//    @PreAuthorize("@ss.hasPermission('member:gift:create')")
//    public CommonResult<Long> createGift(@Valid @RequestBody GiftSaveReqVO createReqVO) {
//        return success(giftService.createGift(createReqVO));
//    }
//
//    @PutMapping("/update")
//    @Operation(summary = "更新礼品卡")
//    @PreAuthorize("@ss.hasPermission('member:gift:update')")
//    public CommonResult<Boolean> updateGift(@Valid @RequestBody GiftSaveReqVO updateReqVO) {
//        giftService.updateGift(updateReqVO);
//        return success(true);
//    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除礼品卡")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('member:gift:delete')")
    public CommonResult<Boolean> deleteGift(@RequestParam("id") Long id) {
        giftService.deleteGift(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获得礼品卡分页")
    @PreAuthorize("@ss.hasPermission('member:gift:query')")
    public CommonResult<PageResult<GiftRespVO>> getGiftPage(@Valid GiftPageReqVO pageReqVO) {
        PageResult<GiftDO> pageResult = giftService.getGiftPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, GiftRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出礼品卡 Excel")
    @PreAuthorize("@ss.hasPermission('member:gift:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportGiftExcel(@Valid GiftPageReqVO pageReqVO,
                                HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<GiftDO> list = giftService.getGiftPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "礼品卡.xls", "数据", GiftRespVO.class,
                BeanUtils.toBean(list, GiftRespVO.class));
    }

}