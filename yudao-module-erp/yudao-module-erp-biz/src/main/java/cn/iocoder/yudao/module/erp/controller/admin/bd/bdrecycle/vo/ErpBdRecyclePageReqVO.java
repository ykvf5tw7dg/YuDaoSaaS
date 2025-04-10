package cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 回收单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpBdRecyclePageReqVO extends PageParam {

    @Schema(description = "回收单编号")
    private String no;

    @Schema(description = "父回收单编号", example = "从本表中if_parent为true")
    private String parentNo;

    @Schema(description = "回收状态", example = "2")
    private Integer status;

    @Schema(description = "回收类型", example = "1")
    private Integer type;

    @Schema(description = "供应商编号", example = "从供应商表获取")
    private Long supplierId;

    @Schema(description = "分配时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] fpTime;

    @Schema(description = "要求完成时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] requestEndTime;

    @Schema(description = "接单时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] pickOrderTime;

    @Schema(description = "预计上门时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] preArriveCustomerTime;

    @Schema(description = "上门时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] arriveCustomerTime;

    @Schema(description = "开始回收时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] startRecycleTime;

    @Schema(description = "结束回收时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] endRecycleTime;

    @Schema(description = "到达仓库时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] arriveWarehouseTime;

    @Schema(description = "合计数量", example = "23077")
    private BigDecimal totalCount;

    @Schema(description = "合计价格，单位：元", example = "29452")
    private BigDecimal totalPrice;

    @Schema(description = "总重量，单位：kg", example = "100")
    private BigDecimal totalWeight;

    @Schema(description = "备注", example = "你猜")
    private String remark;

    @Schema(description = "回收者", example = "25019")
    private Long recycleUserId;

    @Schema(description = "联系人名", example = "芋艿")
    private String connUsername;

    @Schema(description = "联系人手机")
    private String connUserTel;

    @Schema(description = "具体地址")
    private String recycleAddress;

    @Schema(description = "省")
    private String province;

    @Schema(description = "市")
    private String city;

    @Schema(description = "区/县")
    private String district;

    @Schema(description = "关联项目经理", example = "从用户表获取")
    private Long pmId;

    @Schema(description = "关联销售", example = "从用户表获取")
    private Long saleId;

    @Schema(description = "回收到场是否超时")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Boolean[] ifRecycleArriveOverTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;
    //是否是父回收单
    private Boolean ifParent;

}