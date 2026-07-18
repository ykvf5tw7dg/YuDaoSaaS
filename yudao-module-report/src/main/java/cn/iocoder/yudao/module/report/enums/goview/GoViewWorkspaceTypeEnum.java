package cn.iocoder.yudao.module.report.enums.goview;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

/**
 * GoView 工作空间类型枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum GoViewWorkspaceTypeEnum {

    PERSONAL(1, "个人空间"),
    SHARED(2, "共享空间");

    private final Integer type;
    private final String name;

    public static GoViewWorkspaceTypeEnum valueOf(Integer type) {
        if (type == null) {
            return null;
        }
        for (GoViewWorkspaceTypeEnum e : values()) {
            if (e.type.equals(type)) {
                return e;
            }
        }
        return null;
    }

    public static List<GoViewWorkspaceTypeEnum> allTypes() {
        return Arrays.asList(values());
    }

}
