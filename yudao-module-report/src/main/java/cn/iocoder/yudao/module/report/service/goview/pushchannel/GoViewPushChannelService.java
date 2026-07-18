package cn.iocoder.yudao.module.report.service.goview.pushchannel;

import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushChannelSaveReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.pushchannel.GoViewPushChannelDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * GoView 推送渠道 Service 接口
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
public interface GoViewPushChannelService {

    /**
     * 创建推送渠道
     *
     * @param reqVO 推送渠道信息
     * @return 新创建的推送渠道编号
     */
    Long createPushChannel(@Valid GoViewPushChannelSaveReqVO reqVO);

    /**
     * 更新推送渠道
     *
     * @param reqVO 推送渠道更新信息（必须包含 id）
     */
    void updatePushChannel(@Valid GoViewPushChannelSaveReqVO reqVO);

    /**
     * 删除推送渠道（逻辑删除）
     *
     * @param id 推送渠道编号
     */
    void deletePushChannel(Long id);

    /**
     * 获得单个推送渠道详情
     *
     * @param id 推送渠道编号
     * @return 推送渠道 DO，不存在时抛 GO_VIEW_PUSH_CHANNEL_NOT_EXISTS 异常
     */
    GoViewPushChannelDO getPushChannel(Long id);

    /**
     * 获得所有推送渠道列表
     *
     * @return 推送渠道 DO 列表
     */
    List<GoViewPushChannelDO> getPushChannelList();
}
