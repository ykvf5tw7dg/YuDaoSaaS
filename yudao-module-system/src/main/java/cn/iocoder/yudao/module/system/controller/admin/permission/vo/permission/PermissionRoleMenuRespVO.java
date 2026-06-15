package cn.iocoder.yudao.module.system.controller.admin.permission.vo.permission;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Schema(description = "管理后台 - 角色菜单权限 Response VO")
@Data
public class PermissionRoleMenuRespVO {

    @Schema(description = "菜单树")
    private List<MenuNodeVO> menus;

    @Schema(description = "角色已授权的菜单编号")
    private Set<Long> checkedMenuIds;

    @Schema(description = "管理后台 - 角色菜单权限菜单节点 VO")
    @Data
    public static class MenuNodeVO {

        @Schema(description = "菜单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "10001")
        private Long id;

        @Schema(description = "菜单名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "系统管理")
        private String name;

        @Schema(description = "父菜单 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "10000")
        private Long parentId;

        @Schema(description = "类型，参见 MenuTypeEnum 枚举类", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
        private Integer type;

        @Schema(description = "子菜单")
        private List<MenuNodeVO> children = new ArrayList<>();

    }

}
