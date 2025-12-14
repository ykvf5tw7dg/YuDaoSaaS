package cn.iocoder.yudao.module.sale.controller.admin.customer.vo;

import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.annotations.ExcelColumnSelect;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.module.sale.enums.DictTypeConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 客户 Excel 导入 VO
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CxyCustomerImportExcelVO {

    @ExcelProperty("集团编号")
    private Long id;

    @ExcelProperty("集团名称")
    private String name;

    @ExcelProperty(value = "集团级别", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.CXY_CUSTOMER_TIER)
    @ExcelColumnSelect(dictType = DictTypeConstants.CXY_CUSTOMER_TIER)
    private Integer tier;

    @ExcelProperty(value = "行业", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.CXY_INDUSTRY)
    @ExcelColumnSelect(dictType = DictTypeConstants.CXY_INDUSTRY)
    private Integer industry;

}
