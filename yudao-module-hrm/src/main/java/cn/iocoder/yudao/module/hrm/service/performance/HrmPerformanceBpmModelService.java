package cn.iocoder.yudao.module.hrm.service.performance;

import cn.iocoder.yudao.module.bpm.controller.admin.definition.vo.model.BpmModelSaveReqVO;
import cn.iocoder.yudao.module.bpm.controller.admin.definition.vo.model.simple.BpmSimpleModelNodeVO;
import cn.iocoder.yudao.module.bpm.enums.definition.BpmAutoApproveTypeEnum;
import cn.iocoder.yudao.module.bpm.enums.definition.BpmModelFormTypeEnum;
import cn.iocoder.yudao.module.bpm.enums.definition.BpmModelTypeEnum;
import cn.iocoder.yudao.module.bpm.enums.definition.BpmSimpleModelNodeTypeEnum;
import cn.iocoder.yudao.module.bpm.enums.definition.BpmUserTaskApproveMethodEnum;
import cn.iocoder.yudao.module.bpm.enums.definition.BpmUserTaskApproveTypeEnum;
import cn.iocoder.yudao.module.bpm.enums.definition.BpmUserTaskAssignEmptyHandlerTypeEnum;
import cn.iocoder.yudao.module.bpm.enums.definition.BpmUserTaskAssignStartUserHandlerTypeEnum;
import cn.iocoder.yudao.module.bpm.framework.flowable.core.enums.BpmTaskCandidateStrategyEnum;
import cn.iocoder.yudao.module.bpm.service.definition.BpmModelService;
import cn.iocoder.yudao.module.system.api.dept.DeptApi;
import cn.iocoder.yudao.module.system.api.dept.dto.DeptRespDTO;
import jakarta.annotation.Resource;
import org.flowable.engine.repository.Model;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Objects;

// TODO @AI：不需要，交给工作流，手动创建；
/**
 * HRM 绩效默认审批模型 Service
 *
 * 仅在模型不存在时创建，不覆盖管理员在流程设计器中的后续调整
 *
 * @author 芋道源码
 */
@Service
public class HrmPerformanceBpmModelService {

    private static final String HRM_CATEGORY = "hrm";
    private static final String EMPLOYEE_DEPT_CANDIDATE_PARAM = "employeeDeptId|1";

    @Resource
    private BpmModelService bpmModelService;
    @Resource
    private DeptApi deptApi;

    public synchronized void ensureDefaultModel(Long operatorUserId, Long employeeDeptId,
                                                String processKey, String processName,
                                                String createPath, String viewPath,
                                                boolean allowCancelRunningProcess) {
        ensureDefaultModel(operatorUserId, employeeDeptId, processKey, processName, createPath, viewPath,
                allowCancelRunningProcess, null, null);
    }

    public synchronized void ensureDefaultModel(Long operatorUserId, Long employeeDeptId,
                                                String processKey, String processName,
                                                String createPath, String viewPath,
                                                boolean allowCancelRunningProcess,
                                                Integer timeoutHandlerType, String timeoutDuration) {
        Model existingModel = bpmModelService.getModelList(null).stream()
                .filter(model -> Objects.equals(model.getKey(), processKey))
                .findFirst().orElse(null);
        if (existingModel != null) {
            return;
        }
        Long managerUserId = getManagerUserId(operatorUserId, employeeDeptId);
        BpmSimpleModelNodeVO approveNode = new BpmSimpleModelNodeVO()
                .setId("UserTask_EmployeeDeptLeader")
                .setType(BpmSimpleModelNodeTypeEnum.APPROVE_NODE.getType())
                .setName("员工部门负责人审批")
                .setCandidateStrategy(BpmTaskCandidateStrategyEnum.FORM_DEPT_LEADER.getStrategy())
                .setCandidateParam(EMPLOYEE_DEPT_CANDIDATE_PARAM)
                .setApproveType(BpmUserTaskApproveTypeEnum.USER.getType())
                .setApproveMethod(BpmUserTaskApproveMethodEnum.RANDOM.getMethod())
                .setAssignStartUserHandlerType(BpmUserTaskAssignStartUserHandlerTypeEnum.SKIP.getType())
                .setAssignEmptyHandler(new BpmSimpleModelNodeVO.AssignEmptyHandler()
                        .setType(BpmUserTaskAssignEmptyHandlerTypeEnum.ASSIGN_ADMIN.getType()))
                .setReasonRequire(true)
                .setSignEnable(false);
        if (timeoutHandlerType != null && timeoutDuration != null) {
            approveNode.setTimeoutHandler(new BpmSimpleModelNodeVO.TimeoutHandler()
                    .setEnable(true).setType(timeoutHandlerType).setTimeDuration(timeoutDuration));
        }
        BpmModelSaveReqVO model = new BpmModelSaveReqVO();
        model.setSimpleModel(approveNode);
        model.setKey(processKey);
        model.setName(processName);
        model.setCategory(HRM_CATEGORY);
        model.setDescription("HRM 绩效流程，默认由被考核员工的部门负责人审批");
        model.setType(BpmModelTypeEnum.SIMPLE.getType());
        model.setFormType(BpmModelFormTypeEnum.CUSTOM.getType());
        model.setFormCustomCreatePath(createPath);
        model.setFormCustomViewPath(viewPath);
        model.setVisible(false);
        model.setManagerUserIds(Collections.singletonList(managerUserId));
        model.setAllowCancelRunningProcess(allowCancelRunningProcess);
        model.setAllowWithdrawTask(false);
        model.setAutoApprovalType(BpmAutoApproveTypeEnum.NONE.getType());
        String modelId = bpmModelService.createModel(model);
        bpmModelService.deployModel(managerUserId, modelId);
    }

    /**
     * 确保绩效计划级审批模型存在
     *
     * 模型固定预留三个审批节点，每个节点从流程变量读取审批人。计划未配置的后续节点因审批人为空自动通过。
     *
     * @param operatorUserId 操作用户编号
     * @param employeeDeptId 被考核员工部门编号
     * @param processKey 流程标识
     * @param processName 流程名称
     * @param createPath 发起页面路径
     * @param viewPath 查看页面路径
     * @param allowCancelRunningProcess 是否允许取消运行中的流程
     * @param candidateVariablePrefix 审批人流程变量前缀
     * @param timeoutHandlerType 超时处理类型
     * @param timeoutDuration 超时时间
     */
    public synchronized void ensurePlanApprovalModel(
            Long operatorUserId, Long employeeDeptId, String processKey, String processName,
            String createPath, String viewPath, boolean allowCancelRunningProcess,
            String candidateVariablePrefix, Integer timeoutHandlerType, String timeoutDuration) {
        Model existingModel = bpmModelService.getModelList(null).stream()
                .filter(model -> Objects.equals(model.getKey(), processKey))
                .findFirst().orElse(null);
        if (existingModel != null) {
            return;
        }
        BpmSimpleModelNodeVO firstNode = null;
        BpmSimpleModelNodeVO previousNode = null;
        for (int i = 1; i <= 3; i++) {
            BpmSimpleModelNodeVO approveNode = new BpmSimpleModelNodeVO()
                    .setId("UserTask_PerformanceApprover" + i)
                    .setType(BpmSimpleModelNodeTypeEnum.APPROVE_NODE.getType())
                    .setName("第" + i + "级审批")
                    .setCandidateStrategy(BpmTaskCandidateStrategyEnum.FORM_USER.getStrategy())
                    .setCandidateParam(candidateVariablePrefix + i)
                    .setApproveType(BpmUserTaskApproveTypeEnum.USER.getType())
                    .setApproveMethod(BpmUserTaskApproveMethodEnum.RANDOM.getMethod())
                    .setAssignStartUserHandlerType(BpmUserTaskAssignStartUserHandlerTypeEnum.SKIP.getType())
                    .setAssignEmptyHandler(new BpmSimpleModelNodeVO.AssignEmptyHandler()
                            .setType(BpmUserTaskAssignEmptyHandlerTypeEnum.APPROVE.getType()))
                    .setReasonRequire(true)
                    .setSignEnable(false);
            if (timeoutHandlerType != null && timeoutDuration != null) {
                approveNode.setTimeoutHandler(new BpmSimpleModelNodeVO.TimeoutHandler()
                        .setEnable(true).setType(timeoutHandlerType).setTimeDuration(timeoutDuration));
            }
            if (firstNode == null) {
                firstNode = approveNode;
            } else {
                previousNode.setChildNode(approveNode);
            }
            previousNode = approveNode;
        }
        BpmModelSaveReqVO model = new BpmModelSaveReqVO();
        model.setSimpleModel(firstNode);
        model.setKey(processKey);
        model.setName(processName);
        model.setCategory(HRM_CATEGORY);
        model.setDescription("HRM 绩效流程，审批人由每个绩效计划的审批节点配置决定");
        model.setType(BpmModelTypeEnum.SIMPLE.getType());
        model.setFormType(BpmModelFormTypeEnum.CUSTOM.getType());
        model.setFormCustomCreatePath(createPath);
        model.setFormCustomViewPath(viewPath);
        model.setVisible(false);
        model.setManagerUserIds(Collections.singletonList(getManagerUserId(operatorUserId, employeeDeptId)));
        model.setAllowCancelRunningProcess(allowCancelRunningProcess);
        model.setAllowWithdrawTask(false);
        model.setAutoApprovalType(BpmAutoApproveTypeEnum.NONE.getType());
        String modelId = bpmModelService.createModel(model);
        bpmModelService.deployModel(getManagerUserId(operatorUserId, employeeDeptId), modelId);
    }

    private Long getManagerUserId(Long operatorUserId, Long employeeDeptId) {
        DeptRespDTO dept = employeeDeptId == null ? null : deptApi.getDept(employeeDeptId);
        return dept != null && dept.getLeaderUserId() != null ? dept.getLeaderUserId() : operatorUserId;
    }

}
