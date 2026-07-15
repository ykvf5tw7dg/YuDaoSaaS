package cn.iocoder.yudao.module.cms.dal.dataobject.content.block;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.content.article.CmsArticleDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.config.site.CmsSiteDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * CMS 内容块项 DO
 *
 * @author 芋道源码
 */
@TableName("cms_block_item")
@KeySequence("cms_block_item_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsBlockItemDO extends TenantBaseDO {

    // ========== 标识与归属 ==========

    /**
     * 内容块项编号
     */
    @TableId
    private Long id;
    /**
     * 站点编号
     *
     * 关联 {@link CmsSiteDO#getId()}。全局共享内容块的内容项仍归属具体站点。
     */
    private Long siteId;
    /**
     * 内容块编号
     *
     * 关联 {@link CmsBlockDO#getId()}
     */
    private Long blockId;
    /**
     * 文章编号
     *
     * 关联 {@link CmsArticleDO#getId()}。
     * 1. 非空表示由文章推荐形成，用于防止重复推荐和文章删除联动；
     * 2. 为空表示手工维护的内容项。
     */
    private Long articleId;

    // ========== 展示内容 ==========

    /**
     * 展示标题
     */
    private String title;
    /**
     * 展示副标题
     */
    private String subtitle;
    /**
     * 展示描述
     */
    private String description;

    // ========== 链接与媒体 ==========

    /**
     * 跳转链接地址
     */
    private String linkUrl;
    /**
     * 图片地址
     */
    private String imageUrl;
    /**
     * 手机端图片地址
     */
    private String mobileImageUrl;
    /**
     * 视频地址
     */
    private String videoUrl;
    /**
     * 是否在新窗口打开链接
     */
    private Boolean targetBlank;

    // ========== 状态与排序 ==========

    /**
     * 状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * 排序，值越小越靠前
     */
    private Long sort;

}
