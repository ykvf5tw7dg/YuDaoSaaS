package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - ERP 产品库存明细二维码分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpStockRecordQrPageReqVO extends PageParam {

    @Schema(description = "二维码", example = "11497")
    private String qr;

    @Schema(description = "明细编号", example = "8363")
    private Long recordId;

    @Schema(description = "产品编号", example = "10184")
    private Long productId;

    @Schema(description = "仓库编号", example = "8630")
    private Long warehouseId;

    @Schema(description = "货位编号", example = "16044")
    private Long warehouseLocationId;

    @Schema(description = "业务类型", example = "1")
    private Integer bizType;

    @Schema(description = "业务编号", example = "3516")
    private Long bizId;

    @Schema(description = "业务项编号", example = "12945")
    private Long bizItemId;

    @Schema(description = "业务单号")
    private String bizNo;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}