package cn.iocoder.yudao.module.iot.core.enums;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * IoT 离线消息状态枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum IotPullMessageStatusEnum implements ArrayValuable<Integer> {

    /**
     * 待拉取：消息已存储，等待设备拉取
     */
    PENDING(0, "待拉取"),

    /**
     * 已拉取：设备已拉取但未确认
     */
    PULLED(1, "已拉取"),

    /**
     * 已确认：设备已确认处理
     */
    CONFIRMED(2, "已确认"),

    /**
     * 已过期：消息超过有效期或重试次数超限
     */
    EXPIRED(3, "已过期");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(IotPullMessageStatusEnum::getStatus)
            .toArray(Integer[]::new);

    /**
     * 状态值
     */
    private final Integer status;

    /**
     * 状态名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

}
