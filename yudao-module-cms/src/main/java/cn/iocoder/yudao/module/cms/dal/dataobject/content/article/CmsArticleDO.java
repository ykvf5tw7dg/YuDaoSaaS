package cn.iocoder.yudao.module.cms.dal.dataobject.content.article;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.content.channel.CmsChannelDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.config.site.CmsSiteDO;
import cn.iocoder.yudao.module.cms.enums.content.article.CmsArticleInputTypeEnum;
import cn.iocoder.yudao.module.cms.enums.content.article.CmsArticleStatusEnum;
import cn.iocoder.yudao.module.cms.enums.content.article.CmsArticleSourceTypeEnum;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * CMS 文章 DO
 *
 * @author 芋道源码
 */
@TableName("cms_article")
@KeySequence("cms_article_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsArticleDO extends TenantBaseDO {

    // ========== 标识与归属 ==========

    /**
     * 文章编号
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
     * 栏目编号
     *
     * 关联 {@link CmsChannelDO#getId()}
     */
    private Long channelId;
    /**
     * 归属部门编号（用于数据权限和绩效统计）
     *
     * 关联 {@link DeptDO#getId()}
     */
    private Long deptId;

    // ========== 来源信息 ==========

    /**
     * 源文章编号
     *
     * 关联 {@link CmsArticleDO#getId()}，与 {@link #sourceType} 一起描述复制、映射和引用文章的来源关系。
     */
    private Long sourceId;
    /**
     * 与源文章的关系类型
     *
     * 枚举 {@link CmsArticleSourceTypeEnum}
     */
    private Integer sourceType;
    /**
     * 录入来源
     *
     * 枚举 {@link CmsArticleInputTypeEnum}
     */
    private Integer inputType;

    // ========== 发布状态 ==========

    /**
     * 文章状态
     *
     * 枚举 {@link CmsArticleStatusEnum}
     */
    private Integer status;

    /**
     * 发布日期
     */
    private LocalDateTime publishTime;
    /**
     * 上线日期
     */
    private LocalDateTime onlineTime;
    /**
     * 下线日期
     */
    private LocalDateTime offlineTime;

    // ========== 展示与排序 ==========

    /**
     * 置顶级别
     */
    private Integer stickyLevel;
    /**
     * 置顶到期时间
     *
     * 为空表示不自动到期；到期后生命周期任务会取消置顶。
     */
    private LocalDateTime stickyExpireTime;
    /**
     * 是否有标题图片
     *
     * 由文章图片字段自动计算，用于列表和搜索筛选。
     */
    private Boolean hasImage;
    /**
     * 排序
     */
    private Long sort;

}
