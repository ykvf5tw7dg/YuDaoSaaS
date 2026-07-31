package cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 主机点位故障日志聚合 Response VO
 * <p>
 * 用于故障列表的聚合展示：同设备同点位的多条故障记录聚合为一行，
 * 包含首次上报时间、最后上报时间、上报次数。
 *
 * @author eli
 */
@Schema(description = "管理后台 - 主机点位故障日志聚合 Response VO")
@Data
public class HitchlogAggregateRespVO {

    @Schema(description = "设备ID", example = "2047220892460367873")
    private Long deviceId;

    @Schema(description = "设备名称", example = "农民公寓青鸟")
    private String deviceName;

    @Schema(description = "企业名称", example = "东莞泰恒-中堂槎窖农民公寓")
    private String companyName;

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

    @Schema(description = "故障内容（取首次上报）", example = "3号楼2单元警铃")
    private String hitchContent;

    @Schema(description = "首次上报时间")
    private LocalDateTime firstTime;

    @Schema(description = "最后上报时间")
    private LocalDateTime lastTime;

    @Schema(description = "上报次数", example = "30")
    private Long reportCount;

    @Schema(description = "故障状态（0未处理 1已处理 9主机复位）", example = "0")
    private Integer hitchStatus;

}
