package cn.iocoder.yudao.module.report.dal.dataobject.goview.pushchannel;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.mybatis.core.type.EncryptTypeHandler;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 推送渠道表
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_push_channel", autoResultMap = true)
@KeySequence("report_go_view_push_channel_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewPushChannelDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 推送名称
     */
    private String pushName;
    /**
     * 推送类型
     */
    private Integer pushType;
    /**
     * Webhook 地址
     */
    private String webhook;
    /**
     * 机器人签名
     */
    private String robotSign;
    /**
     * 发件人邮箱
     */
    private String senderEmail;
    /**
     * 邮件服务器地址
     */
    private String emailHost;
    /**
     * 邮件服务器端口
     */
    private String emailPort;
    /**
     * 用户名
     */
    private String username;
    /**
     * 密码（加密存储）
     */
    @TableField(typeHandler = EncryptTypeHandler.class)
    private String password;
    /**
     * 收件人邮箱
     */
    private String recipientEmail;
    /**
     * Access Key
     */
    private String accessKey;
    /**
     * Secret Key（加密存储）
     */
    @TableField(typeHandler = EncryptTypeHandler.class)
    private String secretKey;
    /**
     * 区域 ID
     */
    private String regionId;
    /**
     * 应用 ID
     */
    private String appId;
    /**
     * 应用 Key（加密存储）
     */
    @TableField(typeHandler = EncryptTypeHandler.class)
    private String appKey;
    /**
     * 短信签名
     */
    private String smsSign;
    /**
     * 推送参数
     */
    private String pushParam;
    /**
     * 备注
     */
    private String remark;
}
