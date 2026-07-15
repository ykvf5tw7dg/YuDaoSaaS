package cn.iocoder.yudao.module.cms.dal.dataobject.content.block;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.cms.dal.dataobject.config.site.CmsSiteDO;
import cn.iocoder.yudao.module.cms.enums.content.block.CmsBlockScopeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * CMS 内容块 DO
 *
 * @author 芋道源码
 */
@TableName("cms_block")
@KeySequence("cms_block_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsBlockDO extends TenantBaseDO {

    // ========== 标识与基本信息 ==========

    /**
     * 内容块编号
     */
    @TableId
    private Long id;
    /**
     * 站点编号。全局共享内容块为空。
     *
     * 关联 {@link CmsSiteDO#getId()}
     */
    private Long siteId;
    /**
     * 内容块名称
     */
    private String name;
    /**
     * 内容块别名
     */
    private String alias;
    /**
     * 共享范围
     *
     * 枚举 {@link CmsBlockScopeEnum}
     */
    private Integer scope;

    // ========== 可用字段 ==========

    /**
     * 是否启用链接地址
     */
    private Boolean linkUrlEnabled;
    /**
     * 是否启用副标题
     */
    private Boolean subtitleEnabled;
    /**
     * 是否启用描述
     */
    private Boolean descriptionEnabled;
    /**
     * 是否启用图片
     */
    private Boolean imageEnabled;
    /**
     * 是否启用手机端图片
     */
    private Boolean mobileImageEnabled;
    /**
     * 是否启用视频
     */
    private Boolean videoEnabled;

    // ========== 必填规则 ==========

    /**
     * 链接地址是否必填
     *
     * 仅在 {@link #linkUrlEnabled} 为 {@code true} 时生效；关联文章的内容项可以使用文章地址。
     */
    private Boolean linkUrlRequired;
    /**
     * 副标题是否必填
     */
    private Boolean subtitleRequired;
    /**
     * 描述是否必填
     */
    private Boolean descriptionRequired;
    /**
     * 图片是否必填
     */
    private Boolean imageRequired;
    /**
     * 手机端图片是否必填
     */
    private Boolean mobileImageRequired;
    /**
     * 视频是否必填
     */
    private Boolean videoRequired;

    // ========== 媒体规格 ==========

    /**
     * 图片宽度，单位：像素
     */
    private Integer imageWidth;
    /**
     * 图片高度，单位：像素
     */
    private Integer imageHeight;
    /**
     * 手机端图片宽度，单位：像素
     */
    private Integer mobileImageWidth;
    /**
     * 手机端图片高度，单位：像素
     */
    private Integer mobileImageHeight;

    // ========== 管理属性 ==========

    /**
     * 是否允许从文章管理推荐内容
     */
    private Boolean recommendationEnabled;
    /**
     * 状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * 排序，值越小越靠前
     */
    private Integer sort;

}
