package cn.iocoder.yudao.module.haoka.dal.dataobject.address;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 市 DO
 *
 * @author 芋道源码
 */
@TableName("haoka_city")
@KeySequence("haoka_city_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressCityDO extends BaseDO {

    /**
     * 市编码
     */
    @TableId(type = IdType.INPUT)
    private String code;
    /**
     * 市名字
     */
    private String name;
    /**
     * 省编码
     */
    private String provinceCode;

}