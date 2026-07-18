package cn.iocoder.yudao.module.oa.controller.admin.document.vo.document;

import lombok.*;

import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 公文分页 Request VO")
@Data
public class DocumentPageReqVO extends PageParam {

    @Schema(description = "标题")
    private String title;

    @Schema(description = "文号（如 XX字〔2026〕1号）", example = "XX字〔2026〕1号")
    private String docNumber;

    @Schema(description = "公文类型（incoming-收文，outgoing-发文，internal-内部签报）")
    private String docType;

    @Schema(description = "密级（public-公开，internal-内部，confidential-机密，secret-秘密）")
    private String securityLevel;

    @Schema(description = "紧急程度（normal-普通，urgent-加急，emergency-特急）")
    private String urgency;

    @Schema(description = "状态（draft-草稿，published-已发布，archived-已归档）")
    private String status;

    @Schema(description = "标签")
    private String tags;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
