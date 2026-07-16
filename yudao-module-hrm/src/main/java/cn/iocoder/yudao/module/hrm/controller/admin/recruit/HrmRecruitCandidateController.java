package cn.iocoder.yudao.module.hrm.controller.admin.recruit;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.number.NumberUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.HrmRecruitStatusCountRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateChannelReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateChannelListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateCleanReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEliminateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEliminateListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEntryReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePostReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePostListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateStatusReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateStatusListReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitCandidateDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitChannelDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitInterviewDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostDO;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitCandidateStatusEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitCandidateService;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitChannelService;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitInterviewService;
import cn.iocoder.yudao.module.hrm.service.recruit.HrmRecruitPostService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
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

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.getFirst;

@Tag(name = "管理后台 - HRM 招聘候选人")
@RestController
@RequestMapping("/hrm/recruit-candidate")
@Validated
public class HrmRecruitCandidateController {

    @Resource
    private HrmRecruitCandidateService recruitCandidateService;
    @Resource
    private HrmRecruitPostService recruitPostService;
    @Resource
    private HrmRecruitChannelService recruitChannelService;
    @Resource
    private HrmRecruitInterviewService recruitInterviewService;
    @Resource
    private HrmEmployeeService employeeService;

    @Resource
    private DeptApi deptApi;
    @Resource
    private AdminUserApi adminUserApi;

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

    // TODO @AI：批量操作，要不改成前端逐个调用？这样，操作日志之类的，更好记录呀。
    @PutMapping("/update-status-list")
    @Operation(summary = "批量修改招聘候选人状态")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidateStatusList(
            @Valid @RequestBody HrmRecruitCandidateStatusListReqVO reqVO) {
        recruitCandidateService.updateRecruitCandidateStatusList(reqVO);
        return success(true);
    }

    // TODO @AI：是不是 VO 上，要有 Update 关键字哈。
    @PutMapping("/update-post")
    @Operation(summary = "修改招聘候选人应聘职位")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidatePost(@Valid @RequestBody HrmRecruitCandidatePostReqVO reqVO) {
        recruitCandidateService.updateRecruitCandidatePost(reqVO);
        return success(true);
    }

    @PutMapping("/update-post-list")
    @Operation(summary = "批量修改招聘候选人应聘职位")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidatePostList(
            @Valid @RequestBody HrmRecruitCandidatePostListReqVO reqVO) {
        recruitCandidateService.updateRecruitCandidatePostList(reqVO);
        return success(true);
    }

    @PutMapping("/update-channel")
    @Operation(summary = "修改招聘候选人渠道")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidateChannel(
            @Valid @RequestBody HrmRecruitCandidateChannelReqVO reqVO) {
        recruitCandidateService.updateRecruitCandidateChannel(reqVO);
        return success(true);
    }

    @PutMapping("/update-channel-list")
    @Operation(summary = "批量修改招聘候选人渠道")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> updateRecruitCandidateChannelList(
            @Valid @RequestBody HrmRecruitCandidateChannelListReqVO reqVO) {
        recruitCandidateService.updateRecruitCandidateChannelList(reqVO);
        return success(true);
    }

    @PutMapping("/eliminate")
    @Operation(summary = "淘汰招聘候选人")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> eliminateRecruitCandidate(@Valid @RequestBody HrmRecruitCandidateEliminateReqVO reqVO) {
        recruitCandidateService.eliminateRecruitCandidate(reqVO);
        return success(true);
    }

    @PutMapping("/eliminate-list")
    @Operation(summary = "批量淘汰招聘候选人")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Boolean> eliminateRecruitCandidateList(
            @Valid @RequestBody HrmRecruitCandidateEliminateListReqVO reqVO) {
        recruitCandidateService.eliminateRecruitCandidateList(reqVO);
        return success(true);
    }

    @PostMapping("/convert-employee")
    @Operation(summary = "候选人转员工档案")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:update')")
    public CommonResult<Long> convertRecruitCandidateToEmployee(
            @Valid @RequestBody HrmRecruitCandidateEntryReqVO reqVO) {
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
        return success(buildRecruitCandidateRespVO(recruitCandidateService.getRecruitCandidate(id)));
    }

    @GetMapping("/page")
    @Operation(summary = "获得招聘候选人分页")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:query')")
    public CommonResult<PageResult<HrmRecruitCandidateRespVO>> getRecruitCandidatePage(
            @Validated HrmRecruitCandidatePageReqVO pageReqVO) {
        PageResult<HrmRecruitCandidateDO> pageResult = recruitCandidateService.getRecruitCandidatePage(pageReqVO);
        return success(new PageResult<>(buildRecruitCandidateRespVOList(pageResult.getList()), pageResult.getTotal()));
    }

    // TODO @AI：是不是获取待清理的列表，只是返回的字段少点？
    @GetMapping("/clean-ids")
    @Operation(summary = "获得待清理候选人编号")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:query')")
    public CommonResult<List<Long>> getCleanRecruitCandidateIds(@Valid HrmRecruitCandidateCleanReqVO reqVO) {
        return success(convertList(recruitCandidateService.getCleanRecruitCandidateList(reqVO),
                HrmRecruitCandidateDO::getId));
    }

    @GetMapping("/status-count")
    @Operation(summary = "获得候选人状态数量")
    @PreAuthorize("@ss.hasPermission('hrm:recruit-candidate:query')")
    public CommonResult<List<HrmRecruitStatusCountRespVO>> getRecruitCandidateStatusCount(
            @Validated HrmRecruitCandidatePageReqVO pageReqVO) {
        Map<Integer, Long> countMap = recruitCandidateService.getRecruitCandidateStatusCount(pageReqVO);
        return success(convertList(Arrays.asList(HrmRecruitCandidateStatusEnum.values()),
                status -> new HrmRecruitStatusCountRespVO(status.getStatus(),
                        countMap.getOrDefault(status.getStatus(), 0L))));
    }

    // ==================== 拼接 VO ====================

    private HrmRecruitCandidateRespVO buildRecruitCandidateRespVO(HrmRecruitCandidateDO recruitCandidate) {
        if (recruitCandidate == null) {
            return null;
        }
        return getFirst(buildRecruitCandidateRespVOList(Collections.singletonList(recruitCandidate)));
    }

    private List<HrmRecruitCandidateRespVO> buildRecruitCandidateRespVOList(List<HrmRecruitCandidateDO> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        // 1.1 招聘职位、部门和招聘渠道信息
        Map<Long, HrmRecruitPostDO> recruitPostMap = recruitPostService.getRecruitPostMap(
                convertSet(list, HrmRecruitCandidateDO::getPostId));
        Set<Long> deptIds = convertSet(recruitPostMap.values(), HrmRecruitPostDO::getDeptId);
        Map<Long, DeptRespDTO> deptMap = CollUtil.isEmpty(deptIds)
                ? Collections.emptyMap() : deptApi.getDeptMap(deptIds);
        Map<Long, HrmRecruitChannelDO> recruitChannelMap = recruitChannelService.getRecruitChannelMap(
                convertSet(list, HrmRecruitCandidateDO::getChannelId));
        // 1.2 当前面试和员工信息
        Set<Long> candidateIds = convertSet(list, HrmRecruitCandidateDO::getId);
        Map<Long, HrmRecruitInterviewDO> recruitInterviewMap = recruitInterviewService
                .getLatestRecruitInterviewMapByCandidateIds(candidateIds);
        Set<Long> employeeIds = convertSet(recruitPostMap.values(), HrmRecruitPostDO::getOwnerEmployeeId);
        employeeIds.addAll(convertSet(recruitInterviewMap.values(), HrmRecruitInterviewDO::getInterviewEmployeeId));
        employeeIds.addAll(convertSetByFlatMap(recruitInterviewMap.values(),
                HrmRecruitInterviewDO::getOtherInterviewEmployeeIds,
                Collection::stream));
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMap(employeeIds);
        Map<Long, HrmEmployeeDO> candidateEmployeeMap = employeeService.getEmployeeMapByCandidateIds(candidateIds);
        // 1.3 创建人信息
        Set<Long> creatorIds = convertSet(list, candidate -> NumberUtils.parseLong(candidate.getCreator()));
        Map<Long, AdminUserRespDTO> creatorMap = adminUserApi.getUserMap(creatorIds);

        // 2. 拼接响应
        // TODO @AI：拼接的方式，是不是参考别的模块？
        return BeanUtils.toBean(list, HrmRecruitCandidateRespVO.class, vo -> {
            MapUtils.findAndThen(recruitPostMap, vo.getPostId(), post -> {
                vo.setPostName(post.getPostName());
                vo.setPostStatus(post.getStatus());
                vo.setDeptId(post.getDeptId());
                vo.setOwnerEmployeeId(post.getOwnerEmployeeId());
                MapUtils.findAndThen(deptMap, post.getDeptId(), dept -> vo.setDeptName(dept.getName()));
                MapUtils.findAndThen(employeeMap, post.getOwnerEmployeeId(),
                        employee -> vo.setOwnerEmployeeName(employee.getEmployeeName()));
            });
            MapUtils.findAndThen(recruitChannelMap, vo.getChannelId(),
                    channel -> vo.setChannelName(channel.getName()));
            if (vo.getStatus() != null
                    && vo.getStatus() >= HrmRecruitCandidateStatusEnum.INTERVIEW.getStatus()) {
                MapUtils.findAndThen(recruitInterviewMap, vo.getId(), interview -> {
                    vo.setInterviewId(interview.getId());
                    vo.setInterviewType(interview.getType());
                    vo.setInterviewEmployeeId(interview.getInterviewEmployeeId());
                    vo.setOtherInterviewEmployeeIds(interview.getOtherInterviewEmployeeIds());
                    vo.setInterviewTime(interview.getInterviewTime());
                    vo.setInterviewAddress(interview.getAddress());
                    vo.setInterviewResult(interview.getResult());
                    MapUtils.findAndThen(employeeMap, interview.getInterviewEmployeeId(),
                            employee -> vo.setInterviewEmployeeName(employee.getEmployeeName()));
                    vo.setOtherInterviewEmployeeNames(convertList(
                            convertList(interview.getOtherInterviewEmployeeIds(), employeeMap::get),
                            HrmEmployeeDO::getEmployeeName));
                });
            } else {
                vo.setStageNumber(0);
            }
            MapUtils.findAndThen(candidateEmployeeMap, vo.getId(), employee -> vo.setEmployeeId(employee.getId()));
            MapUtils.findAndThen(creatorMap, NumberUtils.parseLong(vo.getCreator()),
                    creator -> vo.setCreatorName(creator.getNickname()));
        });
    }

}
