package cn.iocoder.yudao.module.baota.controller.admin.baotainfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 客户宝塔信息新增/修改 Request VO")
@Data
public class BaotaInfoSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21187")
    private Long id;

    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "客户名称不能为空")
    private String customerName;

    @Schema(description = "宝塔面板URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    @NotEmpty(message = "宝塔面板URL不能为空")
    private String baotaUrl;

    @Schema(description = "宝塔面板账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "宝塔面板账号不能为空")
    private String username;

    @Schema(description = "宝塔面板密码（AES加密存储）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "宝塔面板密码不能为空")
    private String password;

    @Schema(description = "服务器root账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "服务器root账号不能为空")
    private String rootUsername;

    @Schema(description = "服务器root密码（AES加密存储）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "服务器root密码不能为空")
    private String rootPassword;

    @Schema(description = "MySQL账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "MySQL账号不能为空")
    private String mysqlUsername;

    @Schema(description = "MySQL密码（AES加密存储）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "MySQL密码不能为空")
    private String mysqlPassword;

    @Schema(description = "Redis密码（AES加密存储）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "Redis密码不能为空")
    private String redisPassword;

    @Schema(description = "公网IP（支持IPv4/IPv6）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "公网IP（支持IPv4/IPv6）不能为空")
    private String publicIp;

    @Schema(description = "备注", example = "随便")
    private String remark;

    @Schema(description = "状态（0正常 1停用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "状态（0正常 1停用）不能为空")
    private Integer status;

}
