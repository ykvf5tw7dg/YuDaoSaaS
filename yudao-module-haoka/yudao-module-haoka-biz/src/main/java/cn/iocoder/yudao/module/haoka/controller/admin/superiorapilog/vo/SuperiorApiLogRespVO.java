package cn.iocoder.yudao.module.haoka.controller.admin.superiorapilog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 订单接口记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class SuperiorApiLogRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "27386")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "上游接口ID", example = "3797")
    @ExcelProperty("上游接口ID")
    private Long haokaSuperiorApiId;

    @Schema(description = "订单ID", example = "32388")
    @ExcelProperty("订单ID")
    private Long haokaOrderId;

    @Schema(description = "产品ID", example = "17935")
    @ExcelProperty("产品ID")
    private Long haokaProductId;

    @Schema(description = "请求时间")
    @ExcelProperty("请求时间")
    private LocalDateTime time;

    @Schema(description = "接口类型:提单/查单/回调", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("接口类型:提单/查单/回调")
    private Integer apiType;

    @Schema(description = "URl", example = "https://www.iocoder.cn")
    @ExcelProperty("URl")
    private String url;

    @Schema(description = "参数")
    @ExcelProperty("参数")
    private String param;

    @Schema(description = "响应")
    @ExcelProperty("响应")
    private String response;

    @Schema(description = "成功")
    @ExcelProperty("成功")
    private Boolean success;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String innerNote;

    @Schema(description = "错误")
    @ExcelProperty("错误")
    private String errorInfo;

    @Schema(description = "部门ID", example = "25249")
    @ExcelProperty("部门ID")
    private Long deptId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
