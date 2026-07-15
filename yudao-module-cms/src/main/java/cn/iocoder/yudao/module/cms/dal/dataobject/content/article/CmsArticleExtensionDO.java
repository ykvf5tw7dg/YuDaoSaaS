package cn.iocoder.yudao.module.cms.dal.dataobject.content.article;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.cms.enums.content.common.CmsEditorTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * CMS 文章扩展 DO：与 {@link CmsArticleDO} 使用共享主键的一对一结构
 *
 * @author 芋道源码
 */
@TableName("cms_article_extension")
@KeySequence("cms_article_extension_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CmsArticleExtensionDO extends BaseDO {

    /**
     * 文章扩展编号
     *
     * 与 {@link CmsArticleDO#getId()} 共享主键，一条文章最多对应一条扩展记录。
     */
    @TableId
    private Long id;

    // ========== 标题与链接 ==========

    /**
     * 标题
     */
    private String title;
    /**
     * 副标题
     */
    private String subtitle;
    /**
     * 完整标题
     */
    private String fullTitle;
    /**
     * URL 别名
     */
    private String alias;
    /**
     * 转向链接地址
     */
    private String linkUrl;
    /**
     * 是否在新窗口打开
     */
    private Boolean targetBlank;

    // ========== SEO 与署名 ==========

    /**
     * SEO 关键字
     */
    private String seoKeywords;
    /**
     * SEO 描述或文章摘要
     */
    private String seoDescription;
    /**
     * 作者
     */
    private String author;
    /**
     * 编辑
     */
    private String editor;
    /**
     * 内容来源
     */
    private String source;

    // ========== 正文与模型内容 ==========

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
    /**
     * 文章模型普通字段值 JSON
     *
     * 存放文章模型中非大文本字段的值，例如 {@code {"difficulty":"advanced","readingTime":12}}。
     */
    private String modelFieldValues;
    /**
     * 文章模型内容字段值 JSON
     *
     * 存放文章模型中富文本等大字段的值，例如 {@code {"appendix":"<p>扩展内容</p>"}}。
     */
    private String modelContentValues;

    // ========== 媒体与附件 ==========

    /**
     * 标题图片地址
     */
    private String imageUrl;
    /**
     * 可播放的视频地址
     */
    private String videoUrl;
    /**
     * 视频原文件地址
     */
    private String videoOriginalUrl;
    /**
     * 视频时长
     */
    private Integer videoDuration;
    /**
     * 可播放的音频地址
     */
    private String audioUrl;
    /**
     * 音频原文件地址
     */
    private String audioOriginalUrl;
    /**
     * 音频时长
     */
    private Integer audioDuration;
    /**
     * 主附件地址
     */
    private String fileUrl;
    /**
     * 主附件名称
     */
    private String fileName;
    /**
     * 主附件大小，单位为字节
     */
    private Long fileSize;
    /**
     * 文库转换后的文件地址
     */
    private String documentUrl;
    /**
     * 文库原文件地址
     */
    private String documentOriginalUrl;
    /**
     * 文库文件名称
     */
    private String documentName;
    /**
     * 文库文件大小，单位为字节
     */
    private Long documentSize;
    /**
     * 图片集合（JSON 序列化）
     *
     * 示例：{@code [{"name":"封面","description":"架构图","url":"/uploads/arch.png"}]}
     */
    private String images;
    /**
     * 文件集合（JSON 序列化）
     *
     * 示例：{@code [{"name":"源码.zip","url":"/uploads/source.zip","length":1024}]}
     */
    private String files;

    // ========== 模板与静态化 ==========

    /**
     * 独立文章模板
     */
    private String articleTemplate;
    /**
     * 独立静态路径
     */
    private String articleStaticPath;
    /**
     * PC 端生成的静态页文件
     */
    private String staticFilePath;
    /**
     * 移动端生成的静态页文件
     */
    private String mobileStaticFilePath;

    // ========== 审核信息 ==========

    /**
     * BPM 流程实例编号
     *
     * 关联 Flowable ProcessInstance 的 id 属性，用于查询文章对应的审核流程。
     */
    private String processInstanceId;
    /**
     * 审核退回原因
     */
    private String rejectReason;

    // ========== 互动设置与统计 ==========

    /**
     * 是否允许评论
     */
    private Boolean commentEnabled;
    /**
     * 评论次数
     */
    private Integer commentCount;
    /**
     * 下载次数
     */
    private Integer downloadCount;
    /**
     * 收藏次数
     */
    private Integer favoriteCount;
    /**
     * 点赞次数
     */
    private Integer upCount;
    /**
     * 点踩次数
     */
    private Integer downCount;

    // ========== 访问统计 ==========

    /**
     * 总浏览次数
     */
    private Long viewCount;
    /**
     * 当日浏览次数
     */
    private Integer dayViewCount;
    /**
     * 当周浏览次数
     */
    private Integer weekViewCount;
    /**
     * 当月浏览次数
     */
    private Integer monthViewCount;
    /**
     * 当季度浏览次数
     */
    private Integer quarterViewCount;
    /**
     * 当年浏览次数
     */
    private Long yearViewCount;

}
