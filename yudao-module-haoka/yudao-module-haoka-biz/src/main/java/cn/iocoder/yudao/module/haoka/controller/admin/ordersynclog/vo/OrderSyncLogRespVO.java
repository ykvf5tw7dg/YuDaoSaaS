package cn.iocoder.yudao.module.haoka.controller.admin.ordersynclog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 抓单记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OrderSyncLogRespVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28786")
    @ExcelProperty("主键ID")
    private Long id;

    @Schema(description = "同步类型(电商渠道)", example = "1")
    @ExcelProperty(value = "同步类型(电商渠道)", converter = DictConvert.class)
    @DictFormat("haoka_order_channel") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String syncType;

    @Schema(description = "同步店铺ID", example = "13239")
    @ExcelProperty("同步店铺ID")
    private String syncShopId;

    @Schema(description = "同步结束时间")
    @ExcelProperty("同步结束时间")
    private Long syncEndTime;

    @Schema(description = "同步开始时间")
    @ExcelProperty("同步开始时间")
    private Long syncCreateTime;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}