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
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderApiQueryResp extends BaseDO {

    private Object data;


    /**
     * 上游订单状态描述
     */
    private String supplierOrderStatusDesc;

    /**
     * 订单状态
     */
    private String orderStatusCode;

    /**
     * 物流单号
     */
    private String trackingNumber;

    /**
     * 物流公司名称
     */
    private String trackingCompany;

}
