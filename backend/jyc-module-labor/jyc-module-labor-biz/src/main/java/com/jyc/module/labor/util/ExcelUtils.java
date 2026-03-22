package com.jyc.module.labor.util;

import com.jyc.module.labor.dto.EmployeeSalaryDTO;
import com.jyc.module.labor.dto.MergedRegionDTO;
import com.jyc.module.labor.dto.SalaryTableDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 * Excel文件解析工具类
 */
@Slf4j
public class ExcelUtils {

    /**
     * 读取工资表（包含合并单元格信息）
     *
     * @param file 工资表文件
     * @return 工资表数据（包含合并单元格信息）
     */
    public static SalaryTableDTO readSalaryFileWithMergeInfo(byte[] fileData) throws IOException {
        SalaryTableDTO result = new SalaryTableDTO();

        try (InputStream is = new ByteArrayInputStream(fileData);
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);

            // 读取合并单元格区域
            List<MergedRegionDTO> mergedRegions = new ArrayList<>();
            List<CellRangeAddress> mergedAreas = sheet.getMergedRegions();
            for (CellRangeAddress range : mergedAreas) {
                MergedRegionDTO region = new MergedRegionDTO();
                region.setFirstRow(range.getFirstRow());
                region.setLastRow(range.getLastRow());
                region.setFirstColumn(range.getFirstColumn());
                region.setLastColumn(range.getLastColumn());
                mergedRegions.add(region);
            }
            result.setMergedRegions(mergedRegions);

            // 读取第一行表头（处理合并单元格）
            List<String> headerRow1 = new ArrayList<>();
            Row row1 = sheet.getRow(0);
            if (row1 != null) {
                int lastCellNum = row1.getLastCellNum();
                for (int i = 0; i < lastCellNum; i++) {
                    Cell cell = row1.getCell(i);
                    // 检查单元格是否在合并区域内
                    String value = getMergedCellValue(sheet, 0, i);
                    headerRow1.add(value != null ? value : "");
                }
            }
            result.setHeaderRow1(headerRow1);

            // 读取第二行表头
            List<String> headerRow2 = new ArrayList<>();
            Row row2 = sheet.getRow(1);
            if (row2 != null) {
                int lastCellNum = row2.getLastCellNum();
                for (int i = 0; i < lastCellNum; i++) {
                    Cell cell = row2.getCell(i);
                    String value = getCellValueAsString(cell);
                    headerRow2.add(value != null ? value : "");
                }
            }
            result.setHeaderRow2(headerRow2);

            // 设置总列数
            result.setTotalColumns(Math.max(headerRow1.size(), headerRow2.size()));

            // 查找员工编号列索引
            int employeeIdColIndex = -1;
            int nameColIndex = -1;
            for (int i = 0; i < headerRow1.size(); i++) {
                String h1 = headerRow1.get(i);
                String h2 = i < headerRow2.size() ? headerRow2.get(i) : "";
                String header = h1 + (h2.isEmpty() ? "" : "_" + h2);
                if (header.contains("员工编号") || header.contains("Staff ID") || header.contains("工号")) {
                    employeeIdColIndex = i;
                }
                if (header.contains("姓名")) {
                    nameColIndex = i;
                }
            }
            result.setEmployeeIdColumnIndex(employeeIdColIndex);
            result.setNameColumnIndex(nameColIndex);

            // 读取数据行（从第3行开始，索引为2）
            List<Map<String, String>> dataRows = new ArrayList<>();
            for (int i = 2; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Map<String, String> dataRow = new LinkedHashMap<>();
                List<String> rowValues = new ArrayList<>();

                for (int j = 0; j < result.getTotalColumns(); j++) {
                    Cell cell = row.getCell(j);
                    String value = cell != null ? getCellValueAsString(cell) : "";
                    rowValues.add(value);

                    // 使用表头作为key
                    String h1 = j < headerRow1.size() ? headerRow1.get(j) : "";
                    String h2 = j < headerRow2.size() ? headerRow2.get(j) : "";
                    String key;
                    if (!h1.isEmpty() && !h2.isEmpty()) {
                        key = h1 + "_" + h2;
                    } else if (!h1.isEmpty()) {
                        key = h1;
                    } else if (!h2.isEmpty()) {
                        key = h2;
                    } else {
                        key = "Column_" + j;
                    }
                    dataRow.put(key, value);
                }

                // 跳过空行
                if (dataRow.values().stream().allMatch(String::isEmpty)) {
                    continue;
                }

                dataRows.add(dataRow);
            }
            result.setDataRows(dataRows);

            // 默认跳过前7列（员工编号、姓名）
            result.setSkipColumns(7);
        }

        log.info("读取工资表完成，共 {} 条记录，{} 个合并区域", 
                result.getDataRows().size(), 
                result.getMergedRegions().size());
        return result;
    }

    /**
     * 获取合并单元格的值
     * 如果单元格在合并区域内，返回合并区域左上角单元格的值
     */
    private static String getMergedCellValue(Sheet sheet, int rowIndex, int colIndex) {
        // 检查是否在合并区域内
        List<CellRangeAddress> mergedAreas = sheet.getMergedRegions();
        for (CellRangeAddress range : mergedAreas) {
            if (range.isInRange(rowIndex, colIndex)) {
                // 返回合并区域左上角单元格的值
                Row row = sheet.getRow(range.getFirstRow());
                if (row != null) {
                    Cell cell = row.getCell(range.getFirstColumn());
                    return getCellValueAsString(cell);
                }
            }
        }
        // 不在合并区域内，返回单元格本身的值
        Row row = sheet.getRow(rowIndex);
        if (row != null) {
            Cell cell = row.getCell(colIndex);
            return getCellValueAsString(cell);
        }
        return "";
    }

    /**
     * 合并员工数据和工资数据（包含表格结构信息）
     *
     * @param employees    员工花名册数据
     * @param salaryTable  工资表数据（包含合并单元格信息）
     * @return 合并后的员工工资数据
     */
    public static List<EmployeeSalaryDTO> mergeDataWithTableInfo(
            List<Map<String, String>> employees,
            SalaryTableDTO salaryTable) {

        List<EmployeeSalaryDTO> result = new ArrayList<>();

        // 创建员工ID映射
        Map<String, Map<String, String>> employeeMap = new HashMap<>();
        for (Map<String, String> emp : employees) {
            String empId = findEmployeeId(emp);
            if (empId != null && !empId.isEmpty()) {
                employeeMap.put(empId, emp);
            }
        }

        // 合并数据
        int rowIndex = 0;
        for (Map<String, String> salary : salaryTable.getDataRows()) {
            String salaryId = findSalaryEmployeeId(salary);
            if (salaryId == null || salaryId.isEmpty()) {
                rowIndex++;
                continue;
            }

            Map<String, String> employee = employeeMap.get(salaryId);
            if (employee == null) {
                log.warn("未找到员工编号 {} 对应的员工信息", salaryId);
                rowIndex++;
                continue;
            }

            EmployeeSalaryDTO dto = new EmployeeSalaryDTO();
            dto.setEmployeeId(salaryId);
            dto.setName(findValue(employee, "姓名", "name"));
            dto.setEmail(findValue(employee, "邮箱", "email"));
            // 部门、职位、入职日期从工资表数据中提取
            dto.setDepartment(findValue(salary, "部门", "department"));
            dto.setPosition(findValue(salary, "职位", "岗位", "position"));
            dto.setEntryDate(findValue(salary, "入职日期", "入职时间", "entryDate"));
            dto.setIdCard(findValue(employee, "身份证", "身份证号码", "idCard"));
            dto.setPhone(findValue(employee, "手机号", "电话", "phone"));

            // 存储原始工资数据
            Map<String, Object> rawData = new HashMap<>();
            for (Map.Entry<String, String> entry : salary.entrySet()) {
                rawData.put(entry.getKey(), entry.getValue());
            }
            dto.setRawSalaryData(rawData);

            // 存储表格结构信息（用于PDF生成）
            dto.setHeaderRow1(salaryTable.getHeaderRow1());
            dto.setHeaderRow2(salaryTable.getHeaderRow2());
            dto.setMergedRegions(salaryTable.getMergedRegions());
            dto.setSkipColumns(salaryTable.getSkipColumns());
            dto.setRowIndex(rowIndex);

            // 存储员工数据行
            List<String> employeeDataRow = new ArrayList<>();
            for (int i = 0; i < salaryTable.getTotalColumns(); i++) {
                String h1 = i < salaryTable.getHeaderRow1().size() ? salaryTable.getHeaderRow1().get(i) : "";
                String h2 = i < salaryTable.getHeaderRow2().size() ? salaryTable.getHeaderRow2().get(i) : "";
                String key;
                if (!h1.isEmpty() && !h2.isEmpty()) {
                    key = h1 + "_" + h2;
                } else if (!h1.isEmpty()) {
                    key = h1;
                } else if (!h2.isEmpty()) {
                    key = h2;
                } else {
                    key = "Column_" + i;
                }
                employeeDataRow.add(salary.getOrDefault(key, ""));
            }
            dto.setEmployeeDataRow(employeeDataRow);

            result.add(dto);
            rowIndex++;
        }

        log.info("合并数据完成，共 {} 条记录", result.size());
        return result;
    }

    /**
     * 获取单元格值（字符串）
     */
    private static String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    // 避免科学计数法
                    double value = cell.getNumericCellValue();
                    if (value == (long) value) {
                        return String.valueOf((long) value);
                    } else {
                        return String.valueOf(value);
                    }
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                try {
                    return getCellValueAsString(cell.getCachedFormulaResultType() == CellType.NUMERIC
                            ? cell.getSheet().getWorkbook().getCreationHelper().createFormulaEvaluator().evaluateInCell(cell)
                            : cell);
                } catch (Exception e) {
                    return "";
                }
            default:
                return "";
        }
    }

    /**
     * 查找员工ID（花名册）
     */
    private static String findEmployeeId(Map<String, String> data) {
        for (String key : data.keySet()) {
            if (key.contains("编号") || key.contains("工号") || key.equalsIgnoreCase("employee_id")) {
                return data.get(key);
            }
        }
        return null;
    }

    /**
     * 查找员工ID（工资表）
     */
    private static String findSalaryEmployeeId(Map<String, String> data) {
        for (String key : data.keySet()) {
            if (key.contains("员工编号") || key.contains("Staff ID") || key.contains("工号")) {
                return data.get(key);
            }
        }
        return null;
    }

    /**
     * 查找值（支持多个可能的键名）
     */
    private static String findValue(Map<String, String> data, String... possibleKeys) {
        for (String key : possibleKeys) {
            for (Map.Entry<String, String> entry : data.entrySet()) {
                if (entry.getKey().contains(key) || entry.getKey().equalsIgnoreCase(key)) {
                    return entry.getValue();
                }
            }
        }
        return "";
    }
}