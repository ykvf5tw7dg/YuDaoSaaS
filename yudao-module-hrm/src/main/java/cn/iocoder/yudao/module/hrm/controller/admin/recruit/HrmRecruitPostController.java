package cn.iocoder.yudao.module.hrm.controller.admin.recruit;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostSimpleRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.post.HrmRecruitPostStatusReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.HrmRecruitStatusCountRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostDO;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitPostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 招聘职位")
@RestController
@RequestMapping("/hrm/recruit-post")
@Validated
public class HrmRecruitPostController {

    @Resource
    private HrmRecruitPostService recruitPostService;

    @PostMapping("/create")
    @Operation(summary = "创建招聘职位")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-post:create')")
    public CommonResult<Long> createRecruitPost(@Valid @RequestBody HrmRecruitPostSaveReqVO createReqVO) {
        return success(recruitPostService.createRecruitPost(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "修改招聘职位")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-post:update')")
    public CommonResult<Boolean> updateRecruitPost(@Valid @RequestBody HrmRecruitPostSaveReqVO updateReqVO) {
        recruitPostService.updateRecruitPost(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-status")
    @Operation(summary = "修改招聘职位状态")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-post:update')")
    public CommonResult<Boolean> updateRecruitPostStatus(@Valid @RequestBody HrmRecruitPostStatusReqVO reqVO) {
        recruitPostService.updateRecruitPostStatus(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除招聘职位")
    @Parameter(name = "id", description = "招聘职位编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-post:delete')")
    public CommonResult<Boolean> deleteRecruitPost(@RequestParam("id") Long id) {
        recruitPostService.deleteRecruitPost(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得招聘职位")
    @Parameter(name = "id", description = "招聘职位编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-post:query')")
    public CommonResult<HrmRecruitPostRespVO> getRecruitPost(@RequestParam("id") Long id) {
        HrmRecruitPostDO recruitPost = recruitPostService.getRecruitPost(id);
        return success(BeanUtils.toBean(recruitPost, HrmRecruitPostRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得招聘职位分页")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-post:query')")
    public CommonResult<PageResult<HrmRecruitPostRespVO>> getRecruitPostPage(@Validated HrmRecruitPostPageReqVO pageReqVO) {
        PageResult<HrmRecruitPostDO> pageResult = recruitPostService.getRecruitPostPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, HrmRecruitPostRespVO.class));
    }

    @GetMapping("/simple-list")
    @Operation(summary = "获得招聘职位精简列表")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-post:query')")
    public CommonResult<List<HrmRecruitPostSimpleRespVO>> getRecruitPostSimpleList() {
        return success(BeanUtils.toBean(recruitPostService.getRecruitPostSimpleList(), HrmRecruitPostSimpleRespVO.class));
    }

    @GetMapping("/status-count")
    @Operation(summary = "获得招聘职位状态数量")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-post:query')")
    public CommonResult<List<HrmRecruitStatusCountRespVO>> getRecruitPostStatusCount() {
        return success(recruitPostService.getRecruitPostStatusCount());
    }

}
