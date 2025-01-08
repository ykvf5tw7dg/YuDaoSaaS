package cn.iocoder.yudao.module.haoka.service.api.models;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;


@Data
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderApiCreateParam {

    private String orderCreateParam;

    /**
     * 订单ID AAA
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 产品ID SKU AAA
     */
    private Long productId;


    /**
     * 购买号码 AAA
     */
    private String planMobile;

    /**
     * 收获地址
     */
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
    private String addressDistrictCode;

    /**
     * 详细地址 AAA
     */
    private String address;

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

}
