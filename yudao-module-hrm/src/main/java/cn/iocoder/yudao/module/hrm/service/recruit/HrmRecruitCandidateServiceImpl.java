package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.datapermission.core.util.DataPermissionUtils;
import cn.iocoder.yudao.framework.ip.core.utils.AreaUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateChannelReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateChannelListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateCleanReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEliminateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEliminateListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEntryReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePostReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePostListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateStatusReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateStatusListReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitCandidateDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitChannelDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitPostDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.recruit.HrmRecruitCandidateMapper;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeEntryStatusEnum;
import cn.iocoder.yudao.module.hrm.enums.recruit.HrmRecruitCandidateStatusEnum;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CANDIDATE_CONVERTED;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CANDIDATE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.*;
import static java.util.Collections.singletonList;

/**
 * 招聘候选人 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmRecruitCandidateServiceImpl implements HrmRecruitCandidateService {

    @Resource
    private HrmRecruitCandidateMapper recruitCandidateMapper;

    @Resource
    private HrmRecruitPostService recruitPostService;
    @Resource
    private HrmRecruitChannelService recruitChannelService;
    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private HrmRecruitInterviewService recruitInterviewService;
    @Resource
    private HrmEmployeeService employeeService;

    @Override
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_CREATE_SUB_TYPE,
            bizNo = "{{#recruitCandidate.id}}", success = HRM_RECRUIT_CANDIDATE_CREATE_SUCCESS)
    public Long createRecruitCandidate(HrmRecruitCandidateSaveReqVO createReqVO) {
        // 校验招聘职位、招聘渠道是否存在
        recruitPostService.validateRecruitPostExists(createReqVO.getPostId());
        validateRecruitChannelExists(createReqVO.getChannelId());

        // 插入候选人。候选人初始状态由后端统一设置
        HrmRecruitCandidateDO recruitCandidate = BeanUtils.toBean(createReqVO, HrmRecruitCandidateDO.class)
                .setStatus(HrmRecruitCandidateStatusEnum.NEW.getStatus()).setStatusUpdateTime(LocalDateTime.now());
        recruitCandidateMapper.insert(recruitCandidate);

        // 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
        return recruitCandidate.getId();
    }

    @Override
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_SUB_TYPE,
            bizNo = "{{#updateReqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_SUCCESS)
    public void updateRecruitCandidate(HrmRecruitCandidateSaveReqVO updateReqVO) {
        // 校验候选人、招聘职位、招聘渠道是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(updateReqVO.getId());
        recruitPostService.validateRecruitPostExists(updateReqVO.getPostId());
        validateRecruitChannelExists(updateReqVO.getChannelId());

        // 更新候选人
        recruitCandidateMapper.updateById(BeanUtils.toBean(updateReqVO, HrmRecruitCandidateDO.class));

        // 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(recruitCandidate, HrmRecruitCandidateSaveReqVO.class));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_DELETE_SUB_TYPE,
            bizNo = "{{#id}}", success = HRM_RECRUIT_CANDIDATE_DELETE_SUCCESS)
    public void deleteRecruitCandidate(Long id) {
        // 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(id);

        // 删除候选人的面试记录和候选人
        recruitInterviewService.deleteRecruitInterviewByCandidateIds(singletonList(id));
        recruitCandidateMapper.deleteById(id);

        // 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteRecruitCandidateList(List<Long> ids) {
        List<Long> candidateIds = CollUtil.distinct(ids);
        // 校验候选人是否存在
        validateRecruitCandidateList(candidateIds);

        // 删除候选人的面试记录和候选人
        recruitInterviewService.deleteRecruitInterviewByCandidateIds(candidateIds);
        recruitCandidateMapper.deleteByIds(candidateIds);

        // TODO @AI：操作日志？
    }

    @Override
    public HrmRecruitCandidateDO getRecruitCandidate(Long id) {
        // TODO @AI：对齐 System/招聘职位的 get 方法，查询方法只返回数据，
        // 不复用会抛异常的存在性校验。
        return validateRecruitCandidateExists(id);
    }

    @Override
    public PageResult<HrmRecruitCandidateDO> getRecruitCandidatePage(HrmRecruitCandidatePageReqVO pageReqVO) {
        return recruitCandidateMapper.selectPage(pageReqVO, getAccessibleRecruitPostIds(pageReqVO));
    }

    @Override
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_ARRANGE_INTERVIEW_SUB_TYPE,
            bizNo = "{{#id}}", success = HRM_RECRUIT_CANDIDATE_ARRANGE_INTERVIEW_SUCCESS)
    public void updateRecruitCandidateInterview(Long id, Integer stageNumber) {
        // 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(id);

        // 更新候选人的面试状态和轮次
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(id).setStatus(HrmRecruitCandidateStatusEnum.INTERVIEW.getStatus())
                .setStageNumber(stageNumber).setStatusUpdateTime(LocalDateTime.now()));

        // 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
    }

    @Override
    @SuppressWarnings("SpringTransactionalMethodCallsInspection")
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUCCESS)
    public void updateRecruitCandidateStatus(HrmRecruitCandidateStatusReqVO reqVO) {
        // TODO @AI：代码风格，对齐下；
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());

        // TODO @AI：是不是不能调用批次的；有重复操作；自己 update 下是不是就行了。
        updateRecruitCandidateStatusList(new HrmRecruitCandidateStatusListReqVO()
                .setIds(singletonList(reqVO.getId())).setStatus(reqVO.getStatus()));
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateRecruitCandidateStatusList(HrmRecruitCandidateStatusListReqVO reqVO) {
        // 校验候选人是否存在
        validateRecruitCandidateList(reqVO.getIds());

        // 批量更新候选人状态
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime entryTime = HrmRecruitCandidateStatusEnum.JOINED.getStatus().equals(reqVO.getStatus())
                ? now : null;
        recruitCandidateMapper.updateBatch(convertList(reqVO.getIds(), id -> new HrmRecruitCandidateDO()
                .setId(id).setStatus(reqVO.getStatus()).setStatusUpdateTime(now).setEntryTime(entryTime)));

        // TODO @AI：操作日志？
    }

    @Override
    @SuppressWarnings("SpringTransactionalMethodCallsInspection")
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUCCESS)
    public void updateRecruitCandidatePost(HrmRecruitCandidatePostReqVO reqVO) {
        // TODO @AI：代码风格，对齐下；
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());
        HrmRecruitPostDO recruitPost = recruitPostService.validateRecruitPostExists(reqVO.getPostId());

        // TODO @AI：单条修改职位不要通过 Spring 自调用批量方法，
        // 抽取私有领域方法或直接完成单条更新。
        updateRecruitCandidatePostList(new HrmRecruitCandidatePostListReqVO()
                .setIds(singletonList(reqVO.getId())).setPostId(reqVO.getPostId()));
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
        LogRecordContext.putVariable("recruitPost", recruitPost);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateRecruitCandidatePostList(HrmRecruitCandidatePostListReqVO reqVO) {
        // 校验候选人、招聘职位是否存在
        validateRecruitCandidateList(reqVO.getIds());
        recruitPostService.validateRecruitPostExists(reqVO.getPostId());

        // 批量更新候选人的招聘职位
        recruitCandidateMapper.updateBatch(convertList(reqVO.getIds(), id -> new HrmRecruitCandidateDO()
                .setId(id).setPostId(reqVO.getPostId())));

        // TODO @AI：操作日志？
    }

    @Override
    @SuppressWarnings("SpringTransactionalMethodCallsInspection")
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUCCESS)
    public void updateRecruitCandidateChannel(HrmRecruitCandidateChannelReqVO reqVO) {
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());
        HrmRecruitChannelDO recruitChannel = recruitChannelService.validateRecruitChannelExists(reqVO.getChannelId());

        // TODO @AI：是不是不能调用批次的；有重复操作；自己 update 下是不是就行了。
        updateRecruitCandidateChannelList(new HrmRecruitCandidateChannelListReqVO()
                .setIds(singletonList(reqVO.getId())).setChannelId(reqVO.getChannelId()));
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
        LogRecordContext.putVariable("recruitChannel", recruitChannel);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateRecruitCandidateChannelList(HrmRecruitCandidateChannelListReqVO reqVO) {
        // 校验候选人、招聘渠道是否存在
        validateRecruitCandidateList(reqVO.getIds());
        recruitChannelService.validateRecruitChannelExists(reqVO.getChannelId());

        // 批量更新候选人的招聘渠道
        recruitCandidateMapper.updateBatch(convertList(reqVO.getIds(), id -> new HrmRecruitCandidateDO()
                .setId(id).setChannelId(reqVO.getChannelId())));

        // TODO @AI：补齐批量修改招聘渠道的操作日志，并与单条修改使用同一套日志内容。
    }

    @Override
    public void updateRecruitCandidateChannelByChannelId(Long channelId, Long newChannelId) {
        DataPermissionUtils.executeIgnore(
                () -> recruitCandidateMapper.updateChannelIdByChannelId(channelId, newChannelId));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_ELIMINATE_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_ELIMINATE_SUCCESS)
    public void eliminateRecruitCandidate(HrmRecruitCandidateEliminateReqVO reqVO) {
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());
        // TODO @AI：单条淘汰不要通过 Spring 自调用批量方法，
        // 抽取私有领域方法或直接完成单条更新。
        eliminateRecruitCandidateList(new HrmRecruitCandidateEliminateListReqVO()
                .setIds(singletonList(reqVO.getId())).setEliminate(reqVO.getEliminate()).setRemark(reqVO.getRemark()));
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void eliminateRecruitCandidateList(HrmRecruitCandidateEliminateListReqVO reqVO) {
        // 校验候选人是否存在
        validateRecruitCandidateList(reqVO.getIds());

        // 删除已转入的员工，并批量更新候选人的淘汰信息
        Map<Long, HrmEmployeeDO> employeeMap = employeeService.getEmployeeMapByCandidateIds(reqVO.getIds());
        if (CollUtil.isNotEmpty(employeeMap)) {
            employeeService.deleteEmployeeList(convertList(employeeMap.values(), HrmEmployeeDO::getId));
        }
        LocalDateTime now = LocalDateTime.now();
        recruitCandidateMapper.updateBatch(convertList(reqVO.getIds(), id -> new HrmRecruitCandidateDO()
                .setId(id).setEliminate(reqVO.getEliminate()).setRemark(reqVO.getRemark())
                .setStatus(HrmRecruitCandidateStatusEnum.ELIMINATED.getStatus()).setStatusUpdateTime(now)));

        // TODO @AI：补齐批量淘汰的操作日志，避免详情页只记录单条淘汰入口。
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUCCESS)
    public Long convertRecruitCandidateToEmployee(HrmRecruitCandidateEntryReqVO reqVO) {
        // 1.1 校验候选人是否存在、是否已转为员工
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());
        if (employeeService.getEmployeeByCandidateId(recruitCandidate.getId()) != null) {
            throw exception(EMPLOYEE_CANDIDATE_CONVERTED);
        }
        // 1.2 校验招聘职位是否存在
        HrmRecruitPostDO recruitPost = recruitPostService.validateRecruitPostExists(recruitCandidate.getPostId());

        // 2. 创建员工
        HrmEmployeeSaveReqVO employeeReqVO = buildEmployeeFromCandidate(recruitCandidate, recruitPost, reqVO);
        Long employeeId = employeeService.createEmployee(employeeReqVO);

        // 3. 更新候选人的入职状态
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(recruitCandidate.getId())
                .setStatus(HrmEmployeeEntryStatusEnum.ACTIVE.getStatus().equals(employeeReqVO.getEntryStatus())
                        ? HrmRecruitCandidateStatusEnum.JOINED.getStatus()
                        : HrmRecruitCandidateStatusEnum.PENDING_ENTRY.getStatus())
                .setEntryTime(employeeReqVO.getEntryDate().atStartOfDay()).setStatusUpdateTime(LocalDateTime.now()));

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
        LogRecordContext.putVariable("employeeId", employeeId);
        return employeeId;
    }

    @Override
    public List<HrmRecruitCandidateDO> getCleanRecruitCandidateList(HrmRecruitCandidateCleanReqVO reqVO) {
        LocalDateTime statusUpdateTime = LocalDateTime.now().minusDays(reqVO.getDays());
        return recruitCandidateMapper.selectListByStatusesAndStatusUpdateTimeBefore(
                reqVO.getStatuses(), statusUpdateTime, getAccessibleRecruitPostIds(null));
    }

    @Override
    public Map<Long, Long> getJoinedCandidateCountMap(Collection<Long> postIds) {
        return recruitCandidateMapper.selectCountMapByPostIdsAndStatus(postIds,
                HrmRecruitCandidateStatusEnum.JOINED.getStatus());
    }

    @Override
    public Map<Integer, Long> getRecruitCandidateStatusCount(HrmRecruitCandidatePageReqVO pageReqVO) {
        return recruitCandidateMapper.selectCountMapByStatus(pageReqVO, getAccessibleRecruitPostIds(pageReqVO));
    }

    @Override
    public HrmRecruitCandidateDO validateRecruitCandidateExists(Long id) {
        // TODO @AI：该方法只校验候选人是否存在；招聘职位存在性和数据权限校验
        // 应按调用场景单独处理。
        HrmRecruitCandidateDO recruitCandidate = id == null ? null : recruitCandidateMapper.selectById(id);
        if (recruitCandidate == null || recruitCandidate.getPostId() == null) {
            throw exception(RECRUIT_CANDIDATE_NOT_EXISTS);
        }
        recruitPostService.validateRecruitPostExists(recruitCandidate.getPostId());
        return recruitCandidate;
    }

    // TODO @AI：是不是校验存在哈？是不是不用校验岗位噢？有点校验太多了。
    @Override
    public void validateRecruitCandidateList(Collection<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        List<Long> candidateIds = CollUtil.distinct(ids);
        Map<Long, HrmRecruitCandidateDO> recruitCandidateMap = convertMap(
                recruitCandidateMapper.selectByIds(candidateIds), HrmRecruitCandidateDO::getId);
        candidateIds.forEach(id -> {
            HrmRecruitCandidateDO recruitCandidate = recruitCandidateMap.get(id);
            if (recruitCandidate == null || recruitCandidate.getPostId() == null) {
                throw exception(RECRUIT_CANDIDATE_NOT_EXISTS);
            }
        });
        Set<Long> postIds = convertSet(recruitCandidateMap.values(), HrmRecruitCandidateDO::getPostId);
        Map<Long, HrmRecruitPostDO> recruitPostMap = recruitPostService.getRecruitPostMap(postIds);
        if (postIds.size() != recruitPostMap.size()) {
            throw exception(RECRUIT_CANDIDATE_NOT_EXISTS);
        }
    }

    // TODO @AI：直接调用对方，不要封装一层。
    private void validateRecruitChannelExists(Long id) {
        // TODO @AI：对齐别的模块的写法哈。
        if (id != null) {
            recruitChannelService.validateRecruitChannelExists(id);
        }
    }

    // TODO @AI：这个是必须的么？有点奇怪，分析下代码。给个解释哈。
    private List<Long> getAccessibleRecruitPostIds(HrmRecruitCandidatePageReqVO pageReqVO) {
        return convertList(recruitPostService.getRecruitPostList(), HrmRecruitPostDO::getId,
                post -> pageReqVO == null || pageReqVO.getOwnerEmployeeId() == null
                        || Objects.equals(post.getOwnerEmployeeId(), pageReqVO.getOwnerEmployeeId()));
    }

    // TODO @AI：改成链式调用？简化一点。。。
    private HrmEmployeeSaveReqVO buildEmployeeFromCandidate(HrmRecruitCandidateDO recruitCandidate,
                                                             HrmRecruitPostDO recruitPost,
                                                             HrmRecruitCandidateEntryReqVO reqVO) {
        HrmEmployeeSaveReqVO employeeReqVO = new HrmEmployeeSaveReqVO();
        employeeReqVO.setEmployeeName(recruitCandidate.getName());
        employeeReqVO.setJobNumber(reqVO.getJobNumber());
        employeeReqVO.setMobile(recruitCandidate.getMobile());
        employeeReqVO.setSex(recruitCandidate.getSex());
        employeeReqVO.setAge(recruitCandidate.getAge());
        employeeReqVO.setEmail(recruitCandidate.getEmail());
        employeeReqVO.setHighestEducation(recruitCandidate.getEducation());
        employeeReqVO.setDeptId(recruitPost.getDeptId());
        employeeReqVO.setPostName(recruitPost.getPostName());
        employeeReqVO.setWorkCity(AreaUtils.format(recruitPost.getAreaId()));
        employeeReqVO.setChannelId(recruitCandidate.getChannelId());
        employeeReqVO.setCandidateId(recruitCandidate.getId());
        employeeReqVO.setEntryDate(reqVO.getEntryDate());
        employeeReqVO.setCompanyAgeStartDate(reqVO.getEntryDate());
        employeeReqVO.setEntryStatus(reqVO.getEntryStatus());
        employeeReqVO.setStatus(reqVO.getEmployeeStatus());
        employeeReqVO.setEmploymentForm(reqVO.getEmploymentForm());
        employeeReqVO.setProbation(reqVO.getProbation());
        employeeReqVO.setRemark(recruitCandidate.getRemark());
        return employeeReqVO;
    }

}
