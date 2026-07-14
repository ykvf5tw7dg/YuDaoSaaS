package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview.HrmRecruitInterviewBatchCreateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview.HrmRecruitInterviewResultReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.interview.HrmRecruitInterviewSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitInterviewDO;

import java.util.List;

/**
 * 招聘面试 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmRecruitInterviewService {

    /**
     * 创建招聘面试
     *
     * @param createReqVO 招聘面试信息
     * @return 招聘面试编号
     */
    Long createRecruitInterview(HrmRecruitInterviewSaveReqVO createReqVO);

    /**
     * 批量创建招聘面试
     *
     * @param createReqVO 招聘面试信息
     * @return 招聘面试编号列表
     */
    List<Long> createRecruitInterviewList(HrmRecruitInterviewBatchCreateReqVO createReqVO);

    /**
     * 更新招聘面试
     *
     * @param updateReqVO 招聘面试信息
     */
    void updateRecruitInterview(HrmRecruitInterviewSaveReqVO updateReqVO);

    /**
     * 删除招聘面试
     *
     * @param id 招聘面试编号
     */
    void deleteRecruitInterview(Long id);

    /**
     * 获得招聘面试
     *
     * @param id 招聘面试编号
     * @return 招聘面试
     */
    HrmRecruitInterviewDO getRecruitInterview(Long id);

    /**
     * 获得候选人的招聘面试列表
     *
     * @param candidateId 候选人编号
     * @return 招聘面试列表
     */
    List<HrmRecruitInterviewDO> getRecruitInterviewListByCandidateId(Long candidateId);

    /**
     * 设置招聘面试结果
     *
     * @param reqVO 招聘面试结果信息
     */
    void setRecruitInterviewResult(HrmRecruitInterviewResultReqVO reqVO);

}
