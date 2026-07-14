package cn.iocoder.yudao.module.hrm.controller.admin.recruit;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateBatchChannelReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateBatchPostReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateBatchStatusReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateChannelReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEliminateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEntryReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePostReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateStatusReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.HrmRecruitStatusCountRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitCandidateDO;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitCandidateService;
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

@Tag(name = "管理后台 - HRM 招聘候选人")
@RestController
@RequestMapping("/hrm/recruit-candidate")
@Validated
public class HrmRecruitCandidateController {

    @Resource
    private HrmRecruitCandidateService recruitCandidateService;

    @PostMapping("/create")
    @Operation(summary = "创建招聘候选人")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:create')")
    public CommonResult<Long> createRecruitCandidate(@Valid @RequestBody HrmRecruitCandidateSaveReqVO createReqVO) {
        return success(recruitCandidateService.createRecruitCandidate(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "修改招聘候选人")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidate(@Valid @RequestBody HrmRecruitCandidateSaveReqVO updateReqVO) {
        recruitCandidateService.updateRecruitCandidate(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-status")
    @Operation(summary = "修改招聘候选人状态")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidateStatus(@Valid @RequestBody HrmRecruitCandidateStatusReqVO reqVO) {
        recruitCandidateService.updateRecruitCandidateStatus(reqVO);
        return success(true);
    }

    @PutMapping("/batch-update-status")
    @Operation(summary = "批量修改招聘候选人状态")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> batchUpdateRecruitCandidateStatus(
            @Valid @RequestBody HrmRecruitCandidateBatchStatusReqVO reqVO) {
        recruitCandidateService.batchUpdateRecruitCandidateStatus(reqVO);
        return success(true);
    }

    @PutMapping("/update-post")
    @Operation(summary = "修改招聘候选人应聘职位")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidatePost(@Valid @RequestBody HrmRecruitCandidatePostReqVO reqVO) {
        recruitCandidateService.updateRecruitCandidatePost(reqVO);
        return success(true);
    }

    @PutMapping("/batch-update-post")
    @Operation(summary = "批量修改招聘候选人应聘职位")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> batchUpdateRecruitCandidatePost(
            @Valid @RequestBody HrmRecruitCandidateBatchPostReqVO reqVO) {
        recruitCandidateService.batchUpdateRecruitCandidatePost(reqVO);
        return success(true);
    }

    @PutMapping("/update-channel")
    @Operation(summary = "修改招聘候选人渠道")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidateChannel(@Valid @RequestBody HrmRecruitCandidateChannelReqVO reqVO) {
        recruitCandidateService.updateRecruitCandidateChannel(reqVO);
        return success(true);
    }

    @PutMapping("/batch-update-channel")
    @Operation(summary = "批量修改招聘候选人渠道")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> batchUpdateRecruitCandidateChannel(
            @Valid @RequestBody HrmRecruitCandidateBatchChannelReqVO reqVO) {
        recruitCandidateService.batchUpdateRecruitCandidateChannel(reqVO);
        return success(true);
    }

    @PutMapping("/eliminate")
    @Operation(summary = "淘汰招聘候选人")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> eliminateRecruitCandidate(@Valid @RequestBody HrmRecruitCandidateEliminateReqVO reqVO) {
        recruitCandidateService.eliminateRecruitCandidate(reqVO);
        return success(true);
    }

    @PostMapping("/convert-employee")
    @Operation(summary = "候选人转员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Long> convertRecruitCandidateToEmployee(@Valid @RequestBody HrmRecruitCandidateEntryReqVO reqVO) {
        return success(recruitCandidateService.convertRecruitCandidateToEmployee(reqVO));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除招聘候选人")
    @Parameter(name = "id", description = "候选人编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:delete')")
    public CommonResult<Boolean> deleteRecruitCandidate(@RequestParam("id") Long id) {
        recruitCandidateService.deleteRecruitCandidate(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除招聘候选人")
    @Parameter(name = "ids", description = "候选人编号列表", required = true)
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:delete')")
    public CommonResult<Boolean> deleteRecruitCandidateList(@RequestParam("ids") List<Long> ids) {
        recruitCandidateService.deleteRecruitCandidateList(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得招聘候选人")
    @Parameter(name = "id", description = "候选人编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:query')")
    public CommonResult<HrmRecruitCandidateRespVO> getRecruitCandidate(@RequestParam("id") Long id) {
        HrmRecruitCandidateDO recruitCandidate = recruitCandidateService.getRecruitCandidate(id);
        return success(BeanUtils.toBean(recruitCandidate, HrmRecruitCandidateRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得招聘候选人分页")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:query')")
    public CommonResult<PageResult<HrmRecruitCandidateRespVO>> getRecruitCandidatePage(@Validated HrmRecruitCandidatePageReqVO pageReqVO) {
        PageResult<HrmRecruitCandidateDO> pageResult = recruitCandidateService.getRecruitCandidatePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, HrmRecruitCandidateRespVO.class));
    }

    @GetMapping("/clean-ids")
    @Operation(summary = "获得待清理候选人编号")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:query')")
    public CommonResult<List<Long>> getCleanRecruitCandidateIds(@RequestParam("status") Integer status,
                                                                @RequestParam("days") Integer days) {
        return success(recruitCandidateService.getCleanRecruitCandidateIds(status, days));
    }

    @GetMapping("/status-count")
    @Operation(summary = "获得候选人状态数量")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:query')")
    public CommonResult<List<HrmRecruitStatusCountRespVO>> getRecruitCandidateStatusCount() {
        return success(recruitCandidateService.getRecruitCandidateStatusCount());
    }

}
