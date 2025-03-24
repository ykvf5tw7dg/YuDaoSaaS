package cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 室内信息 DO
 *
 * @author AN
 */
@TableName("map_pois_indoor")
@KeySequence("map_pois_indoor_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PoisIndoorDO extends BaseDO {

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
     * 室内地图标志（1有，0无）
     */
    private Boolean indoorMap;
    /**
     * 如果当前 POI 为建筑物类 POI，则 cpid 为自身 POI ID；如果当前 POI 为商铺类 POI，则 cpid 为其所在建筑物的 POI ID。indoor_map 为0时不返回
     */
    private String cpid;
    /**
     * 楼层索引，一般会用数字表示，例如8；indoor_map 为0时不返回
     */
    private String floor;
    /**
     * 实际楼层，一般会带有字母，例如F8；indoor_map 为0时不返回
     */
    private String truefloor;

}