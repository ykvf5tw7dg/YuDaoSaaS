package cn.iocoder.yudao.module.system.service.voice;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.template.VoiceTemplatePageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.template.VoiceTemplateSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceTemplateDO;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

/**
 * 语音模板 Service 接口
 *
 * @author eli
 */
public interface VoiceTemplateService {

    /**
     * 创建语音模板
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createVoiceTemplate(@Valid VoiceTemplateSaveReqVO createReqVO);

    /**
     * 更新语音模板
     *
     * @param updateReqVO 更新信息
     */
    void updateVoiceTemplate(@Valid VoiceTemplateSaveReqVO updateReqVO);

    /**
     * 删除语音模板
     *
     * @param id 编号
     */
    void deleteVoiceTemplate(Long id);

    /**
     * 批量删除语音模板
     *
     * @param ids 编号数组
     */
    void deleteVoiceTemplateList(List<Long> ids);

    /**
     * 获得语音模板
     *
     * @param id 编号
     * @return 语音模板
     */
    VoiceTemplateDO getVoiceTemplate(Long id);

    /**
     * 获得语音模板分页
     *
     * @param pageReqVO 分页查询
     * @return 语音模板分页
     */
    PageResult<VoiceTemplateDO> getVoiceTemplatePage(VoiceTemplatePageReqVO pageReqVO);

    /**
     * 根据模板编码获得语音模板
     *
     * @param code 模板编码
     * @return 语音模板
     */
    VoiceTemplateDO getVoiceTemplateByCode(String code);

    /**
     * 获得指定状态的语音模板列表
     *
     * @param status 状态
     * @return 语音模板列表
     */
    List<VoiceTemplateDO> getVoiceTemplateListByStatus(Integer status);

    /**
     * 获得指定语音渠道下的语音模板数量
     *
     * @param channelId 语音渠道编号
     * @return 数量
     */
    Long getVoiceTemplateCountByChannelId(Long channelId);

    /**
     * 发送语音（测试发送）
     *
     * @param mobile 手机号
     * @param templateCode 模板编码
     * @param templateParams 模板参数
     * @return 发送日志编号
     */
    Long sendVoice(String mobile, String templateCode, Map<String, Object> templateParams);

}
