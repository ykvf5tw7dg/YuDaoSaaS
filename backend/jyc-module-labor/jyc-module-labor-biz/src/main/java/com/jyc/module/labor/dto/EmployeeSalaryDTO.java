package com.jyc.module.labor.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 员工工资数据DTO
 * 用于存储合并后的员工信息和工资信息
 */
@Data
public class EmployeeSalaryDTO {

    /**
     * 员工编号
     */
    private String employeeId;

    /**
     * 姓名
     */
    private String name;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 部门
     */
    private String department;

    /**
     * 职位
     */
    private String position;

    /**
     * 入职日期
     */
    private String entryDate;

    /**
     * 身份证号码（用于生成PDF密码）
     */
    private String idCard;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 工资明细数据
     * key: 工资项名称, value: 金额
     */
    private Map<String, BigDecimal> salaryItems;

    /**
     * 工资月份
     */
    private String salaryMonth;

    /**
     * 原始工资数据（用于PDF生成）
     */
    private Map<String, Object> rawSalaryData;

    // ==================== PDF生成所需的表格结构信息 ====================

    /**
     * 第一行表头（包含合并单元格处理后的值）
     */
    private List<String> headerRow1;

    /**
     * 第二行表头
     */
    private List<String> headerRow2;

    /**
     * 员工数据行（工资数据）
     */
    private List<String> employeeDataRow;

    /**
     * 合并单元格区域列表（用于PDF表格合并）
     */
    private List<MergedRegionDTO> mergedRegions;

    /**
     * 跳过的列数
     */
    private int skipColumns;

    /**
     * 员工在工资表中的行号（0-based，从数据行开始计数）
     */
    private int rowIndex;
}