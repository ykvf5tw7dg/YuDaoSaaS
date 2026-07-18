package cn.iocoder.yudao.module.report.dal.dataobject.goview.map;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 地图配置表
 *
 * 用于管理大屏地图组件的地理数据，支持树形懒加载和 GeoJSON 数据
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_map", autoResultMap = true)
@KeySequence("report_go_view_map_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewMapDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 地图名称
     */
    private String name;
    /**
     * 父级地图 ID（0 表示顶级，支持树形懒加载）
     */
    private Long parentId;
    /** 0-国家 1-省份 2-城市 3-区县。 */
    private Integer level;
    /** 行政区划/地图编号。 */
    private String code;
    /**
     * 地图类型（geo/map/china/world 等）
     */
    private String type;
    /**
     * 地图配置（JSON 格式）
     */
    private String config;
    /**
     * 地图数据（JSON/GeoJSON 格式）
     */
    private String data;
    /**
     * 备注
     */
    private String remark;
}
