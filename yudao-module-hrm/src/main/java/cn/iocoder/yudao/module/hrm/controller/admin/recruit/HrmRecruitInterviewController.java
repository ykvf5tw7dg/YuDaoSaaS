package cn.iocoder.yudao.module.hrm.controller.admin.recruit;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview.HrmRecruitInterviewBatchCreateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview.HrmRecruitInterviewRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview.HrmRecruitInterviewResultReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview.HrmRecruitInterviewSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitInterviewDO;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitInterviewService;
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

@Tag(name = "管理后台 - HRM 招聘面试")
@RestController
@RequestMapping("/hrm/recruit-interview")
@Validated
public class HrmRecruitInterviewController {

    @Resource
    private HrmRecruitInterviewService recruitInterviewService;

    @PostMapping("/create")
    @Operation(summary = "创建招聘面试")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-interview:create')")
    public CommonResult<Long> createRecruitInterview(@Valid @RequestBody HrmRecruitInterviewSaveReqVO createReqVO) {
        return success(recruitInterviewService.createRecruitInterview(createReqVO));
    }

    @PostMapping("/batch-create")
    @Operation(summary = "批量创建招聘面试")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-interview:create')")
    public CommonResult<List<Long>> batchCreateRecruitInterview(
            @Valid @RequestBody HrmRecruitInterviewBatchCreateReqVO createReqVO) {
        return success(recruitInterviewService.createRecruitInterviewList(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "修改招聘面试")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-interview:update')")
    public CommonResult<Boolean> updateRecruitInterview(@Valid @RequestBody HrmRecruitInterviewSaveReqVO updateReqVO) {
        recruitInterviewService.updateRecruitInterview(updateReqVO);
        return success(true);
    }

    @PutMapping("/set-result")
    @Operation(summary = "设置招聘面试结果")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-interview:update')")
    public CommonResult<Boolean> setRecruitInterviewResult(@Valid @RequestBody HrmRecruitInterviewResultReqVO reqVO) {
        recruitInterviewService.setRecruitInterviewResult(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除招聘面试")
    @Parameter(name = "id", description = "面试编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-interview:delete')")
    public CommonResult<Boolean> deleteRecruitInterview(@RequestParam("id") Long id) {
        recruitInterviewService.deleteRecruitInterview(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得招聘面试")
    @Parameter(name = "id", description = "面试编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-interview:query')")
    public CommonResult<HrmRecruitInterviewRespVO> getRecruitInterview(@RequestParam("id") Long id) {
        HrmRecruitInterviewDO recruitInterview = recruitInterviewService.getRecruitInterview(id);
        return success(BeanUtils.toBean(recruitInterview, HrmRecruitInterviewRespVO.class));
    }

    @GetMapping("/list-by-candidate")
    @Operation(summary = "获得候选人的招聘面试列表")
    @Parameter(name = "candidateId", description = "候选人编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-interview:query')")
    public CommonResult<List<HrmRecruitInterviewRespVO>> getRecruitInterviewListByCandidate(@RequestParam("candidateId") Long candidateId) {
        return success(BeanUtils.toBean(recruitInterviewService.getRecruitInterviewListByCandidateId(candidateId),
                HrmRecruitInterviewRespVO.class));
    }

}
