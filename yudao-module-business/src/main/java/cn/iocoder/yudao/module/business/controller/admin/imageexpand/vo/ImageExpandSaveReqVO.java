package cn.iocoder.yudao.module.business.controller.admin.imageexpand.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import java.time.LocalDateTime;
import java.util.*;

import org.springframework.format.annotation.DateTimeFormat;

@Schema(description = "管理后台 - 图片扩展新增/修改 Request VO")
@Data
public class ImageExpandSaveReqVO {

    @Schema(description = "分类ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28771")
    private Long id;

    private String name;

    @Schema(description = "输入图片列表")
    private List<String> inputs;

    @Schema(description = "提示词")
    private String prompt;

    @Schema(description = "图片大小")
    private String size;

    @Schema(description = "输出图片列表")
    private List<String> outputs;   

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "错误信息")
    private String err;

    @Schema(description = "完成时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime finishTime;
}