package cn.iocoder.yudao.module.haoka.controller.admin.addressmapper.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 打卡记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AddressMapperRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "11232")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "API来源", requiredMode = Schema.RequiredMode.REQUIRED, example = "22385")
    @ExcelProperty("API来源")
    private Long apiId;

    @Schema(description = "通用地址编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("通用地址编码")
    private String commonAddressCode;

    @Schema(description = "AIP地址编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("AIP地址编码")
    private String apiAddressCode;

    @Schema(description = "部门ID", example = "23824")
    @ExcelProperty("部门ID")
    private Long deptId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}