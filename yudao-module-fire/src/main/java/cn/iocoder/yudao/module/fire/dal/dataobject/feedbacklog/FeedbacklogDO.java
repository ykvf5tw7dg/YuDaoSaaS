package cn.iocoder.yudao.module.fire.dal.dataobject.feedbacklog;

import lombok.*;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 反馈日志 DO
 *
 * @author eli
 */
@TableName("fire_feedbacklog")
@KeySequence("fire_feedbacklog_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FeedbacklogDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;

    /**
     * 设备ID
     */
    private Long deviceId;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备SN
     */
    private String deviceSn;

    /**
     * 设备型号名称
     */
    private String deviceTypeName;

    /**
     * 企业名称
     */
    private String companyName;

    /**
     * 场所ID
     */
    private Long placeId;

    /**
     * 场所名称
     */
    private String placeName;

    /**
     * 主机编号
     */
    private Integer deviceAddr;

    /**
     * 回路编号
     */
    private Integer loopAddr;

    /**
     * 探点地址
     */
    private Integer pointAddr;

    /**
     * 控制编号
     */
    private Integer ctrlNo;

    /**
     * 二次码
     */
    private String deviceCode;

    /**
     * 反馈类型（事件 eventType hex，如 0001/0009/000a 等）
     */
    private String feedbackType;

    /**
     * 反馈内容
     */
    private String feedbackContent;

    /**
     * 反馈发生时间
     */
    private LocalDateTime feedbackTime;

    /**
     * 来源 0设备上报 1平台手动
     */
    private Integer source;

    /**
     * 备注
     */
    private String remark;

}
