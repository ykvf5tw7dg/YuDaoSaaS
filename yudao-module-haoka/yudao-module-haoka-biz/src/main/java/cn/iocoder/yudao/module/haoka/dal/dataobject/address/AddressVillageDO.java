package cn.iocoder.yudao.module.haoka.dal.dataobject.address;

import lombok.*;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 乡村 DO
 *
 * @author 芋道源码
 */
@TableName("haoka_village")
@KeySequence("haoka_village_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressVillageDO extends BaseDO {

    /**
     * 乡村编码
     */
    @TableId(type = IdType.INPUT)
    private String code;
    /**
     * 乡村名字
     */
    private String name;
    /**
     * 街道编码
     */
    private String streetCode;
    /**
     * 省编码
     */
    private String provinceCode;
    /**
     * 市区编码
     */
    private String cityCode;
    /**
     * 区县编码
     */
    private String areaCode;

}