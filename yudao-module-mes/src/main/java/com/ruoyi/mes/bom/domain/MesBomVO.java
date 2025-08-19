package com.ruoyi.mes.bom.domain;

import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * BOM清单对象 mes_bom
 *
 * @author robin
 * @date 2022-12-07
 */
@Data
public class MesBomVO extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 工艺编号 */
    private String processCode;

    /** 工艺名称 */
    private String process;
    @Excel(name = "序号")
    private String number;
    /** 物料编号 */
    @Excel(name = "母件编码")
    private String materialCode;

    /** 物料名称 */
    @Excel(name = "母件名称")
    private String materialName;

    /** 规格型号 */
    @Excel(name = "规格型号")
    private String materialModel;
    @Excel(name = "子件编码")
    private String childMaterCode;
    @Excel(name = "子件大类编码")
    private String childBigMaterCode;
    @Excel(name = "子件名称")
    private String childMaterName;
    @Excel(name = "子件规格型号")
    private String childMaterModel;
    @Excel(name = "单位")
    private String unit;
    @Excel(name = "子件基本用量")
    private String childMaterCount;

    /** BOM编号 */
    private String bomCode;

    /** 版本号 */
    private String bomVersion;

    /** 物料清单 */
    private String materialList;


}
