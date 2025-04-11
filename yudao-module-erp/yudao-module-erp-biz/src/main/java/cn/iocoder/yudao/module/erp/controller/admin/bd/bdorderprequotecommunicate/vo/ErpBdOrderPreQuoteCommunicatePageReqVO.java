package cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - erp商务预报价沟通分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpBdOrderPreQuoteCommunicatePageReqVO extends PageParam {

    @Schema(description = "类型", example = "25714")
    private Integer typeId;

    @Schema(description = "评论者id", example = "2407")
    private Long speakerId;

    @Schema(description = "被回复者id", example = "18962")
    private Long toId;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "流程实例编号", example = "19256")
    private String processInstanceId;

}