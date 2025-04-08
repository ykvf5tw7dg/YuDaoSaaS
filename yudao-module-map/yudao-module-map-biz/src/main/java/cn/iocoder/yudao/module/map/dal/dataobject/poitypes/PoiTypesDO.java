package cn.iocoder.yudao.module.map.dal.dataobject.poitypes;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * POI类型 DO
 *
 * @author 安
 */
@TableName("map_poi_types")
@KeySequence("map_poi_types_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PoiTypesDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 描述
     */
    private String description;
    /**
     * 类别编号
     */
    private String newType;
    /**
     * 大类_中文
     */
    private String bigCategoryCn;
    /**
     * 中类_中文
     */
    private String midCategoryCn;
    /**
     * 小类_中文
     */
    private String subCategoryCn;
    /**
     * 大类_英文
     */
    private String bigCategoryEn;
    /**
     * 中类_英文
     */
    private String midCategoryEn;
    /**
     * 小类_英文
     */
    private String subCategoryEn;

}