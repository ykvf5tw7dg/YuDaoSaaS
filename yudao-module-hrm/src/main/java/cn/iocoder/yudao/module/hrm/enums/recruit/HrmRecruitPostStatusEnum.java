package cn.iocoder.yudao.module.hrm.enums.recruit;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 招聘职位状态枚举
 */
@Getter
@AllArgsConstructor
public enum HrmRecruitPostStatusEnum implements ArrayValuable<Integer> {

    STOPPED(0, "停止"),
    ENABLED(1, "启用");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(HrmRecruitPostStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 状态
     */
    private final Integer status;
    /**
     * 名字
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

}
