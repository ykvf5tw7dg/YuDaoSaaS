package cn.iocoder.yudao.module.cms.dal.dataobject.content.tag;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.content.article.CmsArticleDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * CMS 文章标签关联 DO：一条记录表示一篇文章关联一个标签
 *
 * @author 芋道源码
 */
@TableName("cms_article_tag")
@KeySequence("cms_article_tag_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsArticleTagDO extends TenantBaseDO {

    /**
     * 关联编号
     */
    @TableId
    private Long id;
    /**
     * 文章编号
     *
     * 关联 {@link CmsArticleDO#getId()}
     */
    private Long articleId;
    /**
     * 标签编号
     *
     * 关联 {@link CmsTagDO#getId()}
     */
    private Long tagId;
    /**
     * 排序
     *
     * 数值越小，在文章的标签列表中越靠前。
     */
    private Integer sort;

}
