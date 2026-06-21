package cn.iocoder.yudao.module.shop.controller.admin.point;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopPointRulePageReqVO;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopPointRuleRespVO;
import cn.iocoder.yudao.module.shop.controller.admin.point.vo.ShopPointRuleSaveReqVO;
import cn.iocoder.yudao.module.shop.dal.dataobject.point.ShopPointRuleDO;
import cn.iocoder.yudao.module.shop.service.point.ShopPointRuleService;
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

@Tag(name = "管理后台 - Shop 积分规则")
@RestController
@RequestMapping("/shop/point-rule")
@Validated
public class ShopPointRuleController {

    @Resource
    private ShopPointRuleService pointRuleService;

    @PostMapping("/create")
    @Operation(summary = "创建积分规则")
    @PreAuthorize("@ss.hasPermission('shop:point-rule:create')")
    public CommonResult<Long> createPointRule(@Valid @RequestBody ShopPointRuleSaveReqVO createReqVO) {
        return success(pointRuleService.createPointRule(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "修改积分规则")
    @PreAuthorize("@ss.hasPermission('shop:point-rule:update')")
    public CommonResult<Boolean> updatePointRule(@Valid @RequestBody ShopPointRuleSaveReqVO updateReqVO) {
        pointRuleService.updatePointRule(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除积分规则")
    @Parameter(name = "id", description = "积分规则编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:point-rule:delete')")
    public CommonResult<Boolean> deletePointRule(@RequestParam("id") Long id) {
        pointRuleService.deletePointRule(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除积分规则")
    @Parameter(name = "ids", description = "积分规则编号列表", required = true)
    @PreAuthorize("@ss.hasPermission('shop:point-rule:delete')")
    public CommonResult<Boolean> deletePointRuleList(@RequestParam("ids") List<Long> ids) {
        pointRuleService.deletePointRuleList(ids);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取积分规则分页")
    @PreAuthorize("@ss.hasPermission('shop:point-rule:query')")
    public CommonResult<PageResult<ShopPointRuleRespVO>> getPointRulePage(@Validated ShopPointRulePageReqVO pageReqVO) {
        PageResult<ShopPointRuleDO> pageResult = pointRuleService.getPointRulePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ShopPointRuleRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得积分规则")
    @Parameter(name = "id", description = "积分规则编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('shop:point-rule:query')")
    public CommonResult<ShopPointRuleRespVO> getPointRule(@RequestParam("id") Long id) {
        ShopPointRuleDO pointRule = pointRuleService.getPointRule(id);
        return success(BeanUtils.toBean(pointRule, ShopPointRuleRespVO.class));
    }

}
