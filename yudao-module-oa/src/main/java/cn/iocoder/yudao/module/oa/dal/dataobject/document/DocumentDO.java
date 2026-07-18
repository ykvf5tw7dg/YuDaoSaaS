package cn.iocoder.yudao.module.oa.dal.dataobject.document;

import lombok.*;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 公文信息 DO
 *
 * @author gnomeshgh
 */
@TableName("oa_document")
@KeySequence("oa_document_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentDO extends BaseDO {

    /**
     * ID
     */
    @TableId
    private Long id;

    /**
     * 标题
     */
    private String title;

    /**
     * 文号（如 "XX字〔2026〕1号"）
     */
    private String docNumber;

    /**
     * 公文类型
     *
     * 枚举：incoming-收文，outgoing-发文，internal-内部签报
     */
    private String docType;

    /**
     * 来文/发文单位
     */
    private String sendUnit;

    /**
     * 主送/抄送单位
     */
    private String receiveUnit;

    /**
     * 密级
     *
     * 枚举：public-公开，internal-内部，confidential-机密，secret-秘密
     */
    private String securityLevel;

    /**
     * 紧急程度
     *
     * 枚举：normal-普通，urgent-加急，emergency-特急
     */
    private String urgency;

    /**
     * 正文内容（富文本）
     */
    private String content;

    /**
     * 附件（逗号分隔的URL列表）
     */
    private String attachmentUrls;

    /**
     * 标签（逗号分隔）
     */
    private String tags;

    /**
     * 状态
     *
     * 枚举：draft-草稿，published-已发布，archived-已归档
     */
    private String status;

    /**
     * 备注
     */
    private String remark;

}
