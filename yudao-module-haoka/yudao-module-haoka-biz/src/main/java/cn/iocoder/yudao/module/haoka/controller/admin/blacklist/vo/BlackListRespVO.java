package cn.iocoder.yudao.module.haoka.controller.admin.blacklist.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 黑名单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class BlackListRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19320")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "运营商")
    @ExcelProperty(value = "运营商", converter = DictConvert.class)
    @DictFormat("haoka_operator") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer operation;

    @Schema(description = "收货地址电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("收货地址电话")
    private String addressPhone;

    @Schema(description = "身份证", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("身份证")
    private String personIdCard;

    @Schema(description = "部门ID", example = "21276")
    @ExcelProperty("部门ID")
    private Long deptId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}