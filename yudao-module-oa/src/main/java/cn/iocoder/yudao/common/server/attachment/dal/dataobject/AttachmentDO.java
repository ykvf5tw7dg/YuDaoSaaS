package cn.iocoder.yudao.common.server.attachment.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 通用附件信息 DO
 *
 * @author 宇擎源码
 */
@TableName("common_attachment")
@KeySequence("common_attachment_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttachmentDO extends BaseDO {

    @TableId
    private Long id;

    private String businessType;

    private Long businessId;

    private String fileName;

    private String filePath;

    private String fileUrl;

    private Long fileSize;

    private String fileType;

    private String fileExtension;

    private LocalDateTime uploadTime;

    private Integer sortOrder;

    private String remark;

}
