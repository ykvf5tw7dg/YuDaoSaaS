package cn.iocoder.yudao.module.haoka.service.api.models;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 订单 DO
 *
 * @author xiongxiong
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderApiCreateResp extends BaseDO {

    /**
     * 接口数据对象
     */
    private String orderCreateResponse;

    /**
     * 上游订单ID
     */
    private String supplierOrderId;

    /**
     * 本地订单ID
     */
    private Long id;

    /**
     * 生产商ID
     */
    private Long producerId;
}
