//package cn.iocoder.yudao.module.fire.controller.admin.company.vo;
//
//import cn.iocoder.yudao.framework.common.pojo.PageParam;
//import io.swagger.v3.oas.annotations.media.Schema;
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//import lombok.ToString;
//import org.springframework.format.annotation.DateTimeFormat;
//
//import java.time.LocalDateTime;
//
//import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
//
//@Schema(description = "管理后台 - 企业分页 Request VO")
//@Data
//@EqualsAndHashCode(callSuper = true)
//@ToString(callSuper = true)
//public class CompanyPageReqVO extends PageParam {
//
//    @Schema(description = "企业名称", example = "某某科技")
//    private String name;
//
//    @Schema(description = "所属区域名称", example = "广东省-东莞市")
//    private String areaName;
//
//    @Schema(description = "企业状态：0=停用 1=正常", example = "1")
//    private String status;
//
//    @Schema(description = "消防等级", example = "一级")
//    private String fireRating;
//
//    @Schema(description = "企业性质编码", example = "1")
//    private String companyProperty;
//
//    @Schema(description = "创建时间")
//    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
//    private LocalDateTime[] createTime;
//
//    @Schema(description = "租户编码（权限过滤用，由后端自动填充，前端无需传）", hidden = true)
//    private String tenantCode;
//
//}
