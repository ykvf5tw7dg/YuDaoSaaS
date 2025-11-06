package cn.iocoder.yudao.module.note.controller.admin.publishconfig.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 发布配置分页 Request VO")
@Data
public class PublishConfigPageReqVO extends PageParam {

    @Schema(description = "配置名称", example = "张三")
    private String name;

    @Schema(description = "关联店铺id", example = "6226")
    private Long shopId;

    @Schema(description = "笔记场景")
    private String scene;

    @Schema(description = "发布模式(1.智能，2.手动)")
    private Integer publishMode;

    @Schema(description = "自定义提示词")
    private String prompt;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}