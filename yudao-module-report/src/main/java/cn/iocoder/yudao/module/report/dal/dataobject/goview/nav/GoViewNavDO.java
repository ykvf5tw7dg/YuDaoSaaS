package cn.iocoder.yudao.module.report.dal.dataobject.goview.nav;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 导航菜单表
 *
 * 用于管理大屏首页的导航菜单，支持树形层级结构
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_nav", autoResultMap = true)
@KeySequence("report_go_view_nav_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewNavDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 父级导航 ID（0 表示顶级导航）
     */
    private Long parentId;
    /**
     * 导航名称
     */
    private String name;
    /** 子菜单展示图片。 */
    private String src;
    /**
     * 跳转地址
     */
    private String url;
    /**
     * 图标（图标库类名或 SVG）
     */
    private String icon;
    /** 0-显示，1-隐藏。 */
    private Integer hidden;
    /** Avue 组件描述 JSON。 */
    private String component;
    /** Avue 组件属性 JSON。 */
    private String options;
    /** Avue 组件其它默认值 JSON。 */
    private String defaults;
    /**
     * 菜单类型（如 link/category 等）
     */
    private String menuType;
    /**
     * 排序（同级内按此值升序排列）
     */
    private Integer sort;
    /**
     * 备注
     */
    private String remark;
}
