package cn.iocoder.yudao.module.iot.dal.dataobject.config;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * IoT 配置 DO
 *
 * @author 芋道源码
 */
@TableName(value = "iot_config")
@KeySequence("iot_config_seq")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IotConfigDO extends TenantBaseDO {

    /**
     * 配置 ID
     */
    @TableId
    private Long id;

    /**
     * 配置键
     */
    private String configKey;

    /**
     * 配置值
     */
    private String configValue;

    /**
     * 配置类型：string, boolean, number
     */
    private String configType;

    /**
     * 配置描述
     */
    private String description;

}
