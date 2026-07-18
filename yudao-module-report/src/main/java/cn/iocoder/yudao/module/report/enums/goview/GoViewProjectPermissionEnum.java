package cn.iocoder.yudao.module.report.enums.goview;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * GoView 项目协作权限。
 */
@Getter
@AllArgsConstructor
public enum GoViewProjectPermissionEnum {

    VIEW("view", "查看"),
    EDIT("edit", "编辑");

    private final String permission;
    private final String name;

    public static GoViewProjectPermissionEnum valueOfPermission(String permission) {
        if (permission == null) {
            return null;
        }
        for (GoViewProjectPermissionEnum value : values()) {
            if (value.permission.equals(permission)) {
                return value;
            }
        }
        return null;
    }
}
