package cn.iocoder.yudao.module.hrm.service.salary;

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

// TODO @AI：默认手动创建；这里不用处理；
/**
 * HRM 薪资默认审批模型 Service
 *
 * 仅在模型不存在时创建，不覆盖管理员在流程设计器中的后续调整
 *
 * @author 芋道源码
 */
@Service
public class HrmSalaryBpmModelService {

    private static final String HRM_CATEGORY = "hrm";
    private static final String OPERATOR_DEPT_CANDIDATE_PARAM = "operatorDeptId|1";

    @Resource
    private BpmModelService bpmModelService;
    @Resource
    private DeptApi deptApi;

    public synchronized void ensureDefaultModel(Long operatorUserId, Long operatorDeptId,
                                                String processKey, String processName,
                                                String createPath, String viewPath) {
        Model existingModel = bpmModelService.getModelList(null).stream()
                .filter(model -> Objects.equals(model.getKey(), processKey))
                .findFirst().orElse(null);
        if (existingModel != null) {
            return;
        }
        BpmSimpleModelNodeVO approveNode = new BpmSimpleModelNodeVO()
                .setId("UserTask_SalaryApprover")
                .setType(BpmSimpleModelNodeTypeEnum.APPROVE_NODE.getType())
                .setName("工资表审批")
                .setCandidateStrategy(BpmTaskCandidateStrategyEnum.FORM_DEPT_LEADER.getStrategy())
                .setCandidateParam(OPERATOR_DEPT_CANDIDATE_PARAM)
                .setApproveType(BpmUserTaskApproveTypeEnum.USER.getType())
                .setApproveMethod(BpmUserTaskApproveMethodEnum.RANDOM.getMethod())
                .setAssignStartUserHandlerType(BpmUserTaskAssignStartUserHandlerTypeEnum.SKIP.getType())
                .setAssignEmptyHandler(new BpmSimpleModelNodeVO.AssignEmptyHandler()
                        .setType(BpmUserTaskAssignEmptyHandlerTypeEnum.ASSIGN_ADMIN.getType()))
                .setReasonRequire(true)
                .setSignEnable(false);
        BpmModelSaveReqVO model = new BpmModelSaveReqVO();
        model.setSimpleModel(approveNode);
        model.setKey(processKey);
        model.setName(processName);
        model.setCategory(HRM_CATEGORY);
        model.setDescription("HRM 月度工资表审批流程，默认由发起人的部门负责人审批");
        model.setType(BpmModelTypeEnum.SIMPLE.getType());
        model.setFormType(BpmModelFormTypeEnum.CUSTOM.getType());
        model.setFormCustomCreatePath(createPath);
        model.setFormCustomViewPath(viewPath);
        model.setVisible(false);
        model.setManagerUserIds(Collections.singletonList(
                getManagerUserId(operatorUserId, operatorDeptId)));
        model.setAllowCancelRunningProcess(false);
        model.setAllowWithdrawTask(false);
        model.setAutoApprovalType(BpmAutoApproveTypeEnum.NONE.getType());
        String modelId = bpmModelService.createModel(model);
        bpmModelService.deployModel(operatorUserId, modelId);
    }

    private Long getManagerUserId(Long operatorUserId, Long operatorDeptId) {
        DeptRespDTO dept = operatorDeptId == null ? null : deptApi.getDept(operatorDeptId);
        return dept != null && dept.getLeaderUserId() != null ? dept.getLeaderUserId() : operatorUserId;
    }

}
