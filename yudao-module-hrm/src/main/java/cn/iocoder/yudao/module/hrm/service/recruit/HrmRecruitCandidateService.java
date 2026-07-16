package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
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
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitCandidateDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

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
    HrmRecruitCandidateDO validateRecruitCandidateExists(Long id);

    /**
     * 校验招聘候选人是否存在
     *
     * @param ids 候选人编号集合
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
    void updateRecruitCandidateStatusList(HrmRecruitCandidateStatusListReqVO reqVO);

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
    void updateRecruitCandidatePostList(HrmRecruitCandidatePostListReqVO reqVO);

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
    void updateRecruitCandidateChannelList(HrmRecruitCandidateChannelListReqVO reqVO);

    /**
     * 将指定招聘渠道的候选人迁移到新渠道
     *
     * @param channelId 原招聘渠道编号
     * @param newChannelId 新招聘渠道编号
     */
    void updateRecruitCandidateChannelByChannelId(Long channelId, Long newChannelId);

    /**
     * 淘汰招聘候选人
     *
     * @param reqVO 候选人淘汰信息
     */
    void eliminateRecruitCandidate(HrmRecruitCandidateEliminateReqVO reqVO);

    /**
     * 批量淘汰招聘候选人
     *
     * @param reqVO 候选人淘汰信息
     */
    void eliminateRecruitCandidateList(HrmRecruitCandidateEliminateListReqVO reqVO);

    /**
     * 将招聘候选人转为员工
     *
     * @param reqVO 候选人入职信息
     * @return 员工编号
     */
    Long convertRecruitCandidateToEmployee(HrmRecruitCandidateEntryReqVO reqVO);

    /**
     * 获得符合清理条件的招聘候选人列表
     *
     * @param reqVO 清理条件
     * @return 候选人列表
     */
    List<HrmRecruitCandidateDO> getCleanRecruitCandidateList(HrmRecruitCandidateCleanReqVO reqVO);

    /**
     * 获得招聘职位的已入职候选人数
     *
     * @param postIds 招聘职位编号集合
     * @return 招聘职位编号与已入职候选人数的映射
     */
    Map<Long, Long> getJoinedCandidateCountMap(Collection<Long> postIds);

    /**
     * 获得招聘候选人状态统计列表
     *
     * @param pageReqVO 分页查询
     * @return 状态与数量的映射
     */
    Map<Integer, Long> getRecruitCandidateStatusCount(HrmRecruitCandidatePageReqVO pageReqVO);

}
