package cn.iocoder.yudao.module.cms.dal.dataobject.content.channel;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.config.model.CmsModelDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.config.performance.CmsPerformanceTypeDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.config.site.CmsSiteDO;
import cn.iocoder.yudao.module.cms.enums.content.channel.CmsChannelTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * CMS 栏目 DO
 *
 * @author 芋道源码
 */
@TableName("cms_channel")
@KeySequence("cms_channel_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsChannelDO extends TenantBaseDO {

    public static final Long PARENT_ID_ROOT = 0L;

    // ========== 标识与树结构 ==========

    /**
     * 栏目编号
     */
    @TableId
    private Long id;
    /**
     * 站点编号
     *
     * 关联 {@link CmsSiteDO#getId()}
     */
    private Long siteId;
    /**
     * 父栏目编号
     *
     * 关联 {@link CmsChannelDO#getId()}，根栏目使用 {@link #PARENT_ID_ROOT}
     */
    private Long parentId;
    /**
     * 排序
     */
    private Integer sort;

    // ========== 模型、绩效与流程 ==========

    /**
     * 栏目模型编号
     *
     * 关联 {@link CmsModelDO#getId()}
     */
    private Long channelModelId;
    /**
     * 文章模型编号
     *
     * 关联 {@link CmsModelDO#getId()}
     */
    private Long articleModelId;
    /**
     * 绩效类型编号
     *
     * 关联 {@link CmsPerformanceTypeDO#getId()}
     */
    private Long performanceTypeId;
    /**
     * BPM 流程定义标识
     *
     * 关联 Flowable ProcessDefinition 的 key 属性，用于启动该栏目文章的审核流程。
     */
    private String processDefinitionKey;

    // ========== 基本信息与跳转 ==========

    /**
     * 栏目名称
     */
    private String name;
    /**
     * 栏目别名，用于 URL
     */
    private String alias;
    /**
     * 栏目类型
     *
     * 枚举 {@link CmsChannelTypeEnum}
     */
    private Integer type;
    /**
     * 栏目图片
     */
    private String imageUrl;
    /**
     * 转向链接地址
     */
    private String linkUrl;
    /**
     * 是否新窗口打开
     */
    private Boolean targetBlank;

    // ========== 模板与静态化 ==========

    /**
     * 栏目模板
     */
    private String channelTemplate;
    /**
     * 文章模板
     */
    private String articleTemplate;
    /**
     * 栏目静态路径
     */
    private String channelStaticPath;

    // ========== 内容能力开关 ==========

    /**
     * 是否启用文章
     *
     * 启用后，该栏目可以归档文章，并在文章管理的栏目树和栏目选择器中展示。
     */
    private Boolean articleEnabled;
    /**
     * 是否允许评论
     */
    private Boolean commentEnabled;
    /**
     * 是否允许投稿
     */
    private Boolean contributionEnabled;
    /**
     * 是否允许搜索
     */
    private Boolean searchEnabled;

    // ========== 展示与列表规则 ==========

    /**
     * 是否导航菜单
     */
    private Boolean navigationEnabled;
    /**
     * 是否书籍目录
     */
    private Boolean bookModeEnabled;
    /**
     * 每页条数
     */
    private Integer pageSize;
    /**
     * 是否倒序排序
     */
    private Boolean orderDesc;

    // ========== SEO 与模型字段 ==========

    /**
     * SEO 标题
     */
    private String seoTitle;
    /**
     * SEO 关键字
     */
    private String seoKeywords;
    /**
     * SEO 描述
     */
    private String seoDescription;
    /**
     * 栏目模型普通字段值 JSON
     *
     * 存放栏目模型中非大文本字段的值，例如 {@code {"bannerStyle":"wide","pageSize":20}}。
     */
    private String modelFieldValues;
    /**
     * 栏目模型内容字段值 JSON
     *
     * 存放栏目模型中富文本等大字段的值，例如 {@code {"introduction":"<p>栏目介绍</p>"}}。
     */
    private String modelContentValues;

    // ========== 访问统计 ==========

    /**
     * 栏目累计浏览次数
     *
     * 访问当前栏目页、当前栏目文章或下级栏目内容时，均沿栏目路径向上累计。
     */
    private Long viewCount;
    /**
     * 当前栏目页自身浏览次数
     *
     * 不包含文章页和下级栏目内容的访问次数。
     */
    private Long selfViewCount;

}
