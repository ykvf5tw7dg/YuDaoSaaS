package cn.iocoder.yudao.module.fire.controller.admin.device.pointcode.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 点码表新增/修改 Request VO")
@Data
public class PointCodeSaveReqVO {

    @Schema(description = "点位主键ID", example = "1")
    private Long id;

    @Schema(description = "所属设备ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "所属设备ID不能为空")
    private Long deviceId;

    @Schema(description = "控制器号", example = "1")
    private Integer deviceAddr;

    @Schema(description = "回路卡号")
    private Integer loopCard;

    @Schema(description = "回路地址", example = "1")
    private Integer loopAddr;

    @Schema(description = "探点地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "探点地址不能为空")
    private Integer pointAddr;

    @Schema(description = "点位二次码", example = "")
    private String deviceCode;

    @Schema(description = "点位描述", example = "1号楼A单元1层楼梯间")
    private String description;

    @Schema(description = "单元类型编码")
    private Integer unitType;

    @Schema(description = "总线：0否 1总线 99反馈", example = "0")
    private Integer totalThread;

    @Schema(description = "是否多线：0否 1是", example = "0")
    private Boolean multiThread;

    @Schema(description = "有无反馈状态")
    private Boolean threadStatus;

    @Schema(description = "0停用 1启用")
    private Boolean status;

    @Schema(description = "备注")
    private String remark;

}
