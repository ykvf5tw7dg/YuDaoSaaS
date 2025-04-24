package cn.iocoder.yudao.module.system.enums.logger;

import cn.hutool.core.util.ArrayUtil;
import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 登录来源的类型枚举，用来表示用户从那端登录，用于单账号登录互踢
 * 一个来源只能登录一次，前者会被踢下
 * 前提是在配置管理中开启了单账户登录
 * by panda 25.04.23
 */
@Getter
@AllArgsConstructor
public enum LoginFromTypeEnum implements ArrayValuable<Integer> {

    LOGIN_PC(100,"PC"), // 从PC端登录
    LOGIN_APP(110,"APP"), // 从APP端登录
    LOGIN_H5(120,"H5"), // 从H5端登录
    LOGIN_MINI(130,"MINI"), // 从小程序登录
    ;

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(LoginFromTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 登录来源类型
     */
    private final Integer type;

    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static String getTypeName(Integer type) {
        return Arrays.stream(values()).filter(item -> item.getType().equals(type)).findFirst().map(LoginFromTypeEnum::getName).orElse("");
    }

    public static LoginFromTypeEnum valueOf(Integer type) {
         return ArrayUtil.firstMatch(item -> item.getType().equals(type),
                values());
    }

    public static LoginFromTypeEnum getDefault() {
        return LOGIN_PC;
    }
}
