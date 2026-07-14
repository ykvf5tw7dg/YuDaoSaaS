package cn.iocoder.yudao.module.fire.enums;

/**
 * Fire 模块字典类型常量类
 * <p>
 * 字典类型使用 enum 统一字符串，方便后端使用
 */
public interface DictTypeConstants {

    /**
     * 消防设备状态
     */
    String FIRE_DEVICE_STATUS = "fire_device_status";

    /**
     * 消防设备在线状态
     */
    String FIRE_ONLINE_STATUS = "fire_online_status";

    /**
     * 消防设备类型
     */
    String FIRE_DEVICE_TYPE = "fire_device_type";

    /**
     * 网络接入方式
     */
    String FIRE_NETWORK_ACCESS_TYPE = "fire_network_access_type";

    /**
     * 接入协议
     */
    String FIRE_ACCESS_PROTOCOL = "fire_access_protocol";

    /**
     * 故障状态
     */
    String FIRE_HITCH_STATUS = "fire_hitch_status";

    /**
     * 企业性质
     */
    String FIRE_COMPANY_PROPERTY = "fire_company_property";

    /**
     * 消防等级
     */
    String FIRE_FIRE_RATING = "fire_fire_rating";

    /**
     * 企业状态
     */
    String FIRE_COMPANY_STATUS = "fire_company_status";

    /**
     * 场所状态
     */
    String FIRE_PLACE_STATUS = "fire_place_status";

    /**
     * 点码表 - 类型（切非/排烟/送风等）
     */
    String FIRE_DEVICE_POINT_UNIT_TYPE = "fire_device_point_unit_type";

    /**
     * 点码表 - 总线（非总线/总线/反馈）
     */
    String FIRE_DEVICE_POINT_TOTAL_THREAD = "fire_device_point_total_thread";

    /**
     * 点码表 - 是否多线
     */
    String FIRE_DEVICE_POINT_MULTI_THREAD = "fire_device_point_multi_thread";

}
