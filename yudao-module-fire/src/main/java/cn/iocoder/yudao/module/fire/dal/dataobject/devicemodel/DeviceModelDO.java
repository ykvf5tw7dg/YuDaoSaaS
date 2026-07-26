package cn.iocoder.yudao.module.fire.dal.dataobject.devicemodel;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 设备型号分类 DO
 *
 * @author eli
 */
@TableName("fire_device_model")
@KeySequence("fire_device_model_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceModelDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;

    /**
     * 编码
     */
    private String code;

    /**
     * 父级编码（顶级为0）
     */
    private String parentCode;

    /**
     * 名称
     */
    private String name;

    /**
     * 消防控制配置ID
     */
    private String fireControlConfigId;

    /**
     * 排序号
     */
    private Integer orderNum;

    /**
     * 状态（1=启用）
     */
    private Integer status;

    /**
     * 是否末级节点
     */
    private Boolean finalLevel;

}
