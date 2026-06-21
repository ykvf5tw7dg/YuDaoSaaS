package cn.iocoder.yudao.module.shop.controller.admin.member;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberPointAdjustReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.member.vo.ShopMemberSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.member.ShopMemberDO;
import cn.iocoder.yudao.module.shop.service.member.ShopMemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Shop 会员")
@RestController
@RequestMapping("/shop/member")
@Validated
public class ShopMemberController {

    @Resource
    private ShopMemberService memberService;

    @PostMapping("/create")
    @Operation(summary = "创建会员")
    @PreAuthorize("@ss.hasPermission('shop:member:create')")
    public CommonResult<Long> createMember(@Valid @RequestBody ShopMemberSaveReqVO createReqVO) {
        return success(memberService.createMember(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "修改会员")
    @PreAuthorize("@ss.hasPermission('shop:member:update')")
    public CommonResult<Boolean> updateMember(@Valid @RequestBody ShopMemberSaveReqVO updateReqVO) {
        memberService.updateMember(updateReqVO);
        return success(true);
    }

    @PostMapping("/adjust-point")
    @Operation(summary = "手动调整会员积分")
    @PreAuthorize("@ss.hasPermission('shop:member:update')")
    public CommonResult<Boolean> adjustMemberPoint(@Valid @RequestBody ShopMemberPointAdjustReqVO adjustReqVO) {
        memberService.adjustMemberPoint(adjustReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除会员")
    @Parameter(name = "id", description = "会员编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:member:delete')")
    public CommonResult<Boolean> deleteMember(@RequestParam("id") Long id) {
        memberService.deleteMember(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除会员")
    @Parameter(name = "ids", description = "会员编号列表", required = true)
    @PreAuthorize("@ss.hasPermission('shop:member:delete')")
    public CommonResult<Boolean> deleteMemberList(@RequestParam("ids") List<Long> ids) {
        memberService.deleteMemberList(ids);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取会员分页")
    @PreAuthorize("@ss.hasPermission('shop:member:query')")
    public CommonResult<PageResult<ShopMemberRespVO>> getMemberPage(@Validated ShopMemberPageReqVO pageReqVO) {
        PageResult<ShopMemberDO> pageResult = memberService.getMemberPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopMemberRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得会员")
    @Parameter(name = "id", description = "会员编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:member:query')")
    public CommonResult<ShopMemberRespVO> getMember(@RequestParam("id") Long id) {
        ShopMemberDO member = memberService.getMember(id);
        return success(BeanUtils.toBean(member, ShopMemberRespVO.class));
    }

}
