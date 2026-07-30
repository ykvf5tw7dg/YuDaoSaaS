package cn.iocoder.yudao.module.hrm.enums.employee;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * HRM 员工待办筛选类型枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum HrmEmployeeTodoTypeEnum implements ArrayValuable<Integer> {

    // TODO @AI：注释说明下，尾注释就 ok 了。这个场景
    PENDING_LEAVE(2),
    CONTRACT_EXPIRE(3),
    REGULAR(4),
    PENDING_ENTRY(5),
    BIRTHDAY(6);

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(HrmEmployeeTodoTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 类型
     */
    private final Integer type;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

}
