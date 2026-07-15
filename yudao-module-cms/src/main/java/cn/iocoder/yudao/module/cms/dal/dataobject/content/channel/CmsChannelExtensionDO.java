package cn.iocoder.yudao.module.cms.dal.dataobject.content.channel;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.cms.enums.content.common.CmsEditorTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * CMS 栏目扩展 DO：与 {@link CmsChannelDO} 使用共享主键的一对一结构，保存单页正文及静态化结果。
 *
 * @author 芋道源码
 */
@TableName("cms_channel_extension")
@KeySequence("cms_channel_extension_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsChannelExtensionDO extends BaseDO {

    /**
     * 栏目扩展编号
     *
     * 与 {@link CmsChannelDO#getId()} 共享主键，一个栏目最多对应一条扩展记录。
     */
    @TableId
    private Long id;

    // ========== 静态化结果 ==========

    /**
     * 静态页文件
     */
    private String staticFilePath;
    /**
     * 手机端静态页文件
     */
    private String mobileStaticFilePath;

    // ========== 正文内容 ==========
    /**
     * 正文编辑器类型
     *
     * 枚举 {@link CmsEditorTypeEnum}
     */
    private Integer editorType;
    /**
     * HTML 正文
     *
     * 富文本直接存储该字段；Markdown 内容也可将渲染后的 HTML 存入该字段供前台输出。
     */
    private String html;
    /**
     * Markdown 源稿
     *
     * 与 {@link #html} 分开保存，保证再次编辑时不丢失 Markdown 语法信息。
     */
    private String markdown;

}
