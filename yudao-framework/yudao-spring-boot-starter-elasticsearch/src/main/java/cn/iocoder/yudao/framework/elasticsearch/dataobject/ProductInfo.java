package cn.iocoder.yudao.framework.elasticsearch.dataobject;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductInfo {
    private String productName;
    private String productDescription;
    private String color;
    private Integer price;
}

