package cn.iocoder.yudao.module.system.controller.admin.webhook.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - webhook分页 Request VO")
@Data
public class WebhookPageReqVO extends PageParam {

    @Schema(description = "群名称", example = "李四")
    private String bizName;

    @Schema(description = "通证")
    private String accessToken;

    @Schema(description = "加签密钥")
    private String secret;

    @Schema(description = "类型（0:钉钉,1:企微,2:飞书）", example = "2")
    private String type;

    @Schema(description = "状态（0正常 1关闭）", example = "1")
    private String status;
    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}