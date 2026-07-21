package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.ip.core.utils.AreaUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeeSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdateChannelReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateEntryReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidatePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdateEliminateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdatePostReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate.HrmRecruitCandidateUpdateStatusReqVO;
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
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.EMPLOYEE_CANDIDATE_CONVERTED;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.RECRUIT_CANDIDATE_NOT_EXISTS;
import static cn.iocoder.yudao.module.hrm.enums.LogRecordConstants.*;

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
        // 1.1 校验招聘职位是否存在
        recruitPostService.validateRecruitPostExists(createReqVO.getPostId());
        // 1.2 校验招聘渠道是否存在
        if (createReqVO.getChannelId() != null) {
            recruitChannelService.validateRecruitChannelExists(createReqVO.getChannelId());
        }

        // 2. 创建候选人，初始状态由后端统一设置
        HrmRecruitCandidateDO recruitCandidate = BeanUtils.toBean(createReqVO, HrmRecruitCandidateDO.class)
                .setStatus(HrmRecruitCandidateStatusEnum.NEW.getStatus()).setStatusUpdateTime(LocalDateTime.now());
        recruitCandidateMapper.insert(recruitCandidate);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
        return recruitCandidate.getId();
    }

    @Override
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_SUB_TYPE,
            bizNo = "{{#updateReqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_SUCCESS)
    public void updateRecruitCandidate(HrmRecruitCandidateSaveReqVO updateReqVO) {
        // 1.1 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(updateReqVO.getId());
        // 1.2 校验招聘职位是否存在
        recruitPostService.validateRecruitPostExists(updateReqVO.getPostId());
        // 1.3 校验招聘渠道是否存在
        if (updateReqVO.getChannelId() != null) {
            recruitChannelService.validateRecruitChannelExists(updateReqVO.getChannelId());
        }

        // 2. 更新候选人
        recruitCandidateMapper.updateById(BeanUtils.toBean(updateReqVO, HrmRecruitCandidateDO.class));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(recruitCandidate, HrmRecruitCandidateSaveReqVO.class));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_DELETE_SUB_TYPE,
            bizNo = "{{#id}}", success = HRM_RECRUIT_CANDIDATE_DELETE_SUCCESS)
    public void deleteRecruitCandidate(Long id) {
        // 1. 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(id);

        // 2.1 删除候选人的面试记录
        recruitInterviewService.deleteRecruitInterviewByCandidateId(id);
        // 2.2 删除候选人
        recruitCandidateMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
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
        // 1. 校验候选人是否存在
        validateRecruitCandidateExists(id);

        // 2. 更新候选人的面试状态和轮次
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(id).setStatus(HrmRecruitCandidateStatusEnum.INTERVIEW.getStatus())
                .setStageNumber(stageNumber).setStatusUpdateTime(LocalDateTime.now()));
    }

    @Override
    public void updateRecruitCandidateStatusByInterviewResult(Long id, Integer status) {
        // 1. 校验候选人是否存在
        validateRecruitCandidateExists(id);

        // 2. 更新候选人状态
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(id).setStatus(status).setStatusUpdateTime(LocalDateTime.now()));
    }

    @Override
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUCCESS)
    public void updateRecruitCandidateStatus(HrmRecruitCandidateUpdateStatusReqVO reqVO) {
        // 1. 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());

        // 2. 更新候选人状态
        LocalDateTime now = LocalDateTime.now();
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(recruitCandidate.getId()).setStatus(reqVO.getStatus()).setStatusUpdateTime(now)
                .setEntryTime(HrmRecruitCandidateStatusEnum.JOINED.getStatus().equals(reqVO.getStatus()) ? now : null));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
    }

    @Override
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUCCESS)
    public void updateRecruitCandidatePost(HrmRecruitCandidateUpdatePostReqVO reqVO) {
        // 1.1 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());
        // 1.2 校验招聘职位是否存在
        HrmRecruitPostDO recruitPost = recruitPostService.validateRecruitPostExists(reqVO.getPostId());

        // 2. 更新候选人的招聘职位
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(reqVO.getId()).setPostId(reqVO.getPostId()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
        LogRecordContext.putVariable("recruitPost", recruitPost);
    }

    @Override
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUCCESS)
    public void updateRecruitCandidateChannel(HrmRecruitCandidateUpdateChannelReqVO reqVO) {
        // 1.1 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());
        // 1.2 校验招聘渠道是否存在
        HrmRecruitChannelDO recruitChannel = recruitChannelService.validateRecruitChannelExists(reqVO.getChannelId());

        // 2. 更新候选人的招聘渠道
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(reqVO.getId()).setChannelId(reqVO.getChannelId()));

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
        LogRecordContext.putVariable("recruitChannel", recruitChannel);
    }

    @Override
    public void updateRecruitCandidateChannelByChannelId(Long channelId, Long newChannelId) {
        recruitCandidateMapper.updateChannelIdByChannelId(channelId, newChannelId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_ELIMINATE_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_ELIMINATE_SUCCESS)
    public void eliminateRecruitCandidate(HrmRecruitCandidateUpdateEliminateReqVO reqVO) {
        // 1. 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());

        // 2.1 查询已生成的员工档案
        HrmEmployeeDO employee = employeeService.getEmployeeByCandidateId(recruitCandidate.getId());
        // 2.2 删除已生成的员工档案
        if (employee != null) {
            employeeService.deleteEmployee(employee.getId());
        }
        // 3. 淘汰候选人
        recruitCandidateMapper.updateById(new HrmRecruitCandidateDO()
                .setId(recruitCandidate.getId()).setEliminate(reqVO.getEliminate()).setRemark(reqVO.getRemark())
                .setStatus(HrmRecruitCandidateStatusEnum.ELIMINATED.getStatus())
                .setStatusUpdateTime(LocalDateTime.now()));

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("recruitCandidate", recruitCandidate);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = HRM_RECRUIT_CANDIDATE_TYPE, subType = HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUB_TYPE,
            bizNo = "{{#reqVO.id}}", success = HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUCCESS)
    public Long convertRecruitCandidateToEmployee(HrmRecruitCandidateEntryReqVO reqVO) {
        // 1.1 校验候选人是否存在
        HrmRecruitCandidateDO recruitCandidate = validateRecruitCandidateExists(reqVO.getId());
        // 1.2 校验候选人是否已转为员工
        if (employeeService.getEmployeeByCandidateId(recruitCandidate.getId()) != null) {
            throw exception(EMPLOYEE_CANDIDATE_CONVERTED);
        }
        // 1.3 校验招聘职位是否存在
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
    public List<HrmRecruitCandidateDO> getRecruitCandidateList(Collection<Integer> statuses,
                                                               LocalDateTime statusUpdateTime) {
        if (CollUtil.isEmpty(statuses)) {
            return Collections.emptyList();
        }
        return recruitCandidateMapper.selectListByStatusesAndStatusUpdateTimeBefore(statuses, statusUpdateTime);
    }

    @Override
    public Map<Long, Long> getJoinedCandidateCountMap(Collection<Long> postIds) {
        if (CollUtil.isEmpty(postIds)) {
            return Collections.emptyMap();
        }
        return recruitCandidateMapper.selectCountMapByPostIdsAndStatus(postIds,
                HrmRecruitCandidateStatusEnum.JOINED.getStatus());
    }

    @Override
    public Map<Integer, Long> getRecruitCandidateStatusCount(HrmRecruitCandidatePageReqVO pageReqVO) {
        return recruitCandidateMapper.selectCountMapByStatus(pageReqVO);
    }

    @Override
    public HrmRecruitCandidateDO validateRecruitCandidateExists(Long id) {
        HrmRecruitCandidateDO recruitCandidate = recruitCandidateMapper.selectById(id);
        if (recruitCandidate == null) {
            throw exception(RECRUIT_CANDIDATE_NOT_EXISTS);
        }
        return recruitCandidate;
    }

    private HrmEmployeeSaveReqVO buildEmployeeFromCandidate(HrmRecruitCandidateDO recruitCandidate,
                                                             HrmRecruitPostDO recruitPost,
                                                             HrmRecruitCandidateEntryReqVO reqVO) {
        HrmEmployeeSaveReqVO employee = new HrmEmployeeSaveReqVO();
        // 候选人信息
        employee.setName(recruitCandidate.getName()).setMobile(recruitCandidate.getMobile())
                .setEmail(recruitCandidate.getEmail())
                .setSex(recruitCandidate.getSex()).setAge(recruitCandidate.getAge())
                .setHighestEducation(recruitCandidate.getEducation())
                .setChannelId(recruitCandidate.getChannelId()).setCandidateId(recruitCandidate.getId())
                .setRemark(recruitCandidate.getRemark());
        // 招聘职位信息
        employee.setDeptId(recruitPost.getDeptId()).setPostName(recruitPost.getPostName())
                .setWorkCity(AreaUtils.format(recruitPost.getAreaId()));
        // 入职信息
        employee.setJobNumber(reqVO.getJobNumber())
                .setEntryDate(reqVO.getEntryDate()).setCompanyAgeStartDate(reqVO.getEntryDate().atStartOfDay())
                .setEntryStatus(reqVO.getEntryStatus()).setStatus(reqVO.getEmployeeStatus())
                .setType(reqVO.getType()).setProbation(reqVO.getProbation());
        return employee;
    }

}
