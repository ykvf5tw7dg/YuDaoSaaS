package cn.iocoder.yudao.module.fire.dal.dataobject.company;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 企业 DO
 *
 * @author 芋道源码
 */
@TableName("fire_company")
@KeySequence("fire_company_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyDO extends BaseDO {

    /**
     * 企业 ID，主键
     */
    @TableId
    private Long id;
    /**
     * 企业 / 单位名称
     */
    private String name;
    /**
     * 行政区划编码
     */
    private String addrCode;
    /**
     * 所属区域名称
     */
    private String areaName;
    /**
     * 企业纬度
     */
    private String latitude;
    /**
     * 企业经度
     */
    private String longitude;
    /**
     * 企业详细地址
     */
    private String address;
    /**
     * 企业简介
     */
    private String intro;
    /**
     * 服务整体到期时间
     */
    private LocalDateTime expireTime;
    /**
     * 账号数量上限，-1 为不限制
     */
    private Integer accountCount;
    /**
     * 设备数量上限，-1 为不限制
     */
    private Integer deviceCount;
    /**
     * 值守服务：0 = 关闭 1 = 开启
     */
    private Integer serviceOnduty;
    /**
     * 值守服务到期时间
     */
    private LocalDateTime serviceOndutyExpireTime;
    /**
     * 值守短信通知：0 = 关闭 1 = 开启
     */
    private Integer serviceOndutySmsNotice;
    /**
     * 值守电话通知：0 = 关闭 1 = 开启
     */
    private Integer serviceOndutyPhoneNotice;
    /**
     * 维保服务：0 = 关闭 1 = 开启
     */
    private Integer serviceMaintenance;
    /**
     * 维保服务到期时间
     */
    private LocalDateTime serviceMaintenanceExpireTime;
    /**
     * 企业状态：0 = 停用 1 = 正常
     */
    private String status;
    /**
     * 消防等级
     */
    private String fireRating;
    /**
     * 企业性质编码
     */
    private String companyProperty;
    /**
     * 关联负责人用户 ID
     */
    private Long userId;
    /**
     * 负责人账号
     */
    private String userName;
    /**
     * 负责人昵称
     */
    private String nickName;
    /**
     * 联系电话
     */
    private String phone;


}