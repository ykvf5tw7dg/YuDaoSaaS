package cn.iocoder.yudao.module.cms.dal.dataobject.content.tag;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.config.site.CmsSiteDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * CMS 标签 DO
 *
 * @author 芋道源码
 */
@TableName("cms_tag")
@KeySequence("cms_tag_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsTagDO extends TenantBaseDO {

    /**
     * 标签编号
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
     * 名称
     */
    private String name;
    /**
     * 描述
     */
    private String description;
    /**
     * 关联文章数量
     *
     * 根据 {@link CmsArticleTagDO} 的有效关联记录维护，不允许通过标签新增、修改接口直接设置。
     */
    private Integer articleCount;

}
