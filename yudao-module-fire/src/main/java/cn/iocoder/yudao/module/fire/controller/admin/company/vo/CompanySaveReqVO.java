//package cn.iocoder.yudao.module.fire.controller.admin.company.vo;
//
//import io.swagger.v3.oas.annotations.media.Schema;
//import jakarta.validation.constraints.NotEmpty;
//import lombok.Data;
//import org.springframework.format.annotation.DateTimeFormat;
//
//import java.time.LocalDateTime;
//
//import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
//
//@Schema(description = "管理后台 - 企业创建/修改 Request VO")
//@Data
//public class CompanySaveReqVO {
//
//    @Schema(description = "企业 ID（修改时传）", example = "1")
//    private Long id;
//
//    @Schema(description = "企业名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "某某科技公司")
//    @NotEmpty(message = "企业名称不能为空")
//    private String name;
//
//    @Schema(description = "行政区划编码", example = "441900")
//    private String addrCode;
//
//    @Schema(description = "所属区域名称", example = "广东省-东莞市")
//    private String areaName;
//
//    @Schema(description = "企业纬度", example = "23.020964")
//    private String latitude;
//
//    @Schema(description = "企业经度", example = "113.751765")
//    private String longitude;
//
//    @Schema(description = "企业详细地址", example = "东莞市南城街道某某路1号")
//    private String address;
//
//    @Schema(description = "企业简介", example = "公司简介...")
//    private String intro;
//
//    @Schema(description = "服务整体到期时间")
//    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
//    private LocalDateTime expireTime;
//
//    @Schema(description = "账号数量上限，-1 为不限制", example = "-1")
//    private Integer accountCount;
//
//    @Schema(description = "设备数量上限，-1 为不限制", example = "-1")
//    private Integer deviceCount;
//
//    @Schema(description = "值守服务：0=关闭 1=开启", example = "0")
//    private Integer serviceOnduty;
//
//    @Schema(description = "值守服务到期时间")
//    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
//    private LocalDateTime serviceOndutyExpireTime;
//
//    @Schema(description = "值守短信通知：0=关闭 1=开启", example = "0")
//    private Integer serviceOndutySmsNotice;
//
//    @Schema(description = "值守电话通知：0=关闭 1=开启", example = "0")
//    private Integer serviceOndutyPhoneNotice;
//
//    @Schema(description = "维保服务：0=关闭 1=开启", example = "0")
//    private Integer serviceMaintenance;
//
//    @Schema(description = "维保服务到期时间")
//    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
//    private LocalDateTime serviceMaintenanceExpireTime;
//
//    @Schema(description = "企业状态：0=停用 1=正常", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
//    private String status;
//
//    @Schema(description = "消防等级", example = "一级")
//    private String fireRating;
//
//    @Schema(description = "企业性质编码", example = "1")
//    private String companyProperty;
//
//    @Schema(description = "关联负责人用户 ID", example = "1")
//    private Long userId;
//
//    @Schema(description = "负责人账号", example = "admin")
//    private String userName;
//
//    @Schema(description = "负责人昵称", example = "管理员")
//    private String nickName;
//
//    @Schema(description = "联系电话", example = "15601691300")
//    private String phone;
//
//    private String password;
//}
