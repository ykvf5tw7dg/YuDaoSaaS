package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.point;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - HRM 打卡地点保存 Request VO")
@Data
public class HrmAttendancePointSaveReqVO {

    @Schema(description = "地点编号", example = "1024")
    private Long id;

    @Schema(description = "考勤组编号", example = "1024")
    private Long groupId;

    @Schema(description = "地点名称", example = "总部大楼")
    @NotBlank(message = "地点名称不能为空")
    private String name;

    @Schema(description = "定位地址", example = "上海市浦东新区")
    @NotBlank(message = "定位地址不能为空")
    private String address;

    @Schema(description = "纬度", example = "31.2304")
    @NotNull(message = "纬度不能为空")
    @DecimalMin(value = "-90", message = "纬度不能小于 -90")
    @DecimalMax(value = "90", message = "纬度不能大于 90")
    private BigDecimal latitude;

    @Schema(description = "经度", example = "121.4737")
    @NotNull(message = "经度不能为空")
    @DecimalMin(value = "-180", message = "经度不能小于 -180")
    @DecimalMax(value = "180", message = "经度不能大于 180")
    private BigDecimal longitude;

    @Schema(description = "有效打卡半径，单位米", example = "300")
    @NotNull(message = "有效打卡半径不能为空")
    @Min(value = 1, message = "有效打卡半径必须大于 0 米")
    private Integer radius;

}
