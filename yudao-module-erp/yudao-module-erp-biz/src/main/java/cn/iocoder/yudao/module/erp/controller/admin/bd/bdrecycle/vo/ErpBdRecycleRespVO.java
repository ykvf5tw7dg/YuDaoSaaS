package cn.iocoder.yudao.module.erp.controller.admin.bd.bdrecycle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - ERP 回收单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpBdRecycleRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14231")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "回收单编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("回收单编号")
    private String no;

    @Schema(description = "是否是父回收单", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否是父回收单", converter = DictConvert.class)
    @DictFormat("infra_boolean_string") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Boolean ifParent;

    @Schema(description = "父回收单编号", example = "从本表中if_parent为true")
    @ExcelProperty("父回收单编号")
    private String parentNo;

    @Schema(description = "回收状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty(value = "回收状态", converter = DictConvert.class)
    @DictFormat("erp_recycle_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer status;

    @Schema(description = "回收类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty(value = "回收类型", converter = DictConvert.class)
    @DictFormat("erp_recycle_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer type;

    @Schema(description = "供应商编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "从供应商表获取")
    @ExcelProperty("供应商编号")
    private Long supplierId;

    @Schema(description = "分配时间")
    @ExcelProperty("分配时间")
    private LocalDateTime fpTime;

    @Schema(description = "要求完成时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("要求完成时间")
    private LocalDateTime requestEndTime;

    @Schema(description = "接单时间")
    @ExcelProperty("接单时间")
    private LocalDateTime pickOrderTime;

    @Schema(description = "预计上门时间")
    @ExcelProperty("预计上门时间")
    private LocalDateTime preArriveCustomerTime;

    @Schema(description = "上门时间")
    @ExcelProperty("上门时间")
    private LocalDateTime arriveCustomerTime;

    @Schema(description = "开始回收时间")
    @ExcelProperty("开始回收时间")
    private LocalDateTime startRecycleTime;

    @Schema(description = "结束回收时间")
    @ExcelProperty("结束回收时间")
    private LocalDateTime endRecycleTime;

    @Schema(description = "到达仓库时间")
    @ExcelProperty("到达仓库时间")
    private LocalDateTime arriveWarehouseTime;

    @Schema(description = "合计数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "23077")
    @ExcelProperty("合计数量")
    private BigDecimal totalCount;

    @Schema(description = "合计价格，单位：元", requiredMode = Schema.RequiredMode.REQUIRED, example = "29452")
    @ExcelProperty("合计价格，单位：元")
    private BigDecimal totalPrice;

    @Schema(description = "总重量，单位：kg", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    @ExcelProperty("总重量，单位：kg")
    private BigDecimal totalWeight;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "回收者", example = "25019")
    @ExcelProperty("回收者")
    private Long recycleUserId;

    @Schema(description = "联系人名", example = "芋艿")
    @ExcelProperty("联系人名")
    private String connUsername;

    @Schema(description = "联系人手机")
    @ExcelProperty("联系人手机")
    private String connUserTel;

    @Schema(description = "具体地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("具体地址")
    private String recycleAddress;

    @Schema(description = "省", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("省")
    private String province;

    @Schema(description = "市", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("市")
    private String city;

    @Schema(description = "区/县", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("区/县")
    private String district;

    @Schema(description = "关联项目经理", requiredMode = Schema.RequiredMode.REQUIRED, example = "从用户表获取")
    @ExcelProperty("关联项目经理")
    private Long pmId;

    @Schema(description = "关联销售", requiredMode = Schema.RequiredMode.REQUIRED, example = "从用户表获取")
    @ExcelProperty("关联销售")
    private Long saleId;

    @Schema(description = "回收到场是否超时")
    @ExcelProperty(value = "回收到场是否超时", converter = DictConvert.class)
    @DictFormat("infra_boolean_string") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Boolean ifRecycleArriveOverTime;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}