package cn.iocoder.yudao.module.iot.service.config;

import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.iot.dal.dataobject.config.IotConfigDO;
import cn.iocoder.yudao.module.iot.dal.mysql.config.IotConfigMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * IoT 配置 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class IotConfigServiceImpl implements IotConfigService {

    /**
     * OTA 离线推送配置键
     */
    private static final String CONFIG_KEY_OTA_ALLOW_OFFLINE_PUSH = "iot.ota.allow_offline_push";

    @Resource(name = "iotConfigMapper")
    private IotConfigMapper configMapper;

    @Override
    public String getConfigValue(String configKey, String defaultValue) {
        IotConfigDO config = configMapper.selectByConfigKey(configKey);
        return config != null ? config.getConfigValue() : defaultValue;
    }

    @Override
    public boolean getConfigBool(String configKey, boolean defaultValue) {
        String value = getConfigValue(configKey, String.valueOf(defaultValue));
        return BooleanUtil.toBoolean(value);
    }

    @Override
    public void updateConfigValue(String configKey, String configValue) {
        IotConfigDO config = configMapper.selectByConfigKey(configKey);
        if (config != null) {
            // 更新已有配置
            config.setConfigValue(configValue);
            configMapper.updateById(config);
            log.info("[updateConfigValue][更新配置成功，configKey: {}, configValue: {}]", configKey, configValue);
        } else {
            // 创建新配置
            config = IotConfigDO.builder()
                    .configKey(configKey)
                    .configValue(configValue)
                    .configType("string")
                    .build();
            configMapper.insert(config);
            log.info("[updateConfigValue][创建配置成功，configKey: {}, configValue: {}]", configKey, configValue);
        }
    }

    @Override
    public boolean isAllowOtaOfflinePush() {
        return getConfigBool(CONFIG_KEY_OTA_ALLOW_OFFLINE_PUSH, true);
    }

    @Override
    public void updateOtaOfflinePushConfig(boolean allowOfflinePush) {
        updateConfigValue(CONFIG_KEY_OTA_ALLOW_OFFLINE_PUSH, String.valueOf(allowOfflinePush));
    }

}
