package cn.iocoder.yudao.module.hrm.controller.admin.recruit.vo.candidate;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - HRM 招聘候选人分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class HrmRecruitCandidatePageReqVO extends PageParam {

    @Schema(description = "候选人姓名，模糊匹配", example = "张")
    private String name;

    @Schema(description = "手机，模糊匹配", example = "156")
    private String mobile;

    @Schema(description = "职位编号", example = "1024")
    private Long postId;

    @Schema(description = "渠道编号", example = "1")
    private Long channelId;

    @Schema(description = "候选人状态", example = "1")
    private Integer status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
