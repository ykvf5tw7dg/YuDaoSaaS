package cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @Author gnomeshgh
 * @Date 2025/9/15
 */
@Schema(description = "INFRA后台 - 编码生成规则组成分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AutoCodePartPageReqVO extends PageParam
{

    @Schema(description = "规则ID")
    private Long ruleId;

    @Schema(description = "分段编号")
    private String partCode;

    @Schema(description = "分段名称", example = "李四")
    private String partName;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
