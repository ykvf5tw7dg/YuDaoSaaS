//package cn.iocoder.yudao.module.fire.dal.dataobject.company;
//
//import com.baomidou.mybatisplus.annotation.KeySequence;
//import com.baomidou.mybatisplus.annotation.TableId;
//import com.baomidou.mybatisplus.annotation.TableLogic;
//import com.baomidou.mybatisplus.annotation.TableName;
//import lombok.*;
//
//import java.time.LocalDateTime;
//
///**
// * 企业 DO
// *
// * 对应 fire_company 表
// */
//@TableName("fire_company")
//@KeySequence("fire_company_seq")
//@Data
//@EqualsAndHashCode(callSuper = false)
//@ToString(callSuper = false)
//@Builder
//@AllArgsConstructor
//@NoArgsConstructor
//public class CompanyDO {
//
//    /**
//     * 企业 ID，主键
//     */
//    @TableId
//    private Long id;
//    /**
//     * 租户编号
//     */
//    private String tenantId;
//    /**
//     * 企业 / 单位名称
//     */
//    private String name;
//    /**
//     * 行政区划编码
//     */
//    private String addrCode;
//    /**
//     * 所属区域名称
//     */
//    private String areaName;
//    /**
//     * 企业纬度
//     */
//    private String latitude;
//    /**
//     * 企业经度
//     */
//    private String longitude;
//    /**
//     * 企业详细地址
//     */
//    private String address;
//    /**
//     * 企业简介
//     */
//    private String intro;
//    /**
//     * 服务整体到期时间
//     */
//    private LocalDateTime expireTime;
//    /**
//     * 账号数量上限，-1 为不限制
//     */
//    private Integer accountCount;
//    /**
//     * 设备数量上限，-1 为不限制
//     */
//    private Integer deviceCount;
//    /**
//     * 值守服务：0 = 关闭 1 = 开启
//     */
//    private Integer serviceOnduty;
//    /**
//     * 值守服务到期时间
//     */
//    private LocalDateTime serviceOndutyExpireTime;
//    /**
//     * 值守短信通知：0 = 关闭 1 = 开启
//     */
//    private Integer serviceOndutySmsNotice;
//    /**
//     * 值守电话通知：0 = 关闭 1 = 开启
//     */
//    private Integer serviceOndutyPhoneNotice;
//    /**
//     * 维保服务：0 = 关闭 1 = 开启
//     */
//    private Integer serviceMaintenance;
//    /**
//     * 维保服务到期时间
//     */
//    private LocalDateTime serviceMaintenanceExpireTime;
//    /**
//     * 企业状态：0 = 停用 1 = 正常
//     */
//    private String status;
//    /**
//     * 消防等级
//     */
//    private String fireRating;
//    /**
//     * 企业性质编码
//     */
//    private String companyProperty;
//    /**
//     * 关联负责人用户 ID
//     */
//    private Long userId;
//    /**
//     * 负责人账号
//     */
//    private String userName;
//    /**
//     * 负责人昵称
//     */
//    private String nickName;
//    /**
//     * 联系电话
//     */
//    private String phone;
//    /**
//     * 租户编码（运营商租户代码 + 4位序号，如 OP0001）
//     */
//    private String tenantCode;
//    /**
//     * 创建时间
//     */
//    private LocalDateTime createTime;
//    /**
//     * 是否删除
//     */
//    @TableLogic
//    private Boolean deleted;
//    /**
//     * 创建者
//     */
//    private String creator;
//    /**
//     * 更新者
//     */
//    private String updater;
//    /**
//     * 更新时间
//     */
//    private LocalDateTime updateTime;
//
//}
