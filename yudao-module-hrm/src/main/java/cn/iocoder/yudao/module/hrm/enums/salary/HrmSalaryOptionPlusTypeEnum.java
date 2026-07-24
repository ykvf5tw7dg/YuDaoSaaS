package cn.iocoder.yudao.module.hrm.enums.salary;

import cn.hutool.core.util.ArrayUtil;
import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 薪资项加减类型枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum HrmSalaryOptionPlusTypeEnum implements ArrayValuable<Integer> {

    MINUS(0, "减项"),
    ADD(1, "加项"),
    CALCULATED(2, "计算项");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(HrmSalaryOptionPlusTypeEnum::getType).toArray(Integer[]::new);

    private final Integer type;
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmSalaryOptionPlusTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }

}
