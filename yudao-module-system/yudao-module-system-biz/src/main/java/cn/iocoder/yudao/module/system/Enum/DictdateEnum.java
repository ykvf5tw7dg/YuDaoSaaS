package cn.iocoder.yudao.module.system.Enum;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 字典查询规则校验
 */
@AllArgsConstructor
@Getter
public enum DictdateEnum  {
    QRMATCH("erp_product_qr_match","qr"),
    BARCODEMATCH("erp_product_barcode_match","barcode"),
    LONG("long","长度匹配"),
    HEAD("head","头部匹配");

    private final String code;
    private final String remake;

}


