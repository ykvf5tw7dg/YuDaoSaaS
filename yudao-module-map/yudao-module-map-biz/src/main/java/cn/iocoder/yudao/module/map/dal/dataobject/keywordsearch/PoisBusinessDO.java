package cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 商业信息 DO
 *
 * @author AN
 */
@TableName("map_pois_business")
@KeySequence("map_pois_business_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PoisBusinessDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 搜索记录ID
     */
    private Long keySearchId;
    /**
     * 所属商圈
     */
    private String businessArea;
    /**
     * 今日营业时间
     */
    private String opentimeToday;
    /**
     * 营业时间描述
     */
    private String opentimeWeek;
    /**
     * 联系电话
     */
    private String tel;
    /**
     * 特色内容,目前仅在美食poi下返回
     */
    private String tag;
    /**
     * 评分,目前仅在餐饮、酒店、景点、影院类 POI 下返回
     */
    private BigDecimal rating;
    /**
     * 人均消费,目前仅在餐饮、酒店、景点、影院类 POI 下返回
     */
    private BigDecimal cost;
    /**
     * 停车场类型,目前仅在停车场类 POI 下返回
     */
    private String parkingType;
    /**
     * 别名,无别名时不返回
     */
    private String alias;
    /**
     * poi 标识，用于确认poi信息类型 
     */
    private String keytag;

}