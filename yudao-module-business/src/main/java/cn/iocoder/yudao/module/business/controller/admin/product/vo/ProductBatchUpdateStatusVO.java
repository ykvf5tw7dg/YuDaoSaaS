package cn.iocoder.yudao.module.business.controller.admin.product.vo;

import lombok.Data;
import java.util.List;


@Data
public class ProductBatchUpdateStatusVO {

    private List<Long> ids;

    private Integer status;

}
