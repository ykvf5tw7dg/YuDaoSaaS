package cn.iocoder.yudao.module.fire.controller.admin.device.pointcode.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.fire.enums.DictTypeConstants;

@Schema(description = "管理后台 - 点码表导入 VO")
@Data
public class PointCodeImportVO {

    @ExcelProperty("所属设备ID")
    private Long deviceId;

    @ExcelProperty("控制器号")
    private Integer deviceAddr;

    @ExcelProperty("回路卡号")
    private Integer loopCard;

    @ExcelProperty("回路地址")
    private Integer loopAddr;

    @ExcelProperty("探点地址")
    private Integer pointAddr;

    @ExcelProperty("点位二次码")
    private String deviceCode;

    @ExcelProperty("点位描述")
    private String description;

    @ExcelProperty(value = "类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_DEVICE_POINT_UNIT_TYPE)
    private Integer unitType;

    @ExcelProperty(value = "总线", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_DEVICE_POINT_TOTAL_THREAD)
    private Integer totalThread;

    @ExcelProperty(value = "是否多线", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_DEVICE_POINT_MULTI_THREAD)
    private Boolean multiThread;

    @ExcelProperty("备注")
    private String remark;

}
