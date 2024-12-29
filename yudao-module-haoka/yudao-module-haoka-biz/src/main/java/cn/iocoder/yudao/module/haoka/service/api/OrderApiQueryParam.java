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

    private String outerOrderId;

    /**
     * 订单ID AAA
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 产品ID AAA
     */
    private Long productId;


    /**
     * 购买号码 AAA
     */
    private String planMobile;

    private String addressMobile;

    /**
     * 证件姓名 AAA
     */
    private String idCardName;

    /**
     * 身份证号 AAA
     */
    private String idCardNum;

    /**
     * 地址区 AAA
     */
    private String addressDistrict;

    /**
     * 详细地址 AAA
     */
    private String address;

}
