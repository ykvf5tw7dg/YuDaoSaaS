package cn.iocoder.yudao.module.report.enums.goview;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

/**
 * GoView 工作空间成员角色枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum GoViewWorkspaceRoleEnum {

    OWNER("owner", "拥有者"),
    ADMIN("admin", "管理员"),
    EDITOR("editor", "编辑者"),
    VIEWER("viewer", "查看者");

    private final String role;
    private final String name;

    public static GoViewWorkspaceRoleEnum valueOfRole(String role) {
        if (role == null) {
            return null;
        }
        for (GoViewWorkspaceRoleEnum e : values()) {
            if (e.role.equals(role)) {
                return e;
            }
        }
        return null;
    }

    public static List<GoViewWorkspaceRoleEnum> allRoles() {
        return Arrays.asList(values());
    }

}
