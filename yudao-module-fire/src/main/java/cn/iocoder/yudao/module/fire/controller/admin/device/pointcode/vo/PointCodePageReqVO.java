package cn.iocoder.yudao.module.fire.controller.admin.device.pointcode.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

@Schema(description = "管理后台 - 点码表分页 Request VO")
@Data
public class PointCodePageReqVO extends PageParam {

    @Schema(description = "所属设备ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long deviceId;

    @Schema(description = "点位二次码", example = "")
    private String deviceCode;

    @Schema(description = "控制器号", example = "1")
    private Integer deviceAddr;

    @Schema(description = "回路号", example = "1")
    private Integer loopAddr;

    @Schema(description = "总线/反馈：0否 1总线 99反馈", example = "0")
    private Integer totalThread;

    @Schema(description = "是否多线：0否 1是", example = "0")
    private Boolean multiThread;

}
