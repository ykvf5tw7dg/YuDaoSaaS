package cn.iocoder.yudao.module.member.dal.dataobject.giftrecord;

import cn.iocoder.yudao.module.member.enums.giftrecord.MemberGiftRecordBizTypeEnum;
import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 礼品卡记录 DO
 *
 * @author 梁栋
 */
@TableName("member_gift_record")
@KeySequence("member_gift_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemberGiftRecordDO extends BaseDO {

    /**
     * 自增主键
     */
    @TableId
    private Long id;
    /**
     * 用户编号
     */
    private Long userId;
    /**
     * 业务类型
     *
     */
    private Integer bizType;
    /**
     * 变动标题
     */
    private String title;
    /**
     * 变动描述
     */
    private String description;
    /**
     * 变动值
     * 1、正数表示获得积分
     * 2、负数表示消耗积分
     */
    private Integer gift;

}