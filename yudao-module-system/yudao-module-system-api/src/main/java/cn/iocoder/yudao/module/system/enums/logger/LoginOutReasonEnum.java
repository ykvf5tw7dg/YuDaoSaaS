package cn.iocoder.yudao.module.system.enums.logger;

import cn.hutool.core.util.ArrayUtil;
import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 登录退出的类型
 * by panda 25.04.23
 */
@Getter
@AllArgsConstructor
public enum LoginOutReasonEnum implements ArrayValuable<Integer> {

    LOGIN_SINGLE(100,"Single"), // 单账号登录被踢下线
    LOGIN_OTHER(900,"other"), // 其他
    ;

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(LoginOutReasonEnum::getCode).toArray(Integer[]::new);

    /**
     * 登录来源类型
     */
    private final Integer code;

    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static String getTypeName(Integer type) {
        return Arrays.stream(values()).filter(item -> item.getCode().equals(type)).findFirst().map(LoginOutReasonEnum::getName).orElse("");
    }

    public static LoginOutReasonEnum valueOf(Integer type) {
         return ArrayUtil.firstMatch(item -> item.getCode().equals(type),
                values());
    }
}
