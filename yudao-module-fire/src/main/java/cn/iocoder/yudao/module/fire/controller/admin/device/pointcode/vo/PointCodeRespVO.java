package cn.iocoder.yudao.module.fire.controller.admin.device.pointcode.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.fire.enums.DictTypeConstants;

@Schema(description = "管理后台 - 点码表 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PointCodeRespVO {

    @Schema(description = "点位主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("点位主键ID")
    private Long id;

    @Schema(description = "所属设备ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("所属设备ID")
    private Long deviceId;

    @Schema(description = "控制器号", example = "1")
    @ExcelProperty("控制器号")
    private Integer deviceAddr;

    @Schema(description = "回路卡号")
    @ExcelProperty("回路卡号")
    private Integer loopCard;

    @Schema(description = "回路地址", example = "1")
    @ExcelProperty("回路地址")
    private Integer loopAddr;

    @Schema(description = "探点地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("探点地址")
    private Integer pointAddr;

    @Schema(description = "点位二次码", example = "")
    @ExcelProperty("点位二次码")
    private String deviceCode;

    @Schema(description = "点位描述", example = "1号楼A单元1层楼梯间")
    @ExcelProperty("点位描述")
    private String description;

    @Schema(description = "单元类型编码")
    @ExcelProperty(value = "类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_DEVICE_POINT_UNIT_TYPE)
    private Integer unitType;

    @Schema(description = "设备类型（暂不处理）")
    private String deviceUnitType;

    @Schema(description = "总线：0否 1总线 99反馈", example = "0")
    @ExcelProperty(value = "总线", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_DEVICE_POINT_TOTAL_THREAD)
    private Integer totalThread;

    @Schema(description = "是否多线：0否 1是", example = "0")
    @ExcelProperty(value = "是否多线", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_DEVICE_POINT_MULTI_THREAD)
    private Boolean multiThread;

    @Schema(description = "有无反馈状态")
    @ExcelProperty("反馈状态")
    private Boolean threadStatus;

    @Schema(description = "0停用 1启用")
    @ExcelProperty("启用状态")
    private Boolean status;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remark;

}
