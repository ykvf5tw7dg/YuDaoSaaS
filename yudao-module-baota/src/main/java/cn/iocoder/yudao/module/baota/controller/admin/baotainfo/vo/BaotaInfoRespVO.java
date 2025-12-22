package cn.iocoder.yudao.module.baota.controller.admin.baotainfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 客户宝塔信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class BaotaInfoRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21187")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "客户名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("客户名称")
    private String customerName;

    @Schema(description = "宝塔面板URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.iocoder.cn")
    @ExcelProperty("宝塔面板URL")
    private String baotaUrl;

    @Schema(description = "宝塔面板账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("宝塔面板账号")
    private String username;

    @Schema(description = "宝塔面板密码（AES加密存储）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("宝塔面板密码")
    private String password;

    @Schema(description = "服务器root账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("服务器root账号")
    private String rootUsername;

    @Schema(description = "服务器root密码（AES加密存储）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("服务器root密码")
    private String rootPassword;

    @Schema(description = "MySQL账号", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("MySQL账号")
    private String mysqlUsername;

    @Schema(description = "MySQL密码（AES加密存储）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("MySQL密码")
    private String mysqlPassword;

    @Schema(description = "Redis密码（AES加密存储）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("Redis密码")
    private String redisPassword;

    @Schema(description = "公网IP（支持IPv4/IPv6）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("公网IP（支持IPv4/IPv6）")
    private String publicIp;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "状态（0正常 1停用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "状态（0正常 1停用）", converter = DictConvert.class)
    @DictFormat("common_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
