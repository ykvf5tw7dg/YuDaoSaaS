package com.jyc.module.labor.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 工资表数据DTO
 * 包含表头、数据行和合并单元格信息，用于PDF生成时保留原始格式
 */
@Data
public class SalaryTableDTO {

    /**
     * 第一行表头（可能包含合并单元格）
     */
    private List<String> headerRow1;

    /**
     * 第二行表头
     */
    private List<String> headerRow2;

    /**
     * 员工数据行（每行对应一个员工）
     * Map的key为列名，value为单元格值
     */
    private List<Map<String, String>> dataRows;

    /**
     * 合并单元格区域列表
     */
    private List<MergedRegionDTO> mergedRegions;

    /**
     * 跳过的列数（通常跳过员工编号、姓名等基本信息列）
     */
    private int skipColumns;

    /**
     * 员工编号列索引
     */
    private int employeeIdColumnIndex;

    /**
     * 姓名列索引
     */
    private int nameColumnIndex;

    /**
     * 总列数
     */
    private int totalColumns;
}