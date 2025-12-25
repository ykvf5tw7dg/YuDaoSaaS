package cn.iocoder.yudao.module.iot.service.config;

/**
 * IoT 配置 Service 接口
 *
 * @author 芋道源码
 */
public interface IotConfigService {

    /**
     * 获取配置值（字符串）
     *
     * @param configKey 配置键
     * @param defaultValue 默认值
     * @return 配置值
     */
    String getConfigValue(String configKey, String defaultValue);

    /**
     * 获取配置值（布尔）
     *
     * @param configKey 配置键
     * @param defaultValue 默认值
     * @return 配置值
     */
    boolean getConfigBool(String configKey, boolean defaultValue);

    /**
     * 更新配置值
     *
     * @param configKey 配置键
     * @param configValue 配置值
     */
    void updateConfigValue(String configKey, String configValue);

    /**
     * 是否允许 OTA 离线推送
     *
     * @return true-允许，false-不允许
     */
    boolean isAllowOtaOfflinePush();

    /**
     * 更新 OTA 离线推送配置
     *
     * @param allowOfflinePush 是否允许离线推送
     */
    void updateOtaOfflinePushConfig(boolean allowOfflinePush);

}
