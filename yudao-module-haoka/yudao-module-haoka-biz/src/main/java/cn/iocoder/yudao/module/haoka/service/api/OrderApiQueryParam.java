package cn.iocoder.yudao.module.haoka.service.api;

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
}
