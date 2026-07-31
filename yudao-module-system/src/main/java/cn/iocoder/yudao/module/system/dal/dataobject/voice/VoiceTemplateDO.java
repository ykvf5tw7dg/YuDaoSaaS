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
 * 语音模板 DO
 *
 * @author eli
 */
@TableName(value = "system_voice_template", autoResultMap = true)
@KeySequence("system_voice_template_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@TenantIgnore
public class VoiceTemplateDO extends BaseDO {

    /**
     * 自增编号
     */
    private Long id;

    // ========= 模板相关字段 =========

    /**
     * 启用状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * 模板编码，保证唯一
     */
    private String code;
    /**
     * 模板名称
     */
    private String name;
    /**
     * 模板内容
     *
     * 内容的参数，使用 {} 包括，例如说 {name}
     */
    private String content;
    /**
     * 参数数组(自动根据内容生成，存为 JSON 字符串)
     */
    private String params;
    /**
     * 备注
     */
    private String remark;
    /**
     * 阿里云 TTS 模板 Code
     */
    private String ttsCode;

    // ========= 渠道相关字段 =========

    /**
     * 语音渠道编号
     *
     * 关联 {@link VoiceChannelDO#getId()}
     */
    private Long channelId;

}
