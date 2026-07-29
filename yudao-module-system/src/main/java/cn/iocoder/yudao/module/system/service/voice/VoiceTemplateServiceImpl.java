package cn.iocoder.yudao.module.system.service.voice;

import cn.hutool.core.util.ReUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.system.api.voice.VoiceSendApi;
import cn.iocoder.yudao.module.system.api.voice.dto.send.VoiceSendSingleReqDTO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.template.VoiceTemplatePageReqVO;
import cn.iocoder.yudao.module.system.controller.admin.voice.vo.template.VoiceTemplateSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceChannelDO;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceTemplateDO;
import cn.iocoder.yudao.module.system.dal.mysql.voice.VoiceTemplateMapper;
import cn.hutool.json.JSONUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.system.enums.ErrorCodeConstants.*;

/**
 * 语音模板 Service 实现类
 *
 * @author eli
 */
@Service
@Slf4j
public class VoiceTemplateServiceImpl implements VoiceTemplateService {

    /**
     * 正则表达式，匹配 {} 中的变量
     */
    private static final Pattern PATTERN_PARAMS = Pattern.compile("\\{(.*?)}");

    @Resource
    private VoiceTemplateMapper voiceTemplateMapper;

    @Resource
    private VoiceChannelService voiceChannelService;

    @Resource
    private VoiceSendApi voiceSendApi;

    @Override
    public Long createVoiceTemplate(VoiceTemplateSaveReqVO createReqVO) {
        // 校验语音渠道
        validateVoiceChannel(createReqVO.getChannelId());
        // 校验模板编码是否重复
        validateVoiceTemplateCodeDuplicate(null, createReqVO.getCode());

        // 插入
        VoiceTemplateDO template = BeanUtils.toBean(createReqVO, VoiceTemplateDO.class);
        template.setParams(parseTemplateContentParams(template.getContent()));
        voiceTemplateMapper.insert(template);
        // 返回
        return template.getId();
    }

    @Override
    public void updateVoiceTemplate(VoiceTemplateSaveReqVO updateReqVO) {
        // 校验存在
        validateVoiceTemplateExists(updateReqVO.getId());
        // 校验语音渠道
        validateVoiceChannel(updateReqVO.getChannelId());
        // 校验模板编码是否重复
        validateVoiceTemplateCodeDuplicate(updateReqVO.getId(), updateReqVO.getCode());

        // 更新
        VoiceTemplateDO updateObj = BeanUtils.toBean(updateReqVO, VoiceTemplateDO.class);
        updateObj.setParams(parseTemplateContentParams(updateObj.getContent()));
        voiceTemplateMapper.updateById(updateObj);
    }

    @Override
    public void deleteVoiceTemplate(Long id) {
        // 校验存在
        validateVoiceTemplateExists(id);
        // 删除
        voiceTemplateMapper.deleteById(id);
    }

    @Override
    public void deleteVoiceTemplateList(List<Long> ids) {
        voiceTemplateMapper.deleteByIds(ids);
    }

    private void validateVoiceTemplateExists(Long id) {
        if (voiceTemplateMapper.selectById(id) == null) {
            throw exception(VOICE_TEMPLATE_NOT_EXISTS);
        }
    }

    private VoiceChannelDO validateVoiceChannel(Long channelId) {
        VoiceChannelDO channelDO = voiceChannelService.getVoiceChannel(channelId);
        if (channelDO == null) {
            throw exception(VOICE_CHANNEL_NOT_EXISTS);
        }
        if (CommonStatusEnum.isDisable(channelDO.getStatus())) {
            throw exception(VOICE_CHANNEL_DISABLE);
        }
        return channelDO;
    }

    private void validateVoiceTemplateCodeDuplicate(Long id, String code) {
        VoiceTemplateDO template = voiceTemplateMapper.selectByCode(code);
        if (template == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id
        if (id == null) {
            throw exception(VOICE_TEMPLATE_CODE_DUPLICATE, code);
        }
        if (!template.getId().equals(id)) {
            throw exception(VOICE_TEMPLATE_CODE_DUPLICATE, code);
        }
    }

    @Override
    public VoiceTemplateDO getVoiceTemplate(Long id) {
        return voiceTemplateMapper.selectById(id);
    }

    @Override
    public PageResult<VoiceTemplateDO> getVoiceTemplatePage(VoiceTemplatePageReqVO pageReqVO) {
        return voiceTemplateMapper.selectPage(pageReqVO);
    }

    @Override
    public VoiceTemplateDO getVoiceTemplateByCode(String code) {
        return voiceTemplateMapper.selectByCode(code);
    }

    @Override
    public List<VoiceTemplateDO> getVoiceTemplateListByStatus(Integer status) {
        return voiceTemplateMapper.selectListByStatus(status);
    }

    @Override
    public Long getVoiceTemplateCountByChannelId(Long channelId) {
        return voiceTemplateMapper.selectCountByChannelId(channelId);
    }

    @Override
    public Long sendVoice(String mobile, String templateCode, Map<String, Object> templateParams) {
        // 校验模板存在
        VoiceTemplateDO template = voiceTemplateMapper.selectByCode(templateCode);
        if (template == null) {
            throw exception(VOICE_TEMPLATE_NOT_EXISTS);
        }
        // 校验渠道存在且启用
        validateVoiceChannel(template.getChannelId());
        // 发送语音（传入 templateCode，由 VoiceSendApiImpl 查找模板和渠道）
        VoiceSendSingleReqDTO reqDTO = new VoiceSendSingleReqDTO();
        reqDTO.setPhone(mobile);
        reqDTO.setTemplateCode(templateCode);
        reqDTO.setTtsParams(templateParams);
        String callId = voiceSendApi.sendSingleVoiceCall(reqDTO);
        log.info("[sendVoice][mobile({}) templateCode({}) callId({})]", mobile, templateCode, callId);
        return 0L;
    }

    private String parseTemplateContentParams(String content) {
        List<String> params = ReUtil.findAllGroup1(PATTERN_PARAMS, content);
        return JSONUtil.toJsonStr(params);
    }

}
