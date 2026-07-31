package cn.iocoder.yudao.module.system.service.voice;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.channel.VoiceChannelPageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.channel.VoiceChannelSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceChannelDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 语音渠道 Service 接口
 *
 * @author eli
 */
public interface VoiceChannelService {

    /**
     * 创建语音渠道
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createVoiceChannel(@Valid VoiceChannelSaveReqVO createReqVO);

    /**
     * 更新语音渠道
     *
     * @param updateReqVO 更新信息
     */
    void updateVoiceChannel(@Valid VoiceChannelSaveReqVO updateReqVO);

    /**
     * 删除语音渠道
     *
     * @param id 编号
     */
    void deleteVoiceChannel(Long id);

    /**
     * 批量删除语音渠道
     *
     * @param ids 编号数组
     */
    void deleteVoiceChannelList(List<Long> ids);

    /**
     * 获得语音渠道
     *
     * @param id 编号
     * @return 语音渠道
     */
    VoiceChannelDO getVoiceChannel(Long id);

    /**
     * 获得所有语音渠道列表
     *
     * @return 语音渠道列表
     */
    List<VoiceChannelDO> getVoiceChannelList();

    /**
     * 获得语音渠道分页
     *
     * @param pageReqVO 分页查询
     * @return 语音渠道分页
     */
    PageResult<VoiceChannelDO> getVoiceChannelPage(VoiceChannelPageReqVO pageReqVO);

}
