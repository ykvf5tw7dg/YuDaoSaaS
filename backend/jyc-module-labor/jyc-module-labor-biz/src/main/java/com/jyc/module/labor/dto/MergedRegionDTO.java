package com.jyc.module.labor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 合并单元格区域信息DTO
 * 用于存储Excel中的合并单元格信息，以便在PDF生成时应用相应的样式
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MergedRegionDTO {

    /**
     * 起始行号（0-based）
     */
    private int firstRow;

    /**
     * 结束行号（0-based）
     */
    private int lastRow;

    /**
     * 起始列号（0-based）
     */
    private int firstColumn;

    /**
     * 结束列号（0-based）
     */
    private int lastColumn;

    /**
     * 判断是否为横向合并（多列合并）
     */
    public boolean isHorizontalMerge() {
        return lastColumn > firstColumn;
    }

    /**
     * 判断是否为纵向合并（多行合并）
     */
    public boolean isVerticalMerge() {
        return lastRow > firstRow;
    }

    /**
     * 获取合并的行数
     */
    public int getRowCount() {
        return lastRow - firstRow + 1;
    }

    /**
     * 获取合并的列数
     */
    public int getColumnCount() {
        return lastColumn - firstColumn + 1;
    }
}