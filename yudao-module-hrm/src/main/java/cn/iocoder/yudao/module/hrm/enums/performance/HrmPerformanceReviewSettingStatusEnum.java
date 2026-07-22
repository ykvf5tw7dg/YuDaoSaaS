package cn.iocoder.yudao.module.hrm.enums.performance;

import cn.hutool.core.util.ArrayUtil;
import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 绩效评分设置状态枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum HrmPerformanceReviewSettingStatusEnum implements ArrayValuable<Integer> {

    DISABLED(0, "关闭"),
    ENABLED(1, "开启");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(HrmPerformanceReviewSettingStatusEnum::getStatus).toArray(Integer[]::new);

    /**
     * 状态
     */
    private final Integer status;
    /**
     * 名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmPerformanceReviewSettingStatusEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }

}
