package cn.iocoder.yudao.module.hrm.enums.performance;

import cn.hutool.core.util.ArrayUtil;
import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 绩效审批流程类型枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum HrmPerformanceApprovalProcessTypeEnum implements ArrayValuable<Integer> {

    RESULT_AUDIT(1, "结果审核"),
    APPEAL(2, "申诉确认");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(HrmPerformanceApprovalProcessTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 类型
     */
    private final Integer type;
    /**
     * 名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmPerformanceApprovalProcessTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }

}
