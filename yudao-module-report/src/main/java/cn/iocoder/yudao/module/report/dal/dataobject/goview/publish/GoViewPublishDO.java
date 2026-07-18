package cn.iocoder.yudao.module.report.dal.dataobject.goview.publish;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * GoView 发布记录表
 *
 * @author 芋道源码
 */
@TableName(value = "report_go_view_publish", autoResultMap = true)
@KeySequence("report_go_view_publish_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewPublishDO extends BaseDO {

    @TableId
    private Long id;
    /**
     * 项目编号
     */
    private Long projectId;
    /**
     * 公开预览短码
     */
    private String code;
    /**
     * 预览地址
     */
    private String previewUrl;
    /**
     * 分享地址
     */
    private String shareUrl;
    /**
     * 访问密码哈希值
     */
    private String passwordHash;
    /**
     * 状态：0-未发布 1-已发布
     */
    private Integer status;
    /**
     * 发布时间
     */
    private LocalDateTime publishedAt;
}
