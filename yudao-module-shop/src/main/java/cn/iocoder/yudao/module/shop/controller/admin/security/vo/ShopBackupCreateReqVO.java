package cn.iocoder.yudao.module.shop.controller.admin.security.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - Shop 创建备份 Request VO")
@Data
public class ShopBackupCreateReqVO {

    @Schema(description = "备注", example = "手动备份")
    @Size(max = 500, message = "备注不能超过 500 个字符")
    private String remark;

    @Schema(description = "数据库密码；6 小时内重复手动备份且备份文件仍存在时必填")
    private String databasePassword;

    @Schema(description = "备份范围：full_system、shop_system、custom", example = "full_system")
    private String backupScope;

    @Schema(description = "自定义备份模块标识列表")
    private List<String> moduleKeys;

}
