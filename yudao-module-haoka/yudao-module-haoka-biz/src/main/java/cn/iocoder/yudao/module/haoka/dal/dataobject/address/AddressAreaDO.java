package cn.iocoder.yudao.module.haoka.dal.dataobject.address;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 区县 DO
 *
 * @author 芋道源码
 */
@TableName("haoka_area")
@KeySequence("haoka_area_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressAreaDO extends BaseDO {

    /**
     * 区县编码
     */
    @TableId(type = IdType.INPUT)
    private String code;
    /**
     * 区县名字
     */
    private String name;
    /**
     * 市编码
     */
    private String cityCode;
    /**
     * 省编码
     */
    private String provinceCode;

}