package cn.iocoder.yudao.module.system.dal.dataobject.voice;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 语音渠道 DO
 *
 * @author eli
 */
@TableName(value = "system_voice_channel", autoResultMap = true)
@KeySequence("system_voice_channel_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@TenantIgnore
public class VoiceChannelDO extends BaseDO {

    /**
     * 渠道编号
     */
    private Long id;
    /**
     * 渠道名称
     */
    private String name;
    /**
     * 服务商
     *
     * 枚举 ALIYUN 等
     */
    private String provider;
    /**
     * 启用状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * AccessKeyId
     */
    private String accessKeyId;
    /**
     * AccessKeySecret
     */
    private String accessKeySecret;
    /**
     * 被叫显号
     */
    private String calledShowNumber;
    /**
     * 备注
     */
    private String remark;

}
