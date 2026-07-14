package cn.iocoder.yudao.module.hrm.service.recruit;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelCreateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.channel.HrmRecruitChannelSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.recruit.HrmRecruitChannelDO;

import java.util.List;

/**
 * 招聘渠道 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmRecruitChannelService {

    /**
     * 创建招聘渠道
     *
     * @param createReqVO 招聘渠道信息
     * @return 招聘渠道编号
     */
    Long createRecruitChannel(HrmRecruitChannelCreateReqVO createReqVO);

    /**
     * 更新招聘渠道
     *
     * @param updateReqVO 招聘渠道信息
     */
    void updateRecruitChannel(HrmRecruitChannelSaveReqVO updateReqVO);

    /**
     * 删除招聘渠道
     *
     * @param id 招聘渠道编号
     */
    void deleteRecruitChannel(Long id);

    /**
     * 获得招聘渠道
     *
     * @param id 招聘渠道编号
     * @return 招聘渠道
     */
    HrmRecruitChannelDO getRecruitChannel(Long id);

    /**
     * 获得招聘渠道分页列表
     *
     * @param pageReqVO 分页查询
     * @return 招聘渠道分页列表
     */
    PageResult<HrmRecruitChannelDO> getRecruitChannelPage(HrmRecruitChannelPageReqVO pageReqVO);

    /**
     * 获得招聘渠道精简列表
     *
     * @return 招聘渠道精简列表
     */
    List<HrmRecruitChannelDO> getRecruitChannelSimpleList();

}
