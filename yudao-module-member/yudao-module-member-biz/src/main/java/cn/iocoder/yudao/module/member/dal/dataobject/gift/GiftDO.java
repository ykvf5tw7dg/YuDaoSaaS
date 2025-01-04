package cn.iocoder.yudao.module.member.dal.dataobject.gift;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 礼品卡 DO
 *
 * @author 梁栋
 */
@TableName("member_gift_list")
@KeySequence("member_gift_list_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GiftDO extends BaseDO {

    /**
     * 自增编号
     */
    @TableId
    private Long id;
    /**
     * 礼品卡编码
     */
    private String cardId;
    /**
     * 礼品卡密钥
     */
    private String cardKey;
    /**
     * 礼品卡名
     */
    private String name;
    /**
     * 金额，单位：分
     */
    private Integer price;
    /**
     * 生效开始时间
     */
    private LocalDateTime validStartTime;
    /**
     * 生效结束时间
     */
    private LocalDateTime validEndTime;
    /**
     * 状态
     *
     */
    private Integer status;
    /**
     * 激活用户编号
     */
    private Long activeUserId;
    /**
     * 激活时间
     */
    private LocalDateTime activeTime;
    /**
     * 使用用户编号
     */
    private Long useUserId;
    /**
     * 使用时间
     */
    private LocalDateTime useTime;
    /**
     * 领取类型
     *
     * 枚举 member_gift_take 对应的类
     */
    private Integer takeType;

}