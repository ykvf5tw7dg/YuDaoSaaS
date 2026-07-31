package cn.iocoder.yudao.module.fire.controller.admin.feedbacklog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 反馈日志新增/修改 Request VO")
@Data
public class FeedbacklogSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "设备ID", example = "2047220892460367873")
    private Long deviceId;

    @Schema(description = "设备名称", example = "农民公寓青鸟")
    private String deviceName;

    @Schema(description = "设备SN", example = "888C5F194CA7")
    private String deviceSn;

    @Schema(description = "设备型号名称", example = "北大青鸟")
    private String deviceTypeName;

    @Schema(description = "企业名称", example = "东莞泰恒-中堂槎窖农民公寓")
    private String companyName;

    @Schema(description = "场所ID", example = "2026859613132959745")
    private Long placeId;

    @Schema(description = "场所名称", example = "默认场所")
    private String placeName;

    @Schema(description = "主机编号", example = "1")
    private Integer deviceAddr;

    @Schema(description = "回路编号", example = "1")
    private Integer loopAddr;

    @Schema(description = "探点地址", example = "146")
    private Integer pointAddr;

    @Schema(description = "控制编号", example = "1")
    private Integer ctrlNo;

    @Schema(description = "二次码", example = "")
    private String deviceCode;

    @Schema(description = "反馈类型（事件 eventType hex，如 0001/0009/000a 等）", example = "0001")
    private String feedbackType;

    @Schema(description = "反馈内容", example = "故障恢复")
    private String feedbackContent;

    @Schema(description = "反馈发生时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime feedbackTime;

    @Schema(description = "来源 0设备上报 1平台手动", example = "0")
    private Integer source;

    @Schema(description = "备注")
    private String remark;

}
