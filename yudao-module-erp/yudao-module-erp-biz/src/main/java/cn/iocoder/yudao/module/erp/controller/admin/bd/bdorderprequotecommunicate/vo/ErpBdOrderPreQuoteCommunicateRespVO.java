package cn.iocoder.yudao.module.erp.controller.admin.bd.bdorderprequotecommunicate.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - erp商务预报价沟通 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpBdOrderPreQuoteCommunicateRespVO {

    @Schema(description = "报价单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "15490")
    @ExcelProperty("报价单ID")
    private String orderId;

    @Schema(description = "类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "25714")
    @ExcelProperty(value = "类型", converter = DictConvert.class)
    @DictFormat("erp_order_pre_quote_communicate_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer typeId;

    @Schema(description = "评论者id", requiredMode = Schema.RequiredMode.REQUIRED, example = "2407")
    @ExcelProperty("评论者id")
    private Long speakerId;

    @Schema(description = "被回复者id", requiredMode = Schema.RequiredMode.REQUIRED, example = "18962")
    @ExcelProperty("被回复者id")
    private Long toId;

    @Schema(description = "内容", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("内容")
    private String content;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "流程实例编号", example = "19256")
    @ExcelProperty("流程实例编号")
    private String processInstanceId;

}