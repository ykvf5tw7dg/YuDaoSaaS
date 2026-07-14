package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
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
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitCandidateDO;

import java.util.Collection;
import java.util.List;

/**
 * 招聘候选人 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmRecruitCandidateService {

    /**
     * 创建招聘候选人
     *
     * @param createReqVO 候选人信息
     * @return 候选人编号
     */
    Long createRecruitCandidate(HrmRecruitCandidateSaveReqVO createReqVO);

    /**
     * 更新招聘候选人
     *
     * @param updateReqVO 候选人信息
     */
    void updateRecruitCandidate(HrmRecruitCandidateSaveReqVO updateReqVO);

    /**
     * 删除招聘候选人
     *
     * @param id 候选人编号
     */
    void deleteRecruitCandidate(Long id);

    /**
     * 批量删除招聘候选人
     *
     * @param ids 候选人编号数组
     */
    void deleteRecruitCandidateList(List<Long> ids);

    /**
     * 获得招聘候选人
     *
     * @param id 候选人编号
     * @return 招聘候选人
     */
    HrmRecruitCandidateDO getRecruitCandidate(Long id);

    /**
     * 获得招聘候选人分页列表
     *
     * @param pageReqVO 分页查询
     * @return 招聘候选人分页列表
     */
    PageResult<HrmRecruitCandidateDO> getRecruitCandidatePage(HrmRecruitCandidatePageReqVO pageReqVO);

    /**
     * 校验招聘候选人是否存在
     *
     * @param id 候选人编号
     * @return 招聘候选人
     */
    HrmRecruitCandidateDO validateRecruitCandidate(Long id);

    /**
     * 校验招聘候选人是否存在
     *
     * @param ids 候选人编号数组
     */
    void validateRecruitCandidateList(Collection<Long> ids);

    /**
     * 更新招聘候选人的面试状态和轮次
     *
     * @param id 候选人编号
     * @param stageNumber 面试轮次
     */
    void updateRecruitCandidateInterview(Long id, Integer stageNumber);

    /**
     * 更新招聘候选人状态
     *
     * @param reqVO 候选人状态信息
     */
    void updateRecruitCandidateStatus(HrmRecruitCandidateStatusReqVO reqVO);

    /**
     * 批量更新招聘候选人状态
     *
     * @param reqVO 候选人状态信息
     */
    void batchUpdateRecruitCandidateStatus(HrmRecruitCandidateBatchStatusReqVO reqVO);

    /**
     * 更新招聘候选人的招聘职位
     *
     * @param reqVO 候选人招聘职位信息
     */
    void updateRecruitCandidatePost(HrmRecruitCandidatePostReqVO reqVO);

    /**
     * 批量更新招聘候选人的招聘职位
     *
     * @param reqVO 候选人招聘职位信息
     */
    void batchUpdateRecruitCandidatePost(HrmRecruitCandidateBatchPostReqVO reqVO);

    /**
     * 更新招聘候选人的招聘渠道
     *
     * @param reqVO 候选人招聘渠道信息
     */
    void updateRecruitCandidateChannel(HrmRecruitCandidateChannelReqVO reqVO);

    /**
     * 批量更新招聘候选人的招聘渠道
     *
     * @param reqVO 候选人招聘渠道信息
     */
    void batchUpdateRecruitCandidateChannel(HrmRecruitCandidateBatchChannelReqVO reqVO);

    /**
     * 淘汰招聘候选人
     *
     * @param reqVO 候选人淘汰信息
     */
    void eliminateRecruitCandidate(HrmRecruitCandidateEliminateReqVO reqVO);

    /**
     * 将招聘候选人转为员工
     *
     * @param reqVO 候选人入职信息
     * @return 员工编号
     */
    Long convertRecruitCandidateToEmployee(HrmRecruitCandidateEntryReqVO reqVO);

    /**
     * 获得符合清理条件的招聘候选人编号列表
     *
     * @param status 候选人状态
     * @param days 状态持续天数
     * @return 候选人编号列表
     */
    List<Long> getCleanRecruitCandidateIds(Integer status, Integer days);

    /**
     * 获得招聘候选人状态统计列表
     *
     * @return 状态统计列表
     */
    List<HrmRecruitStatusCountRespVO> getRecruitCandidateStatusCount();

}
