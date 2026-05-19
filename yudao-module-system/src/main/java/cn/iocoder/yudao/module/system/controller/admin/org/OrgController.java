package cn.iocoder.yudao.module.system.controller.admin.org;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgListReqVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgRespVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgSaveReqVO;
import cn.iocoder.yudao.module.system.controller.admin.org.vo.org.OrgSimpleRespVO;
import cn.iocoder.yudao.module.system.dal.dataobject.org.OrgDO;
import cn.iocoder.yudao.module.system.service.org.OrgService;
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

@Tag(name = "管理后台 - 组织架构")
@RestController
@RequestMapping("/system/org")
@Validated
public class OrgController {

    @Resource
    private OrgService orgService;

    @PostMapping("create")
    @Operation(summary = "创建组织")
    @PreAuthorize("@ss.hasPermission('system:org:create')")
    public CommonResult<Long> createOrg(@Valid @RequestBody OrgSaveReqVO createReqVO) {
        return success(orgService.createOrg(createReqVO));
    }

    @PutMapping("update")
    @Operation(summary = "更新组织")
    @PreAuthorize("@ss.hasPermission('system:org:update')")
    public CommonResult<Boolean> updateOrg(@Valid @RequestBody OrgSaveReqVO updateReqVO) {
        orgService.updateOrg(updateReqVO);
        return success(true);
    }

    @DeleteMapping("delete")
    @Operation(summary = "删除组织")
    @Parameter(name = "id", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('system:org:delete')")
    public CommonResult<Boolean> deleteOrg(@RequestParam("id") Long id) {
        orgService.deleteOrg(id);
        return success(true);
    }

    @DeleteMapping("delete-list")
    @Operation(summary = "批量删除组织")
    @PreAuthorize("@ss.hasPermission('system:org:delete')")
    public CommonResult<Boolean> deleteOrgList(@RequestParam("ids") List<Long> ids) {
        orgService.deleteOrgList(ids);
        return success(true);
    }

    @GetMapping("list")
    @Operation(summary = "获取组织列表")
    @PreAuthorize("@ss.hasPermission('system:org:query')")
    public CommonResult<List<OrgRespVO>> getOrgList(OrgListReqVO reqVO) {
        return success(BeanUtils.toBean(orgService.getOrgList(reqVO), OrgRespVO.class));
    }

    @GetMapping(value = {"list-all-simple", "simple-list"})
    @Operation(summary = "获取组织精简信息列表")
    public CommonResult<List<OrgSimpleRespVO>> getSimpleOrgList() {
        OrgListReqVO reqVO = new OrgListReqVO();
        reqVO.setOrgStatus(CommonStatusEnum.ENABLE.getStatus());
        return success(BeanUtils.toBean(orgService.getOrgList(reqVO), OrgSimpleRespVO.class));
    }

    @GetMapping("get")
    @Operation(summary = "获得组织信息")
    @Parameter(name = "id", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('system:org:query')")
    public CommonResult<OrgRespVO> getOrg(@RequestParam("id") Long id) {
        OrgDO org = orgService.getOrg(id);
        return success(BeanUtils.toBean(org, OrgRespVO.class));
    }
}
