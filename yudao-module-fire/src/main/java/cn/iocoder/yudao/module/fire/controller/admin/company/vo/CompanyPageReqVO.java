package cn.iocoder.yudao.module.fire.controller.admin.company.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 企业分页 Request VO")
@Data
public class CompanyPageReqVO extends PageParam {

    @Schema(description = "企业 / 单位名称", example = "王五")
    private String name;

    @Schema(description = "行政区划编码")
    private String addrCode;

    @Schema(description = "所属区域名称", example = "芋艿")
    private String areaName;

    @Schema(description = "企业纬度")
    private String latitude;

    @Schema(description = "企业经度")
    private String longitude;

    @Schema(description = "企业详细地址")
    private String address;

    @Schema(description = "企业简介")
    private String intro;

    @Schema(description = "服务整体到期时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] expireTime;

    @Schema(description = "账号数量上限，-1 为不限制", example = "30952")
    private Integer accountCount;

    @Schema(description = "设备数量上限，-1 为不限制", example = "8534")
    private Integer deviceCount;

    @Schema(description = "值守服务：0 = 关闭 1 = 开启")
    private Integer serviceOnduty;

    @Schema(description = "值守服务到期时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] serviceOndutyExpireTime;

    @Schema(description = "值守短信通知：0 = 关闭 1 = 开启")
    private Integer serviceOndutySmsNotice;

    @Schema(description = "值守电话通知：0 = 关闭 1 = 开启")
    private Integer serviceOndutyPhoneNotice;

    @Schema(description = "维保服务：0 = 关闭 1 = 开启")
    private Integer serviceMaintenance;

    @Schema(description = "维保服务到期时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] serviceMaintenanceExpireTime;

    @Schema(description = "企业状态：0 = 停用 1 = 正常", example = "2")
    private String status;

    @Schema(description = "消防等级")
    private String fireRating;

    @Schema(description = "企业性质编码")
    private String companyProperty;

    @Schema(description = "关联负责人用户 ID", example = "24466")
    private Long userId;

    @Schema(description = "负责人账号", example = "芋艿")
    private String userName;

    @Schema(description = "负责人昵称", example = "李四")
    private String nickName;

    @Schema(description = "联系电话")
    private String phone;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}