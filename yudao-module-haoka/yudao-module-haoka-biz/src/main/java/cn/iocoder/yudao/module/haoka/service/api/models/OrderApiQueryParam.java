package cn.iocoder.yudao.module.haoka.service.api.models;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.*;


@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderApiQueryParam {

    /**
     * 好卡系统订单ID
     */
    private Long id;

    private Long productId;
    /**
     * 上游订单ID
     */
    private String supplierOrderId;

    /**
     * 实际生产号码
     */
    private String planMobileProduced;
}
