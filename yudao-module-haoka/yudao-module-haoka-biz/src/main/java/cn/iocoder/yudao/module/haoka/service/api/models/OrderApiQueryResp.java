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
     * 1	生产异常	-430
     * 2	开卡失败	-460
     * 3	提交异常	0
     * 4	开卡中	470
     * 5	待发货	500
     * 6	已发货	550
     * 7	已激活	700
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

    private String supplierPhoneNumber;

    private boolean needUpdateProducePhoneNum = false;
}
