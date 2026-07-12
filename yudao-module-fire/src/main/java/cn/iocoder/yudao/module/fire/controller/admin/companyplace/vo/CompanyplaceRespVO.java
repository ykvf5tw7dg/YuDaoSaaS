package cn.iocoder.yudao.module.fire.controller.admin.companyplace.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.fire.enums.DictTypeConstants;

@Schema(description = "管理后台 - 场所 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CompanyplaceRespVO {

    @Schema(description = "场所主键ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("场所主键ID")
    private Long id;

    @Schema(description = "所属企业ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("所属企业ID")
    private Long companyId;

    @Schema(description = "场所名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("场所名称")
    private String name;

    @Schema(description = "区域编码")
    @ExcelProperty("区域编码")
    private String addrCode;

    @Schema(description = "区域名称")
    @ExcelProperty("区域")
    private String areaName;

    @Schema(description = "场所详细地址")
    @ExcelProperty("场所详细地址")
    private String address;

    @Schema(description = "纬度")
    @ExcelProperty("纬度")
    private String latitude;

    @Schema(description = "经度")
    @ExcelProperty("经度")
    private String longitude;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "0停用 1正常")
    @ExcelProperty(value = "场所状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_PLACE_STATUS)
    private String status;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
