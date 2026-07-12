package cn.iocoder.yudao.module.fire.dal.dataobject.companyplace;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 场所 DO
 *
 * @author 芋道源码
 */
@TableName("fire_companyplace")
@KeySequence("fire_companyplace_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompanyplaceDO extends BaseDO {

    /**
     * 场所主键ID
     */
    @TableId
    private Long id;
    /**
     * 所属企业ID
     */
    private Long companyId;
    /**
     * 场所名称
     */
    private String name;
    /**
     * 区域编码（行政区划编码）
     */
    private String addrCode;
    /**
     * 区域名称（如：广东省-东莞市-常平镇）
     */
    private String areaName;
    /**
     * 场所详细地址
     */
    private String address;
    /**
     * 纬度
     */
    private String latitude;
    /**
     * 经度
     */
    private String longitude;
    /**
     * 备注
     */
    private String remark;
    /**
     * 0停用 1正常
     */
    private String status;


}
