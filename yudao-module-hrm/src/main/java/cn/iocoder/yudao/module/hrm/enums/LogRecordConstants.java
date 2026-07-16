package cn.iocoder.yudao.module.hrm.enums;

/**
 * HRM 操作日志常量
 *
 * @author 芋道源码
 */
public interface LogRecordConstants {

    // ======================= HRM_RECRUIT_POST 招聘职位 =======================

    String HRM_RECRUIT_POST_TYPE = "HRM 招聘职位";
    String HRM_RECRUIT_POST_CREATE_SUB_TYPE = "创建招聘职位";
    String HRM_RECRUIT_POST_CREATE_SUCCESS = "创建了招聘职位【{{#createReqVO.postName}}】";
    String HRM_RECRUIT_POST_UPDATE_SUB_TYPE = "更新招聘职位";
    String HRM_RECRUIT_POST_UPDATE_SUCCESS = "更新了招聘职位【{{#updateReqVO.postName}}】: {_DIFF{#updateReqVO}}";
    String HRM_RECRUIT_POST_UPDATE_STATUS_SUB_TYPE = "更新招聘职位状态";
    String HRM_RECRUIT_POST_UPDATE_STATUS_SUCCESS = "将招聘职位【{{#recruitPost.postName}}】的状态从"
            + "【{getRecruitPostStatusName{#recruitPost.status}}】变更为了"
            + "【{getRecruitPostStatusName{#reqVO.status}}】";

    // ======================= HRM_RECRUIT_CHANNEL 招聘渠道 =======================

    String HRM_RECRUIT_CHANNEL_TYPE = "HRM 招聘渠道";
    String HRM_RECRUIT_CHANNEL_CREATE_SUB_TYPE = "创建招聘渠道";
    String HRM_RECRUIT_CHANNEL_CREATE_SUCCESS = "创建了招聘渠道【{{#createReqVO.name}}】";
    String HRM_RECRUIT_CHANNEL_UPDATE_SUB_TYPE = "更新招聘渠道";
    String HRM_RECRUIT_CHANNEL_UPDATE_SUCCESS = "更新了招聘渠道【{{#updateReqVO.name}}】: {_DIFF{#updateReqVO}}";
    String HRM_RECRUIT_CHANNEL_UPDATE_STATUS_SUB_TYPE = "更新招聘渠道状态";
    String HRM_RECRUIT_CHANNEL_UPDATE_STATUS_SUCCESS = "将招聘渠道【{{#recruitChannel.name}}】的状态从"
            + "【{getHrmCommonStatusName{#recruitChannel.status}}】变更为了"
            + "【{getHrmCommonStatusName{#statusReqVO.status}}】";
    String HRM_RECRUIT_CHANNEL_DELETE_SUB_TYPE = "删除招聘渠道";
    String HRM_RECRUIT_CHANNEL_DELETE_SUCCESS = "删除了招聘渠道【{{#recruitChannel.name}}】，并将关联员工和候选人"
            + "转移至【{{#transferRecruitChannel.name}}】";

    // ======================= HRM_RECRUIT_CANDIDATE 招聘候选人 =======================

    String HRM_RECRUIT_CANDIDATE_TYPE = "HRM 招聘候选人";
    String HRM_RECRUIT_CANDIDATE_CREATE_SUB_TYPE = "创建招聘候选人";
    String HRM_RECRUIT_CANDIDATE_CREATE_SUCCESS = "创建了招聘候选人【{{#createReqVO.name}}】";
    String HRM_RECRUIT_CANDIDATE_UPDATE_SUB_TYPE = "更新招聘候选人";
    String HRM_RECRUIT_CANDIDATE_UPDATE_SUCCESS = "更新了招聘候选人【{{#updateReqVO.name}}】: {_DIFF{#updateReqVO}}";
    String HRM_RECRUIT_CANDIDATE_DELETE_SUB_TYPE = "删除招聘候选人";
    String HRM_RECRUIT_CANDIDATE_DELETE_SUCCESS = "删除了招聘候选人【{{#recruitCandidate.name}}】";
    String HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUB_TYPE = "更新招聘候选人状态";
    String HRM_RECRUIT_CANDIDATE_UPDATE_STATUS_SUCCESS = "将招聘候选人【{{#recruitCandidate.name}}】的状态从"
            + "【{getRecruitCandidateStatusName{#recruitCandidate.status}}】变更为了"
            + "【{getRecruitCandidateStatusName{#reqVO.status}}】";
    String HRM_RECRUIT_CANDIDATE_ARRANGE_INTERVIEW_SUB_TYPE = "安排招聘面试";
    String HRM_RECRUIT_CANDIDATE_ARRANGE_INTERVIEW_SUCCESS = "为招聘候选人【{{#recruitCandidate.name}}】安排了第"
            + "【{{#stageNumber}}】轮面试";
    String HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUB_TYPE = "更新招聘候选人应聘职位";
    String HRM_RECRUIT_CANDIDATE_UPDATE_POST_SUCCESS = "将招聘候选人【{{#recruitCandidate.name}}】的应聘职位变更为"
            + "【{{#recruitPost.postName}}】";
    String HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUB_TYPE = "更新招聘候选人招聘渠道";
    String HRM_RECRUIT_CANDIDATE_UPDATE_CHANNEL_SUCCESS = "将招聘候选人【{{#recruitCandidate.name}}】的招聘渠道变更为"
            + "【{{#recruitChannel.name}}】";
    String HRM_RECRUIT_CANDIDATE_ELIMINATE_SUB_TYPE = "淘汰招聘候选人";
    String HRM_RECRUIT_CANDIDATE_ELIMINATE_SUCCESS = "淘汰了招聘候选人【{{#recruitCandidate.name}}】，原因："
            + "【{{#reqVO.eliminate}}】";
    String HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUB_TYPE = "招聘候选人转员工";
    String HRM_RECRUIT_CANDIDATE_CONVERT_EMPLOYEE_SUCCESS = "将招聘候选人【{{#recruitCandidate.name}}】转为员工，"
            + "员工编号为【{{#employeeId}}】";

}
