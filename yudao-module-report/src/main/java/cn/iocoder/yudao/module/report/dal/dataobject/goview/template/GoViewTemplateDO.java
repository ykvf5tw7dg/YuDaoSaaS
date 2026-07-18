package cn.iocoder.yudao.module.report.dal.dataobject.goview.template;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 大屏模板表
 *
 * 预置大屏模板，支持模板市场共享和复用
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_template", autoResultMap = true)
@KeySequence("report_go_view_template_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewTemplateDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 模板名称
     */
    private String name;
    /**
     * 缩略图 URL
     */
    private String picUrl;
    /**
     * 模板类型（如 管理后台、数据看板 等）
     */
    private String type;
    /**
     * 模板描述
     */
    private String description;
    /**
     * 标签，逗号分隔
     */
    private String tags;
    /**
     * 跳转 URL
     */
    private String linkUrl;
    /**
     * 使用次数（统计模板被复制创建的次数）
     */
    private Integer useCount;
    /**
     * 是否公开到模板市场
     *
     * 0 - 私有
     * 1 - 公开
     */
    private Boolean isPublic;
    /**
     * 是否精选
     */
    private Boolean isFeatured;
    /**
     * 是否热门
     */
    private Boolean isHot;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 备注
     */
    private String remark;
}
