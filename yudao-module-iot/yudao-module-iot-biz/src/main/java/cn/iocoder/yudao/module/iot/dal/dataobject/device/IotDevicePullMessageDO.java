package cn.iocoder.yudao.module.iot.dal.dataobject.device;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.iot.core.enums.IotPullMessageStatusEnum;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * IoT 设备待拉取消息 DO
 *
 * 用于存储设备离线时的下行消息，设备上线后通过 Pull API 拉取
 *
 * @author 芋道源码
 */
@TableName("iot_device_pull_message")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IotDevicePullMessageDO extends BaseDO {

    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 设备 ID
     *
     * 关联 {@link IotDeviceDO#getId()}
     */
    private Long deviceId;

    /**
     * 租户 ID
     */
    private Long tenantId;

    /**
     * 消息 ID
     *
     * 关联 {@link cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage#getId()}
     */
    private String messageId;

    /**
     * 消息方法
     *
     * 例如：thing.property.set（属性设置）
     */
    private String method;

    /**
     * 消息内容（JSON 格式）
     *
     * 存储完整的 {@link cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage} 对象
     */
    private String messageContent;

    /**
     * 消息状态
     *
     * 枚举 {@link IotPullMessageStatusEnum}
     * 0-待拉取，1-已拉取，2-已确认，3-已过期
     */
    private Integer status;

    /**
     * 重试次数
     */
    private Integer retryCount;

    /**
     * 最大重试次数
     *
     * 默认 3 次
     */
    private Integer maxRetryCount;

    /**
     * 过期时间
     *
     * 默认创建后 7 天
     */
    private LocalDateTime expireTime;

    /**
     * 拉取时间
     */
    private LocalDateTime pulledTime;

    /**
     * 确认时间
     */
    private LocalDateTime confirmedTime;

}
