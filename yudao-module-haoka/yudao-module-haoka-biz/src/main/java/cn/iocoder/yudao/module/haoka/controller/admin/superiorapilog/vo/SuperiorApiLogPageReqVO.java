package cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 订单接口记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class SuperiorApiLogPageReqVO extends PageParam {

    @Schema(description = "上游接口ID", example = "3797")
    private Long haokaSuperiorApiId;

    @Schema(description = "订单ID", example = "32388")
    private Long haokaOrderId;

    @Schema(description = "产品ID", example = "17935")
    private Long haokaProductId;

    @Schema(description = "请求时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] time;

    @Schema(description = "接口类型:提单/查单/回调", example = "2")
    private Integer apiType;

    @Schema(description = "URl", example = "https://www.iocoder.cn")
    private String url;

    @Schema(description = "参数")
    private String param;

    @Schema(description = "响应")
    private String response;

    @Schema(description = "成功")
    private Boolean success;

    @Schema(description = "备注")
    private String innerNote;

    @Schema(description = "错误")
    private String errorInfo;

    @Schema(description = "部门ID", example = "25249")
    private Long deptId;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
