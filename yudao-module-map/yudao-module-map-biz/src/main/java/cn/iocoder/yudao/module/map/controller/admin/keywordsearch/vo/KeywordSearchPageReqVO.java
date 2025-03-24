package cn.iocoder.yudao.module.map.controller.admin.keywordsearch.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 高德关键字搜索记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class KeywordSearchPageReqVO extends PageParam {

    @Schema(description = "描述", example = "你说的对")
    private String description;

    @Schema(description = "状态（1成功，0失败）", example = "2")
    private String status;

    @Schema(description = "状态描述")
    private String info;

    @Schema(description = "错误码")
    private String infocode;

    @Schema(description = "返回POI数量", example = "6432")
    private Integer count;

    @Schema(description = "搜索关键字")
    private String keywords;

    @Schema(description = "地点类型")
    private String types;

    @Schema(description = "搜索区域")
    private String region;

    @Schema(description = "城市限制（0否，1是）")
    private Boolean cityLimit;

    @Schema(description = "每页大小",example = "25")
    private Integer pageSize;

    @Schema(description = "页码",example = "1")
    private Integer pageNum;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}