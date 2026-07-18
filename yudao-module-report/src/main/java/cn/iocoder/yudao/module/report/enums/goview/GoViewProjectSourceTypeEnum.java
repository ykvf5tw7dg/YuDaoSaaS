package cn.iocoder.yudao.module.report.enums.goview;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

/**
 * GoView 项目来源类型枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum GoViewProjectSourceTypeEnum {

    CREATED("created", "创建"),
    IMPORTED("imported", "导入"),
    COPIED("copied", "复制"),
    FIGMA("figma", "Figma导入");

    private final String type;
    private final String name;

    public static GoViewProjectSourceTypeEnum valueOfType(String type) {
        if (type == null) {
            return null;
        }
        for (GoViewProjectSourceTypeEnum e : values()) {
            if (e.type.equals(type)) {
                return e;
            }
        }
        return null;
    }

    public static List<GoViewProjectSourceTypeEnum> allTypes() {
        return Arrays.asList(values());
    }

}
