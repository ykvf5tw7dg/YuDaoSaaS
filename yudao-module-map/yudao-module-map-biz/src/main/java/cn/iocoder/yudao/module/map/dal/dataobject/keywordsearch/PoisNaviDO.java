package cn.iocoder.yudao.module.map.dal.dataobject.keywordsearch;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 导航信息 DO
 *
 * @author AN
 */
@TableName("map_pois_navi")
@KeySequence("map_pois_navi_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PoisNaviDO extends BaseDO {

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
     * 导航引导点坐标。大型面状 POI 的导航引导点，一般为各类出入口，方便结合导航、路线规划等服务使用
     */
    private String naviPoiid;
    /**
     * 入口经纬度坐标
     */
    private String entrLocation;
    /**
     * 出口经纬度坐标
     */
    private String exitLocation;
    /**
     * 地理格ID
     */
    private String gridcode;

}