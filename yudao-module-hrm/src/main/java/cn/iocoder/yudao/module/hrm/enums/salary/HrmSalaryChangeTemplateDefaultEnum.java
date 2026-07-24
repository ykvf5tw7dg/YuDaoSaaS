package cn.iocoder.yudao.module.hrm.enums.salary;

import cn.hutool.core.util.ArrayUtil;
import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 调薪模板默认状态枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum HrmSalaryChangeTemplateDefaultEnum implements ArrayValuable<Integer> {

    NO(0, "否"),
    YES(1, "是");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(HrmSalaryChangeTemplateDefaultEnum::getStatus).toArray(Integer[]::new);

    private final Integer status;
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static HrmSalaryChangeTemplateDefaultEnum valueOf(Integer status) {
        return ArrayUtil.firstMatch(item -> item.getStatus().equals(status), values());
    }

}
