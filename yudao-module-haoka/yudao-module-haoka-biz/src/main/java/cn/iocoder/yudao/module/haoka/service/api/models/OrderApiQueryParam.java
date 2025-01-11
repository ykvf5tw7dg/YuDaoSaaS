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


    /**
     * 在售商品ID
     */
    private Long onSaleProductId;
    /**
     * 上游接口ID
     */
    private Long superiorApiId;
    /**
     * 产品上游接口配置ID
     */
    private Long superiorProductConfigId;

    /**
     * 请求参数
     */
    private String orderCreateRequest;
    /**
     * 返回参数
     */
    private String orderCreateResponse;
}
