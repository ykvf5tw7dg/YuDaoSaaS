package cn.iocoder.yudao.module.cms.dal.dataobject.config.site;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * CMS 站点扩展配置 DO
 *
 * @author 芋道源码
 */
@TableName("cms_site_extension")
@KeySequence("cms_site_extension_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsSiteExtensionDO extends BaseDO {

    // ========== 标识 ==========

    /**
     * 站点扩展编号
     *
     * 与 {@link CmsSiteDO#getId()} 共享主键，一个站点最多对应一条扩展记录。
     */
    @TableId
    private Long id;

    // ========== 编辑与页面生成配置 ==========

    /**
     * 编辑器配置 JSON
     *
     * 示例：{@code {"typesetting":{"fontFamily":"Microsoft YaHei","fontSize":"16px","lineHeight":"1.75","textIndent":true,"imageCenterAlign":true,"tableFullWidth":true,"emptyLine":"one","halfWidthCharConversion":true}}}。
     */
    private String editorSettings;
    /**
     * 水印配置 JSON
     *
     * 示例：{@code {"enabled":true,"overlay":"/uploads/watermark.png","position":9,"dissolve":50,"minWidth":300,"minHeight":300}}。
     */
    private String watermarkSettings;
    /**
     * 静态化配置 JSON
     *
     * 示例：{@code {"enabled":true,"auto":true,"listPages":20,"index":"/index","channel":"/channels/{channel_alias}/index","article":"/articles/{article_id}"}}。
     */
    private String htmlSettings;

    // ========== 互动配置 ==========

    /**
     * 留言板配置 JSON
     *
     * 示例：{@code {"enabled":true,"loginRequired":false}}。
     */
    private String messageBoardSettings;

    // ========== 模型字段值 ==========

    /**
     * 站点模型普通字段值 JSON
     *
     * 字段结构由 {@link CmsSiteDO#getModelId()} 关联的站点设置模型定义。
     * 示例：{@code {"icp":"赣ICP备...","company":"某某公司"}}。
     */
    private String modelFieldValues;
    /**
     * 站点模型内容字段值 JSON
     *
     * 存放富文本等大字段的值。示例：{@code {"footerHtml":"<p>版权信息</p>"}}。
     */
    private String modelContentValues;

}
