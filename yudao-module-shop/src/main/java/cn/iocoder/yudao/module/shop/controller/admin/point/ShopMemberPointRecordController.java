package cn.iocoder.yudao.module.shop.controller.admin.point;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopMemberPointRecordPageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopMemberPointRecordRespVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopMemberPointRecordDO;
import cn.iocoder.yudao.module.shop.service.point.ShopMemberPointRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - Shop 会员积分流水")
@RestController
@RequestMapping("/shop/member-point-record")
@Validated
public class ShopMemberPointRecordController {

    @Resource
    private ShopMemberPointRecordService memberPointRecordService;

    @GetMapping("/page")
    @Operation(summary = "获取会员积分流水分页")
    @PreAuthorize("@ss.hasPermission('shop:member-point-record:query')")
    public CommonResult<PageResult<ShopMemberPointRecordRespVO>> getMemberPointRecordPage(
            @Validated ShopMemberPointRecordPageReqVO pageReqVO) {
        PageResult<ShopMemberPointRecordDO> pageResult = memberPointRecordService.getMemberPointRecordPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopMemberPointRecordRespVO.class));
    }

}
