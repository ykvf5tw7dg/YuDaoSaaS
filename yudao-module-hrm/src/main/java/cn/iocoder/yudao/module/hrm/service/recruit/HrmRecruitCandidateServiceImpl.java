package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.datapermission.core.util.DataPermissionUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.HrmRecruitStatusCountRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateBatchChannelReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateBatchPostReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateBatchStatusReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateChannelReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEliminateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEntryReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePostReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateStatusReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitCandidateDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.employee.HrmEmployeeMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitCandidateMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitChannelMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitInterviewMapper;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitPostMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitCandidateStatusEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CANDIDATE_CONVERTED;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CANDIDATE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CHANNEL_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_POST_NOT_EXISTS;

/**
 * 招聘候选人 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmRecruitCandidateServiceImpl implements HrmRecruitCandidateService {

    // TODO @AI：不要直接调用对方的 mapper；
    @Resource
    private HrmRecruitCandidateMapper recruitCandidateMapper;
    @Resource
    private HrmRecruitInterviewMapper recruitInterviewMapper;
    @Resource
    private HrmRecruitPostMapper recruitPostMapper;
    @Resource
    private HrmRecruitChannelMapper recruitChannelMapper;
    @Resource
    private HrmEmployeeMapper employeeMapper;
    @Resource
    private HrmEmployeeService employeeService;

    @Override
    public Long createRecruitCandidate(HrmRecruitCandidateSaveReqVO createReqVO) {
        // 校验招聘职位、招聘渠道是否存在
        validateRecruitPostExists(createReqVO.getPostId());
        validateRecruitChannelExists(createReqVO.getChannelId());

        // 插入候选人
        HrmRecruitCandidateDO recruitCandidate = BeanUtils.toBean(createReqVO, HrmRecruitCandidateDO.class)
                .setStatus(HrmRecruitCandidateStatusEnum.NEW.getStatus())
                .setStatusUpdateTime(LocalDateTime.now());
        recruitCandidateMapper.insert(recruitCandidate);
        return recruitCandidate.getId();
    }

    @Override
    public void updateRecruitCandidate(HrmRecruitCandidateSaveReqVO updateReqVO) {
        // 校验候选人、招聘职位、招聘渠道是否存在
        validateRecruitCandidate(updateReqVO.getId());
        validateRecruitPostExists(updateReqVO.getPostId());
        validateRecruitChannelExists(updateReqVO.getChannelId());

        // 更新候选人
        recruitCandidateMapper.updateById(BeanUtils.toBean(updateReqVO, HrmRecruitCandidateDO.class));
    }

    // TODO @AI：对齐 system 的 user 实现方法风格？
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteRecruitCandidate(Long id) {
        deleteRecruitCandidateList(List.of(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteRecruitCandidateList(List<Long> ids) {
        List<Long> candidateIds = ids.stream().distinct().toList();
        // 校验候选人是否存在
        validateRecruitCandidateList(candidateIds);

        // 删除候选人的面试记录和候选人
        candidateIds.forEach(recruitInterviewMapper::deleteByCandidateId);
        recruitCandidateMapper.deleteByIds(candidateIds);
    }

    @Override
    public HrmRecruitCandidateDO getRecruitCandidate(Long id) {
        return recruitCandidateMapper.selectById(id);
    }

    @Override
    public PageResult<HrmRecruitCandidateDO> getRecruitCandidatePage(HrmRecruitCandidatePageReqVO pageReqVO) {
        return recruitCandidateMapper.selectPage(pageReqVO);
    }

    @Override
    public void updateRecruitCandidateInterview(Long id, Integer stageNumber) {
        // 校验候选人是否存在
        validateRecruitCandidate(id);

        // 更新候选人的面试状态和轮次
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(id)
                .setStatus(HrmRecruitCandidateStatusEnum.INTERVIEW.getStatus())
                .setStageNumber(stageNumber)
                .setStatusUpdateTime(LocalDateTime.now()));
    }

    @Override
    @SuppressWarnings("SpringTransactionalMethodCallsInspection")
    public void updateRecruitCandidateStatus(HrmRecruitCandidateStatusReqVO reqVO) {
        batchUpdateRecruitCandidateStatus(new HrmRecruitCandidateBatchStatusReqVO()
                .setIds(List.of(reqVO.getId())).setStatus(reqVO.getStatus()));
    }

    // TODO @AI：看看别的模块，方法命名是不是这样的哈
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchUpdateRecruitCandidateStatus(HrmRecruitCandidateBatchStatusReqVO reqVO) {
        // 校验候选人是否存在
        validateRecruitCandidateList(reqVO.getIds());

        // 批量更新候选人状态
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime entryTime = HrmRecruitCandidateStatusEnum.JOINED.getStatus().equals(reqVO.getStatus())
                ? now : null;
        recruitCandidateMapper.updateBatch(convertList(reqVO.getIds(), id -> new HrmRecruitCandidateDO()
                .setId(id).setStatus(reqVO.getStatus()).setStatusUpdateTime(now).setEntryTime(entryTime)));
    }

    @Override
    @SuppressWarnings("SpringTransactionalMethodCallsInspection")
    public void updateRecruitCandidatePost(HrmRecruitCandidatePostReqVO reqVO) {
        batchUpdateRecruitCandidatePost(new HrmRecruitCandidateBatchPostReqVO()
                .setIds(List.of(reqVO.getId())).setPostId(reqVO.getPostId()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchUpdateRecruitCandidatePost(HrmRecruitCandidateBatchPostReqVO reqVO) {
        // 校验候选人、招聘职位是否存在
        validateRecruitCandidateList(reqVO.getIds());
        validateRecruitPostExists(reqVO.getPostId());

        // 批量更新候选人的招聘职位
        recruitCandidateMapper.updateBatch(convertList(reqVO.getIds(), id -> new HrmRecruitCandidateDO()
                .setId(id)
                .setPostId(reqVO.getPostId())));
    }

    @Override
    @SuppressWarnings("SpringTransactionalMethodCallsInspection")
    public void updateRecruitCandidateChannel(HrmRecruitCandidateChannelReqVO reqVO) {
        batchUpdateRecruitCandidateChannel(new HrmRecruitCandidateBatchChannelReqVO()
                .setIds(List.of(reqVO.getId()))
                .setChannelId(reqVO.getChannelId()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchUpdateRecruitCandidateChannel(HrmRecruitCandidateBatchChannelReqVO reqVO) {
        // 校验候选人、招聘渠道是否存在
        validateRecruitCandidateList(reqVO.getIds());
        validateRecruitChannelExists(reqVO.getChannelId());

        // 批量更新候选人的招聘渠道
        recruitCandidateMapper.updateBatch(convertList(reqVO.getIds(), id -> new HrmRecruitCandidateDO()
                .setId(id)
                .setChannelId(reqVO.getChannelId())));
    }

    @Override
    public void eliminateRecruitCandidate(HrmRecruitCandidateEliminateReqVO reqVO) {
        // 校验候选人是否存在
        validateRecruitCandidate(reqVO.getId());

        // 更新候选人的淘汰信息
        // TODO @AI：链式调用，可以放在一行；别的也看看；
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(reqVO.getId()).setEliminate(reqVO.getEliminate()).setRemark(reqVO.getRemark())
                .setStatus(HrmRecruitCandidateStatusEnum.ELIMINATED.getStatus()).setStatusUpdateTime(LocalDateTime.now()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long convertRecruitCandidateToEmployee(HrmRecruitCandidateEntryReqVO reqVO) {
        // TODO @AI：1.1 1.2 如果都是校验哈；
        // 1. 校验候选人是否存在、是否已转为员工
        HrmRecruitCandidateDO candidate = validateRecruitCandidate(reqVO.getId());
        HrmEmployeeDO employee = DataPermissionUtils.executeIgnore(
                () -> employeeMapper.selectByCandidateId(candidate.getId()));
        if (employee != null) {
            throw exception(EMPLOYEE_CANDIDATE_CONVERTED);
        }
        // 2. 校验招聘职位是否存在
        HrmRecruitPostDO recruitPost = candidate.getPostId() == null ? null
                : recruitPostMapper.selectById(candidate.getPostId());
        if (candidate.getPostId() != null && recruitPost == null) {
            throw exception(RECRUIT_POST_NOT_EXISTS);
        }

        // 3. 创建员工
        HrmEmployeeSaveReqVO employeeReqVO = buildEmployeeFromCandidate(candidate, recruitPost, reqVO);
        Long employeeId = employeeService.createEmployee(employeeReqVO);

        // 4. 更新候选人的入职状态
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(candidate.getId())
                .setStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus().equals(employeeReqVO.getEntryStatus())
                        ? HrmRecruitCandidateStatusEnum.JOINED.getStatus()
                        : HrmRecruitCandidateStatusEnum.PENDING_ENTRY.getStatus())
                .setEntryTime(employeeReqVO.getEntryDate().atStartOfDay()).setStatusUpdateTime(LocalDateTime.now()));
        return employeeId;
    }

    @Override
    public List<Long> getCleanRecruitCandidateIds(Integer status, Integer days) {
        // TODO @AI：是不是查询；然后上层自己 convertList？
        LocalDateTime statusUpdateTimeBefore = LocalDateTime.now().minusDays(days == null ? 0 : Math.max(days, 0));
        return recruitCandidateMapper.selectListByStatusAndStatusUpdateTimeBefore(status, statusUpdateTimeBefore).stream()
                .map(HrmRecruitCandidateDO::getId)
                .toList();
    }

    @Override
    public List<HrmRecruitStatusCountRespVO> getRecruitCandidateStatusCount() {
        // TODO @AI：是不是返回 countmap；然后上层自己 convertList？
        Map<Integer, Long> countMap = recruitCandidateMapper.selectList().stream()
                .filter(candidate -> candidate.getStatus() != null)
                .collect(Collectors.groupingBy(HrmRecruitCandidateDO::getStatus, Collectors.counting()));
        return Arrays.stream(HrmRecruitCandidateStatusEnum.values())
                .map(status -> new HrmRecruitStatusCountRespVO(status.getStatus(), countMap.getOrDefault(status.getStatus(), 0L)))
                .toList();
    }

    @Override
    public HrmRecruitCandidateDO validateRecruitCandidate(Long id) {
        HrmRecruitCandidateDO candidate = id == null ? null : recruitCandidateMapper.selectById(id);
        if (candidate == null) {
            throw exception(RECRUIT_CANDIDATE_NOT_EXISTS);
        }
        return candidate;
    }

    @Override
    public void validateRecruitCandidateList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        Map<Long, HrmRecruitCandidateDO> candidateMap = convertMap(recruitCandidateMapper.selectByIds(ids),
                HrmRecruitCandidateDO::getId);
        ids.forEach(id -> {
            if (!candidateMap.containsKey(id)) {
                throw exception(RECRUIT_CANDIDATE_NOT_EXISTS);
            }
        });
    }

    private void validateRecruitPostExists(Long id) {
        if (id != null && recruitPostMapper.selectById(id) == null) {
            throw exception(RECRUIT_POST_NOT_EXISTS);
        }
    }

    private void validateRecruitChannelExists(Long id) {
        if (id != null && recruitChannelMapper.selectById(id) == null) {
            throw exception(RECRUIT_CHANNEL_NOT_EXISTS);
        }
    }

    // TODO @AI：是不是可以链式调用哈？
    private HrmEmployeeSaveReqVO buildEmployeeFromCandidate(HrmRecruitCandidateDO candidate, HrmRecruitPostDO recruitPost,
                                                            HrmRecruitCandidateEntryReqVO reqVO) {
        LocalDate entryDate = reqVO.getEntryDate() == null ? LocalDate.now() : reqVO.getEntryDate();
        HrmEmployeeSaveReqVO employeeReqVO = new HrmEmployeeSaveReqVO();
        employeeReqVO.setEmployeeName(candidate.getName());
        employeeReqVO.setJobNumber(reqVO.getJobNumber());
        employeeReqVO.setMobile(candidate.getMobile());
        employeeReqVO.setSex(candidate.getSex());
        employeeReqVO.setAge(candidate.getAge());
        employeeReqVO.setEmail(candidate.getEmail());
        employeeReqVO.setHighestEducation(candidate.getEducation());
        // TODO @AI：是不是 if 然后处理下噢？
        employeeReqVO.setDeptId(recruitPost == null ? null : recruitPost.getDeptId());
        employeeReqVO.setPostName(recruitPost == null ? null : recruitPost.getPostName());
        employeeReqVO.setWorkCity(recruitPost == null ? null : recruitPost.getCity());
        employeeReqVO.setChannelId(candidate.getChannelId());
        employeeReqVO.setCandidateId(candidate.getId());
        employeeReqVO.setEntryDate(entryDate);
        employeeReqVO.setCompanyAgeStartDate(entryDate);
        // TODO @AI：ObjUtil default？
        employeeReqVO.setEntryStatus(reqVO.getEntryStatus() == null
                ? HrmEmployeeEntryStatusEnum.PENDING_ENTRY.getStatus()
                : reqVO.getEntryStatus());
        // TODO @AI：要使用枚举噢？
        employeeReqVO.setStatus(reqVO.getEmployeeStatus() == null ? 2 : reqVO.getEmployeeStatus());
        employeeReqVO.setEmploymentForm(reqVO.getEmploymentForm() == null ? 1 : reqVO.getEmploymentForm());
        employeeReqVO.setProbation(reqVO.getProbation() == null ? 3 : reqVO.getProbation());
        employeeReqVO.setRemark(candidate.getRemark());
        return employeeReqVO;
    }

}
