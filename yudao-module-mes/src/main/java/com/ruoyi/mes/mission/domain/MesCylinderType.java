package com.ruoyi.mes.mission.domain;

import java.math.BigDecimal;

import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 气瓶维护对象 mes_cylinder_type
 * 
 * @author machi
 * @date 2024-12-30
 */
@Data
public class MesCylinderType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 自增的ID */
    private Long id;

    /** 气瓶类型 */
    private Long type;

    /** 气瓶名称 */
    @Excel(name = "气瓶名称")
    private String typeName;

    /** 制造许可号 */
    @Excel(name = "制造许可号")
    private String manufacturingPermit;

    /** 充装介质 */
    @Excel(name = "充装介质")
    private String fillingMedium;

    /** 规格型号 */
    @Excel(name = "规格型号")
    private String specificationModel;

    /** 公称容积 */
    @Excel(name = "公称容积")
    private BigDecimal nominalVolume;

    /** 壁厚 */
    @Excel(name = "壁厚")
    private BigDecimal wallThickness;

    /** 气密性压力 */
    @Excel(name = "气密性压力")
    private BigDecimal gasTightnessPressure;

    /** 水压压力 */
    @Excel(name = "水压压力")
    private BigDecimal hydrostaticPressure;

    /** 气瓶编号 */
    @Excel(name = "气瓶编号")
    private String codeNumber;

    /**
     * 气瓶序号最大值
     */
    private String maxNumber;

    private String imgPath;

    /**
     * 型式试验证书
     */
    private String imgPath2;

}
