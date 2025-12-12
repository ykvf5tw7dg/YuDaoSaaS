package cn.iocoder.yudao.module.iot.controller.admin.rule.vo.data.sink;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;

/**
 * IoT Database 自动建表请求 VO
 *
 * @author 芋道源码
 */
@Schema(description = "管理后台 - IoT Database 自动建表 Request VO")
@Data
public class IotDatabaseAutoCreateTableReqVO {

    @Schema(description = "数据库连接 URL", requiredMode = Schema.RequiredMode.REQUIRED, example = "jdbc:mysql://localhost:3306/ruoyi-vue-pro")
    @NotBlank(message = "数据库连接 URL 不能为空")
    private String url;

    @Schema(description = "数据库用户名", requiredMode = Schema.RequiredMode.REQUIRED, example = "root")
    @NotBlank(message = "数据库用户名不能为空")
    private String username;

    @Schema(description = "数据库密码", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @NotBlank(message = "数据库密码不能为空")
    private String password;

    @Schema(description = "数据库驱动类名", requiredMode = Schema.RequiredMode.REQUIRED, example = "com.mysql.cj.jdbc.Driver")
    @NotBlank(message = "数据库驱动类名不能为空")
    private String driverClassName;

    @Schema(description = "目标表名", requiredMode = Schema.RequiredMode.REQUIRED, example = "iot_device_data")
    @NotBlank(message = "目标表名不能为空")
    private String tableName;

    @Schema(description = "字段映射配置", requiredMode = Schema.RequiredMode.REQUIRED, example = "{\"temperature\":\"temp_value\",\"humidity\":\"humi_value\"}")
    @NotNull(message = "字段映射配置不能为空")
    private Map<String, String> fieldMapping;

    @Schema(description = "是否保存设备元数据", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    @NotNull(message = "是否保存设备元数据不能为空")
    private Boolean saveMetadata;

}
