package cn.iocoder.yudao.module.report.dal.dataobject.goview.category;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 分类表
 *
 * 用于管理各类实体的分类维度，如大屏分类、模板分类等，按 module 字段区分分类场景
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_category", autoResultMap = true)
@KeySequence("report_go_view_category_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewCategoryDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 分类模块（menu/template/component 等，标识此分类所属的功能场景）
     */
    private String module;
    /**
     * 分类键值（程序内部标识，英文键名）
     */
    private String categoryKey;
    /**
     * 分类名称（前端展示用，中文名称）
     */
    private String categoryValue;
    /**
     * 排序（同模块内按此值升序排列）
     */
    private Integer sort;
}
