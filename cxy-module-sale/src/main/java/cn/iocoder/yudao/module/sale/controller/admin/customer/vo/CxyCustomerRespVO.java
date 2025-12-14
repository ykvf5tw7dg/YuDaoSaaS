package cn.iocoder.yudao.module.sale.controller.admin.customer.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.sale.enums.DictTypeConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 集团客户 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CxyCustomerRespVO {

    @Schema(description = "集团编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4064")
    @ExcelProperty("集团编号")
    private Long id;

    @Schema(description = "集团名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "中国移动")
    @ExcelProperty("集团名称")
    private String name;

    @Schema(description = "集团等级", requiredMode = Schema.RequiredMode.REQUIRED, example = "A1级")
    @ExcelProperty(value = "等级", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.CXY_CUSTOMER_TIER)
    private String tier;

    @Schema(description = "行业", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @ExcelProperty(value = "行业",converter =  DictConvert.class)
    @DictFormat(DictTypeConstants.CXY_INDUSTRY)
    private Integer industry;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
}
