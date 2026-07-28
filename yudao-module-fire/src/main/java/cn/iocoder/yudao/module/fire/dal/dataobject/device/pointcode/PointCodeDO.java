package cn.iocoder.yudao.module.fire.dal.dataobject.device.pointcode;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 消防主机点位点码表 DO
 *
 * @author 芋道源码
 */
@TableName("fire_device_pointcode")
@KeySequence("fire_device_pointcode_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PointCodeDO extends BaseDO {

    /**
     * 点位主键ID
     */
    @TableId
    private Long id;
    /**
     * 所属设备ID
     */
    private Long deviceId;
    /**
     * 控制器号
     */
    private Integer deviceAddr;
    /**
     * 回路卡号
     */
    private Integer loopCard;
    /**
     * 回路地址
     */
    private Integer loopAddr;
    /**
     * 探点地址
     */
    private Integer pointAddr;
    /**
     * 点位二次码
     */
    private String deviceCode;
    /**
     * 点位描述
     */
    private String description;
    /**
     * 单元类型编码
     */
    private Integer unitType;
    /**
     * 0否 1总线 99反馈
     */
    private Integer totalThread;
    /**
     * 0否 1多线设备
     */
    private Boolean multiThread;
    /**
     * 有无反馈状态
     */
    private Boolean threadStatus;
    /**
     * 0停用 1启用
     */
    private Boolean status;
    /**
     * 备注
     */
    private String remark;

}
