package cn.iocoder.yudao.module.map.dal.dataobject.pois;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 高德POI基础信息 DO
 *
 * @author 安
 */
@TableName("map_pois")
@KeySequence("map_pois_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PoisDO extends BaseDO {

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
     * POI名称
     */
    private String name;
    /**
     * 经纬度
     */
    private String location;
    /**
     * 所属类型
     */
    private String type;
    /**
     * 分类编码
     */
    private String typecode;
    /**
     * 省份
     */
    private String pname;
    /**
     * 城市
     */
    private String cityName;
    /**
     * 区县
     */
    private String adname;
    /**
     * 详细地址
     */
    private String address;
    /**
     * 省份编码
     */
    private String pcode;
    /**
     * 区域编码
     */
    private String adcode;
    /**
     * 城市编码
     */
    private String citycode;
    /**
     * poi唯一标识
     */
    private String poiId;

}