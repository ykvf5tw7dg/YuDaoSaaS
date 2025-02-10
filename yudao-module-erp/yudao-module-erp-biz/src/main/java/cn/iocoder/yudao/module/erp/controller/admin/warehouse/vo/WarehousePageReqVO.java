package cn.iocoder.yudao.module.erp.controller.admin.warehouse.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 仓库分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarehousePageReqVO extends PageParam {

    @Schema(description = "仓库名称", example = "王五")
    private String name;

    @Schema(description = "仓库地址")
    private String address;

    @Schema(description = "排序")
    private Long sort;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

    @Schema(description = "负责人")
    private String principal;

    @Schema(description = "仓储费，单位：元", example = "31706")
    private BigDecimal warehousePrice;

    @Schema(description = "搬运费，单位：元", example = "24093")
    private BigDecimal truckagePrice;

    @Schema(description = "开启状态", example = "1")
    private Integer status;

    @Schema(description = "是否默认", example = "2")
    private Boolean defaultStatus;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}