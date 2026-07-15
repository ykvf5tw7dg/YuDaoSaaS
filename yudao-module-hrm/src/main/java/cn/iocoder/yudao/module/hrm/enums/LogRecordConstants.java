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

}
