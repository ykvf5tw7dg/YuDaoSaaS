package cn.iocoder.yudao.module.hrm.enums.employee;

import cn.hutool.core.util.ArrayUtil;
import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工加班类型枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeOvertimeTypeEnum implements ArrayValuable<Integer> {

    WORKDAY(1, "工作日加班"),
    REST_DAY(2, "休息日加班");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(HrmEmployeeOvertimeTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 类型
     */
    private final Integer type;
    /**
     * 名字
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmEmployeeOvertimeTypeEnum valueOf(Integer type) {
        return ArrayUtil.firstMatch(item -> item.getType().equals(type), values());
    }

}
