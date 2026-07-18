package cn.iocoder.yudao.module.report.controller.admin.goview.vo.record;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 数据集 Request VO")
@Data
public class GoViewRecordSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "数据集名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "用户数据")
    @jakarta.validation.constraints.NotEmpty(message = "数据集名称不能为空")
    private String name;

    @Schema(description = "数据地址（API URL）", example = "http://api.example.com/data")
    private String url;

    @Schema(description = "模块类型")
    private String dataModule;

    @Schema(description = "数据类型：1-API 2-SQL 3-WebSocket 4-MQTT 5-Public 6-Static 7-Fill 8-Flow 9-SSE 10-Parse", example = "2")
    private Integer dataType;

    @Schema(description = "HTTP 请求方法", example = "GET")
    private String dataMethod;

    @Schema(description = "请求头（JSON）")
    private String dataHeader;

    @Schema(description = "SQL 语句/数据集内容")
    private String dataData;

    @Schema(description = "数据查询表达式")
    private String dataQuery;

    @Schema(description = "数据查询类型")
    private String dataQueryType;

    @Schema(description = "数据格式化函数（JS 代码）")
    private String dataFormatter;

    @Schema(description = "WebSocket 地址")
    private String wsUrl;

    @Schema(description = "MQTT 地址")
    private String mqttUrl;

    @Schema(description = "MQTT 配置（JSON）")
    private String mqttConfig;

    @Schema(description = "备注", example = "用于用户统计")
    private String remark;
}
