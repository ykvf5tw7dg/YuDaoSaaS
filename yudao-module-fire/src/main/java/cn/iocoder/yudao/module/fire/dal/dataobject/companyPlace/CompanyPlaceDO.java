//package cn.iocoder.yudao.module.fire.dal.dataobject.companyPlace;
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
// * 场所 DO
// *
// * 对应 fire_companyplace 表
// * 场所编码 = 企业编码 + 5位补零序号
// */
//@TableName("fire_companyplace")
//@KeySequence("fire_companyplace_seq")
//@Data
//@EqualsAndHashCode(callSuper = false)
//@ToString(callSuper = false)
//@Builder
//@AllArgsConstructor
//@NoArgsConstructor
//public class CompanyPlaceDO {
//
//    /**
//     * 场所主键ID
//     */
//    @TableId
//    private Long id;
//    /**
//     * 所属企业ID
//     */
//    private Long companyId;
//    /**
//     * 租户编号
//     */
//    private String tenantId;
//    /**
//     * 场所名称
//     */
//    private String name;
//    /**
//     * 场所详细地址
//     */
//    private String address;
//    /**
//     * 纬度
//     */
//    private String latitude;
//    /**
//     * 经度
//     */
//    private String longitude;
//    /**
//     * 备注
//     */
//    private String remark;
//    /**
//     * 0停用 1正常
//     */
//    private Integer status;
//    /**
//     * 创建时间
//     */
//    private LocalDateTime createTime;
//    /**
//     * 逻辑删除 0未删 1已删
//     */
//    @TableLogic
//    private Boolean deleted;
//    /**
//     * 创建人账号
//     */
//    private String creator;
//    /**
//     * 更新人账号
//     */
//    private String updater;
//    /**
//     * 更新时间
//     */
//    private LocalDateTime updateTime;
//    /**
//     * 行政区划编码
//     */
//    private String addrCode;
//    /**
//     * 区域名称
//     */
//    private String areaName;
//    /**
//     * 租户编码（企业编码 + 5位补零序号）
//     */
//    private String tenantCode;
//    /**
//     * 场所负责人
//     */
//    private String userName;
//
//}
