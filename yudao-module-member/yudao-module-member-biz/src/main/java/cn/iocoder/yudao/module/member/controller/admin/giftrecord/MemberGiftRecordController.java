package cn.iocoder.yudao.module.member.controller.admin.giftrecord;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.member.controller.admin.giftrecord.vo.MemberGiftRecordPageReqVO;
import cn.iocoder.yudao.module.member.controller.admin.giftrecord.vo.MemberGiftRecordRespVO;
import cn.iocoder.yudao.module.member.convert.giftrecord.MemberGiftRecordConvert;
import cn.iocoder.yudao.module.member.dal.dataobject.giftrecord.MemberGiftRecordDO;
import cn.iocoder.yudao.module.member.dal.dataobject.user.MemberUserDO;
import cn.iocoder.yudao.module.member.service.giftrecord.MemberGiftRecordService;
import cn.iocoder.yudao.module.member.service.user.MemberUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;

@Tag(name = "管理后台 - 礼品卡记录")
@RestController
@RequestMapping("/member/gift/record")
@Validated
public class MemberGiftRecordController {

    @Resource
    private MemberGiftRecordService giftRecordService;

    @Resource
    private MemberUserService memberUserService;

    @GetMapping("/page")
    @Operation(summary = "获得用户礼品卡记录记录分页")
    @PreAuthorize("@ss.hasPermission('gift:record:query')")
    public CommonResult<PageResult<MemberGiftRecordRespVO>> getGiftRecordPage(@Valid MemberGiftRecordPageReqVO pageVO) {
        // 执行分页查询
        PageResult<MemberGiftRecordDO> pageResult = giftRecordService.getGiftRecordPage(pageVO);
        if (CollectionUtils.isEmpty(pageResult.getList())) {
            return success(PageResult.empty(pageResult.getTotal()));
        }

        // 拼接结果返回
        List<MemberUserDO> users = memberUserService.getUserList(
                convertSet(pageResult.getList(), MemberGiftRecordDO::getUserId));
        return success(MemberGiftRecordConvert.INSTANCE.convertPage(pageResult, users));
    }

}