package cn.iocoder.yudao.module.fire.controller.admin.company.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.fire.enums.DictTypeConstants;

@Schema(description = "管理后台 - 企业 Response VO")
@Data
@ExcelIgnoreUnannotated
public class CompanyRespVO {

    @Schema(description = "企业 ID，主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "15994")
    @ExcelProperty("企业 ID，主键")
    private Long id;

    @Schema(description = "企业 / 单位名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("企业 / 单位名称")
    private String name;

    @Schema(description = "行政区划编码")
    @ExcelProperty("行政区划编码")
    private String addrCode;

    @Schema(description = "所属区域名称", example = "芋艿")
    @ExcelProperty("所属区域名称")
    private String areaName;

    @Schema(description = "企业纬度")
    @ExcelProperty("企业纬度")
    private String latitude;

    @Schema(description = "企业经度")
    @ExcelProperty("企业经度")
    private String longitude;

    @Schema(description = "企业详细地址")
    @ExcelProperty("企业详细地址")
    private String address;

    @Schema(description = "企业简介")
    @ExcelProperty("企业简介")
    private String intro;

    @Schema(description = "服务整体到期时间")
    @ExcelProperty("服务整体到期时间")
    private LocalDateTime expireTime;

    @Schema(description = "账号数量上限，-1 为不限制", example = "30952")
    @ExcelProperty("账号数量上限，-1 为不限制")
    private Integer accountCount;

    @Schema(description = "设备数量上限，-1 为不限制", example = "8534")
    @ExcelProperty("设备数量上限，-1 为不限制")
    private Integer deviceCount;

    @Schema(description = "值守服务：0 = 关闭 1 = 开启")
    @ExcelProperty("值守服务：0 = 关闭 1 = 开启")
    private Integer serviceOnduty;

    @Schema(description = "值守服务到期时间")
    @ExcelProperty("值守服务到期时间")
    private LocalDateTime serviceOndutyExpireTime;

    @Schema(description = "值守短信通知：0 = 关闭 1 = 开启")
    @ExcelProperty("值守短信通知：0 = 关闭 1 = 开启")
    private Integer serviceOndutySmsNotice;

    @Schema(description = "值守电话通知：0 = 关闭 1 = 开启")
    @ExcelProperty("值守电话通知：0 = 关闭 1 = 开启")
    private Integer serviceOndutyPhoneNotice;

    @Schema(description = "维保服务：0 = 关闭 1 = 开启")
    @ExcelProperty("维保服务：0 = 关闭 1 = 开启")
    private Integer serviceMaintenance;

    @Schema(description = "维保服务到期时间")
    @ExcelProperty("维保服务到期时间")
    private LocalDateTime serviceMaintenanceExpireTime;

    @Schema(description = "企业状态：0 = 停用 1 = 正常", example = "2")
    @ExcelProperty(value = "企业状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_COMPANY_STATUS)
    private String status;

    @Schema(description = "消防等级")
    @ExcelProperty(value = "消防等级", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_FIRE_RATING)
    private String fireRating;

    @Schema(description = "企业性质编码")
    @ExcelProperty(value = "企业性质", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.FIRE_COMPANY_PROPERTY)
    private String companyProperty;

    @Schema(description = "关联负责人用户 ID", example = "24466")
    @ExcelProperty("关联负责人用户 ID")
    private Long userId;

    @Schema(description = "负责人账号", example = "芋艿")
    @ExcelProperty("负责人账号")
    private String userName;

    @Schema(description = "负责人昵称", example = "李四")
    @ExcelProperty("负责人昵称")
    private String nickName;

    @Schema(description = "联系电话")
    @ExcelProperty("联系电话")
    private String phone;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
