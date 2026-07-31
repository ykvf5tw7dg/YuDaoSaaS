package cn.iocoder.yudao.module.system.framework.voice.client;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceChannelDO;
import cn.iocoder.yudao.module.system.service.voice.VoiceChannelService;
import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.dyvmsapi.model.v20170525.SingleCallByTtsRequest;
import com.aliyuncs.dyvmsapi.model.v20170525.SingleCallByTtsResponse;
import com.aliyuncs.profile.DefaultProfile;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 阿里云语音通知客户端
 * <p>
 * 封装阿里云语音服务 VMS 的 SingleCallByTts API，实现文本转语音呼叫。
 * 根据 channelId 从数据库读取渠道配置，动态初始化 IAcsClient。
 */
@Slf4j
@Component
public class AliyunVoiceClient {

    @Resource
    private VoiceChannelService voiceChannelService;

    /**
     * 缓存 IAcsClient，按 channelId
     */
    private final Map<Long, IAcsClient> clientCache = new ConcurrentHashMap<>();

    /**
     * 缓存渠道配置，按 channelId
     */
    private final Map<Long, VoiceChannelDO> channelCache = new ConcurrentHashMap<>();

    /**
     * 根据 channelId 获取或创建 IAcsClient
     */
    private IAcsClient getAcsClient(Long channelId) {
        return clientCache.computeIfAbsent(channelId, id -> {
            VoiceChannelDO channel = voiceChannelService.getVoiceChannel(id);
            if (channel == null) {
                throw new IllegalArgumentException("语音渠道不存在: " + id);
            }
            channelCache.put(id, channel);
            DefaultProfile profile = DefaultProfile.getProfile(
                    "cn-hangzhou",
                    channel.getAccessKeyId(),
                    channel.getAccessKeySecret()
            );
            return new DefaultAcsClient(profile);
        });
    }

    /**
     * 获取渠道的被叫显号
     */
    private String getCalledShowNumber(Long channelId) {
        VoiceChannelDO channel = channelCache.computeIfAbsent(channelId,
                id -> voiceChannelService.getVoiceChannel(id));
        return channel != null ? channel.getCalledShowNumber() : null;
    }

    /**
     * 发起文本转语音呼叫
     *
     * @param channelId 语音渠道编号
     * @param phone     被叫手机号
     * @param ttsCode   TTS 模板 Code
     * @param ttsParams TTS 模板参数
     * @return 呼叫记录 ID（阿里云返回的 CallId）
     */
    public String singleCallByTts(Long channelId, String phone, String ttsCode, Map<String, Object> ttsParams) {
        try {
            IAcsClient acsClient = getAcsClient(channelId);
            String calledShowNumber = getCalledShowNumber(channelId);

            SingleCallByTtsRequest request = new SingleCallByTtsRequest();
            if (calledShowNumber != null && !calledShowNumber.isEmpty()) {
                request.setCalledShowNumber(calledShowNumber);
            }
            request.setCalledNumber(phone);
            request.setTtsCode(ttsCode);
            if (ttsParams != null && !ttsParams.isEmpty()) {
                // 阿里云 TTS 参数格式为 JSON 字符串
                request.setTtsParam(JsonUtils.toJsonString(ttsParams));
            }
            SingleCallByTtsResponse response = acsClient.getAcsResponse(request);
            log.info("[AliyunVoiceClient][singleCallByTts] 呼叫成功 phone={}, callId={}",
                    phone, response.getCallId());
            return response.getCallId();
        } catch (Exception e) {
            log.error("[AliyunVoiceClient][singleCallByTts] 呼叫失败 phone={}", phone, e);
            return null;
        }
    }

    /**
     * 清除渠道缓存（渠道更新/删除时调用）
     *
     * @param channelId 语音渠道编号
     */
    public void clearCache(Long channelId) {
        clientCache.remove(channelId);
        channelCache.remove(channelId);
    }

}
