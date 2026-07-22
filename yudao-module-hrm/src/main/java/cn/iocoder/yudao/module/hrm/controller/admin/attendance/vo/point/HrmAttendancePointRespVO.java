package cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.point;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - HRM 打卡地点 Response VO")
@Data
public class HrmAttendancePointRespVO {

    @Schema(description = "地点编号", example = "1024")
    private Long id;

    @Schema(description = "考勤组编号", example = "1024")
    private Long groupId;

    @Schema(description = "地点名称", example = "总部大楼")
    private String name;

    @Schema(description = "定位地址", example = "上海市浦东新区")
    private String address;

    @Schema(description = "纬度", example = "31.2304")
    private BigDecimal latitude;

    @Schema(description = "经度", example = "121.4737")
    private BigDecimal longitude;

    @Schema(description = "有效打卡半径，单位米", example = "300")
    private Integer radius;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
