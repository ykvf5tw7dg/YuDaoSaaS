package com.jyc.module.labor.util;

import com.jyc.module.labor.dto.EmployeeSalaryDTO;
import com.jyc.module.labor.dto.MergedRegionDTO;
import com.lowagie.text.*;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.AccessPermission;
import org.apache.pdfbox.pdmodel.encryption.StandardProtectionPolicy;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * PDF工具类
 * 用于生成和加密工资条PDF
 * 
 * 注意：OpenPDF不支持 .ttc (TrueType Collection) 格式字体
 * 必须使用 .ttf (TrueType Font) 或 .otf (OpenType Font) 格式
 */
@Slf4j
public class PdfUtils {

    /**
     * 中文字体路径（可配置）
     * 
     * 重要：OpenPDF 不支持 .ttc 格式，只支持 .ttf 和 .otf 格式
     * .ttc 是 TrueType Collection，包含多个字体，OpenPDF 无法正确解析
     */
    private static final String[] CHINESE_FONT_PATHS = {
            // Linux - 手动安装的中文字体（推荐路径）
            "/usr/share/fonts/chinese/simhei.ttf",
            "/usr/share/fonts/chinese/SourceHanSansCN-Regular.otf",
            "/usr/share/fonts/chinese/msyh.ttf",
            "/usr/share/fonts/simhei.ttf",
            "/usr/local/share/fonts/simhei.ttf",
            "/usr/local/share/fonts/SourceHanSansCN-Regular.otf",
            "/opt/fonts/simhei.ttf",
            "/opt/fonts/SourceHanSansCN-Regular.otf",
            // Linux - Noto Sans CJK（部分安装是 .ttf 格式）
            "/usr/share/fonts/truetype/noto/NotoSansCJK-Regular.ttf",
            "/usr/share/fonts/google-noto-cjk/NotoSansCJK-Regular.ttf",
            // Linux - WenQuanYi（注意：大部分是 .ttc 格式，这里尝试可能的 .ttf 路径）
            "/usr/share/fonts/truetype/wqy/wqy-microhei.ttf",
            "/usr/share/fonts/wqy-microhei.ttf",
            // Windows - 必须使用 .ttf 格式
            "C:/Windows/Fonts/simhei.ttf",
            "C:/Windows/Fonts/msyh.ttf",
            // macOS
            "/Library/Fonts/Arial Unicode.ttf",
            "/System/Library/Fonts/Supplemental/Arial Unicode.ttf"
    };

    /**
     * 内嵌字体资源路径（从classpath加载）
     */
    private static final String[] EMBEDDED_FONT_RESOURCES = {
            "/fonts/SourceHanSansCN-Regular.otf",
            "/fonts/simhei.ttf"
    };

    /**
     * 生成工资条PDF（保留合并单元格格式）
     * 参考Python版本的实现：将Excel表格转置后生成PDF
     *
     * 关键逻辑：
     * 1. Excel表格转置：Excel的列变成PDF表格的行
     * 2. 合并映射：
     *    - Excel的列合并（横向）→ PDF表格的行合并（rowspan）
     *    - Excel的行合并（纵向）→ PDF表格的列合并（colspan）
     * 3. PdfPTable添加单元格规则：
     *    - 设置rowspan后，后续被合并的行不需要添加该列的单元格
     *    - 设置colspan后，当前行不需要添加被合并的列的单元格
     *
     * @param employee 员工工资数据（包含表格结构信息）
     * @return PDF字节数组
     */
    public static byte[] generatePayslipWithMergeInfo(EmployeeSalaryDTO employee) throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        // 创建文档
        Document document = new Document(PageSize.A4, 50, 50, 50, 50);
        PdfWriter.getInstance(document, baos);
        document.open();

        // 获取中文字体
        BaseFont chineseFont = getChineseFont();
        Font titleFont = new Font(chineseFont, 16, Font.BOLD);
        Font normalFont = new Font(chineseFont, 9, Font.NORMAL);
        Font headerFont = new Font(chineseFont, 9, Font.BOLD);

        // 添加标题
        String month = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy年MM月"));
        Paragraph title = new Paragraph(employee.getName() + " - " + month + "工资条", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(20);
        document.add(title);

        // 添加基本信息表格
        PdfPTable basicInfoTable = new PdfPTable(2);
        basicInfoTable.setWidthPercentage(100);
        basicInfoTable.setWidths(new float[]{1, 2});

        addTableRow(basicInfoTable, "员工编号", employee.getEmployeeId(), headerFont, normalFont);
        addTableRow(basicInfoTable, "姓名", employee.getName(), headerFont, normalFont);
        addTableRow(basicInfoTable, "部门", employee.getDepartment() != null ? employee.getDepartment() : "", headerFont, normalFont );
        addTableRow(basicInfoTable, "职位", employee.getPosition() != null ? employee.getPosition() : "", headerFont, normalFont);
        addTableRow(basicInfoTable, "入职日期", employee.getEntryDate() != null ? employee.getEntryDate() : "", headerFont, normalFont);

        document.add(basicInfoTable);
        document.add(new Paragraph("\n"));

        // 添加工资明细表格（使用转置格式，保留合并单元格）
        if (employee.getHeaderRow1() != null && employee.getEmployeeDataRow() != null) {
            Paragraph salaryTitle = new Paragraph("工资明细", new Font(chineseFont, 12, Font.BOLD));
            salaryTitle.setSpacingAfter(10);
            document.add(salaryTitle);

            // 获取数据
            int skipColumns = employee.getSkipColumns();
            List<String> headerRow1 = employee.getHeaderRow1();
            List<String> headerRow2 = employee.getHeaderRow2();
            List<String> dataRow = employee.getEmployeeDataRow();
            List<MergedRegionDTO> mergedRegions = employee.getMergedRegions();

            // 计算实际数据列数（跳过前skipColumns列）
            int dataColumns = Math.max(0, headerRow1.size() - skipColumns);

            // 创建表格：3列（项目1、项目2、金额）
            PdfPTable salaryTable = new PdfPTable(3);
            salaryTable.setWidthPercentage(100);
            salaryTable.setWidths(new float[]{120, 100, 80});

            // 添加表头行
            PdfPCell headerCell1 = new PdfPCell(new Phrase("项目", headerFont));
            headerCell1.setBackgroundColor(new Color(200, 200, 200));
            headerCell1.setPadding(5);
            headerCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
            salaryTable.addCell(headerCell1);

            PdfPCell headerCell2 = new PdfPCell(new Phrase("项目", headerFont));
            headerCell2.setBackgroundColor(new Color(200, 200, 200));
            headerCell2.setPadding(5);
            headerCell2.setHorizontalAlignment(Element.ALIGN_CENTER);
            salaryTable.addCell(headerCell2);

            PdfPCell headerCell3 = new PdfPCell(new Phrase("金额", headerFont));
            headerCell3.setBackgroundColor(new Color(200, 200, 200));
            headerCell3.setPadding(5);
            headerCell3.setHorizontalAlignment(Element.ALIGN_CENTER);
            salaryTable.addCell(headerCell3);

            // 计算合并信息
            // 参考Python版本的逻辑：
            // for merged_range in sheet.merged_cells.ranges:
            //     if start_row <= 2 and start_col > skip_columns:
            //         pdf_start_col = start_col - skip_columns
            //         pdf_end_col = end_col - skip_columns
            //         if end_col > start_col:  # 横向合并（Excel列合并）
            //             merge_commands.append(("SPAN", (0, pdf_start_col), (0, pdf_end_col)))
            //         if end_row > start_row:  # 纵向合并（Excel行合并）
            //             for pdf_row in range(pdf_start_col, pdf_end_col + 1):
            //                 merge_commands.append(("SPAN", (0, pdf_row), (1, pdf_row)))

            // 记录每个PDF行的合并信息
            // key: PDF行索引（从0开始，不包括表头行）
            // value: [rowspan, colspan] 用于第一列
            Map<Integer, int[]> mergeInfo = new java.util.HashMap<>();
            
            // 记录需要完全跳过的PDF行（被rowspan合并的行）
            Set<Integer> rowsToSkip = new HashSet<>();
            
            // 记录需要跳过第二列的PDF行（被colspan合并）
            Set<Integer> skipCol2 = new HashSet<>();

            if (mergedRegions != null) {
                for (MergedRegionDTO region : mergedRegions) {
                    // Python: if start_row <= 2 and start_col > skip_columns
                    // 注意：Python的row是1-based，Java是0-based
                    // Python的start_row <= 2 对应 Java的firstRow <= 1（即Excel的前两行）
                    if (region.getFirstRow() <= 1 && region.getFirstColumn() >= skipColumns) {
                        // Python: pdf_start_col = start_col - skip_columns
                        int pdfStartRow = region.getFirstColumn() - skipColumns;
                        int pdfEndRow = region.getLastColumn() - skipColumns;

                        // 处理横向合并（Excel中的列合并 → PDF中的行合并）
                        // Python: if end_col > start_col
                        if (region.isHorizontalMerge() && pdfStartRow >= 0 && pdfEndRow >= 0) {
                            int rowSpan = pdfEndRow - pdfStartRow + 1;
                            // 设置第一列的rowspan
                            mergeInfo.put(pdfStartRow, new int[]{rowSpan, 1});
                            // 记录被合并的行需要跳过
                            for (int r = pdfStartRow + 1; r <= pdfEndRow; r++) {
                                rowsToSkip.add(r);
                            }
                        }

                        // 处理纵向合并（Excel中的行合并 → PDF中的列合并）
                        // Python: if end_row > start_row
                        if (region.isVerticalMerge()) {
                            // 对于纵向合并，在PDF中合并前两列（项目列）
                            for (int pdfRow = pdfStartRow; pdfRow <= pdfEndRow; pdfRow++) {
                                if (pdfRow >= 0 && pdfRow < dataColumns) {
                                    // 设置第一列的colspan为2
                                    int[] existing = mergeInfo.get(pdfRow);
                                    if (existing != null) {
                                        existing[1] = 2;
                                    } else {
                                        mergeInfo.put(pdfRow, new int[]{1, 2});
                                    }
                                    skipCol2.add(pdfRow);
                                }
                            }
                        }
                    }
                }
            }

            // 添加数据行（转置：Excel的列变成PDF表格的行）
            for (int i = skipColumns; i < headerRow1.size(); i++) {
                int pdfRow = i - skipColumns;

                // 第一列：表头1（只有在不被rowspan合并时才添加）
                if (!rowsToSkip.contains(pdfRow)) {
                    String h1 = i < headerRow1.size() ? headerRow1.get(i) : "";
                    PdfPCell cell1 = new PdfPCell(new Phrase(h1 != null ? h1 : "", normalFont));
                    cell1.setPadding(5);
                    cell1.setBackgroundColor(new Color(240, 240, 240));
                    
                    // 应用合并
                    int[] merge = mergeInfo.get(pdfRow);
                    if (merge != null) {
                        if (merge[0] > 1) {
                            cell1.setRowspan(merge[0]);
                        }
                        if (merge[1] > 1) {
                            cell1.setColspan(merge[1]);
                        }
                    }
                    salaryTable.addCell(cell1);
                }

                // 第二列：表头2（只有在不被colspan合并时才添加）
                if (!skipCol2.contains(pdfRow)) {
                    String h2 = i < headerRow2.size() ? headerRow2.get(i) : "";
                    PdfPCell cell2 = new PdfPCell(new Phrase(h2 != null ? h2 : "", normalFont));
                    cell2.setPadding(5);
                    salaryTable.addCell(cell2);
                }

                // 第三列：金额（始终添加）
                String value = i < dataRow.size() ? dataRow.get(i) : "";
                String formattedValue = formatAmount(value);
                PdfPCell cell3 = new PdfPCell(new Phrase(formattedValue, normalFont));
                cell3.setPadding(5);
                cell3.setHorizontalAlignment(Element.ALIGN_RIGHT);
                cell3.setBackgroundColor(new Color(255, 255, 220)); // 浅黄色背景
                salaryTable.addCell(cell3);
            }

            document.add(salaryTable);
        } else {
            // 使用旧方法（不保留合并单元格格式）
            addSalaryTableWithoutMerge(document, employee, chineseFont, normalFont, headerFont);
        }

        // 添加页脚
        document.add(new Paragraph("\n"));
        Paragraph footer = new Paragraph(
                "注意事项：\n" +
                        "1. 工资条已加密，密码为您身份证号码后6位。\n" +
                        "2. 如有任何疑问，请及时与人力资源部门联系。\n" +
                        "3. 薪酬属于私人及保密信息，请勿泄露或与他人交流。",
                new Font(chineseFont, 9, Font.NORMAL)
        );
        document.add(footer);

        document.close();
        return baos.toByteArray();
    }

    /**
     * 添加工资明细表格（旧方法，不保留合并单元格格式）
     */
    private static void addSalaryTableWithoutMerge(Document document, EmployeeSalaryDTO employee,
                                                   BaseFont chineseFont, Font normalFont, Font headerFont) throws Exception {
        if (employee.getRawSalaryData() != null && !employee.getRawSalaryData().isEmpty()) {
            Paragraph salaryTitle = new Paragraph("工资明细", new Font(chineseFont, 12, Font.BOLD));
            salaryTitle.setSpacingAfter(10);
            document.add(salaryTitle);

            PdfPTable salaryTable = new PdfPTable(3);
            salaryTable.setWidthPercentage(100);
            salaryTable.setWidths(new float[]{2, 2, 1});

            // 表头
            addTableHeader(salaryTable, new String[]{"项目", "明细", "金额"}, headerFont);

            // 工资数据
            for (Map.Entry<String, Object> entry : employee.getRawSalaryData().entrySet()) {
                String key = entry.getKey();
                String value = String.valueOf(entry.getValue());

                // 跳过一些不需要显示的列
                if (key.contains("员工编号") || key.contains("Staff ID") || key.equals("Column_0") || key.equals("Column_1")) {
                    continue;
                }

                // 尝试解析金额
                String amount = formatAmount(value);

                addTableRow(salaryTable, key, "", amount, normalFont);
            }

            document.add(salaryTable);
        }
    }

    /**
     * 加密PDF
     *
     * @param pdfBytes PDF字节数组
     * @param password  密码（身份证后6位）
     * @return 加密后的PDF字节数组
     */
    public static byte[] encryptPdf(byte[] pdfBytes, String password) throws IOException {
        try (PDDocument document = PDDocument.load(pdfBytes)) {
            // 创建访问权限 - PDFBox 2.x 方式
            AccessPermission accessPermission = new AccessPermission();
            accessPermission.setCanPrint(true);
            accessPermission.setCanModify(false);
            accessPermission.setCanExtractContent(false);
            accessPermission.setCanModifyAnnotations(false);

            // 创建保护策略
            StandardProtectionPolicy protectionPolicy = new StandardProtectionPolicy(
                    password, password, accessPermission);
            protectionPolicy.setEncryptionKeyLength(128);

            // 应用保护
            document.protect(protectionPolicy);

            // 输出加密后的PDF
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            return baos.toByteArray();
        }
    }

    /**
     * 获取中文字体
     * 
     * 加载顺序：
     * 1. 从classpath加载内嵌字体（最可靠，适合Docker部署）
     * 2. 从系统路径加载字体
     * 3. 抛出异常（不再使用默认字体，因为默认字体不支持中文）
     * 
     * @return BaseFont 中文字体
     * @throws Exception 如果找不到任何可用的中文字体
     */
    private static BaseFont getChineseFont() throws Exception {
        // 1. 优先从classpath加载内嵌字体
        BaseFont embeddedFont = loadEmbeddedFont();
        if (embeddedFont != null) {
            log.info("成功加载内嵌中文字体");
            return embeddedFont;
        }
        
        // 2. 尝试加载系统中文字体
        for (String fontPath : CHINESE_FONT_PATHS) {
            try {
                File fontFile = new File(fontPath);
                if (fontFile.exists() && fontFile.canRead()) {
                    log.info("正在加载系统字体: {}", fontPath);
                    BaseFont font = BaseFont.createFont(fontPath, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                    log.info("成功加载系统中文字体: {}", fontPath);
                    return font;
                }
            } catch (Exception e) {
                log.warn("字体加载失败: {}, 错误: {}", fontPath, e.getMessage());
            }
        }

        // 3. 没有找到中文字体，抛出异常
        String errorMsg = "未找到可用的中文字体！请安装中文字体或将字体文件放入 resources/fonts/ 目录。" +
                "支持的字体格式：.ttf, .otf（不支持 .ttc 格式）";
        log.error(errorMsg);
        log.error("已尝试的系统字体路径: {}", String.join(", ", CHINESE_FONT_PATHS));
        log.error("已尝试的内嵌字体资源: {}", String.join(", ", EMBEDDED_FONT_RESOURCES));
        throw new RuntimeException(errorMsg);
    }
    
    /**
     * 从classpath加载内嵌字体
     * 
     * @return BaseFont 或 null（如果加载失败）
     */
    private static BaseFont loadEmbeddedFont() {
        for (String resourcePath : EMBEDDED_FONT_RESOURCES) {
            try (InputStream is = PdfUtils.class.getResourceAsStream(resourcePath)) {
                if (is == null) {
                    log.debug("内嵌字体资源不存在: {}", resourcePath);
                    continue;
                }
                
                // 将字体写入临时文件（OpenPDF需要文件路径）
                File tempFile = File.createTempFile("pdf-font-", getFontExtension(resourcePath));
                tempFile.deleteOnExit();
                
                Files.copy(is, tempFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                
                log.info("从classpath加载内嵌字体: {} -> {}", resourcePath, tempFile.getAbsolutePath());
                BaseFont font = BaseFont.createFont(tempFile.getAbsolutePath(), BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                log.info("成功加载内嵌字体: {}", resourcePath);
                return font;
                
            } catch (Exception e) {
                log.warn("内嵌字体加载失败: {}, 错误: {}", resourcePath, e.getMessage());
            }
        }
        return null;
    }
    
    /**
     * 获取字体文件扩展名
     */
    private static String getFontExtension(String path) {
        if (path.endsWith(".ttf")) {
            return ".ttf";
        } else if (path.endsWith(".otf")) {
            return ".otf";
        } else if (path.endsWith(".ttc")) {
            return ".ttc";
        }
        return ".ttf";
    }

    /**
     * 添加表格行（两列）
     */
    private static void addTableRow(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, labelFont));
        labelCell.setBackgroundColor(new Color(240, 240, 240));
        labelCell.setPadding(5);
        table.addCell(labelCell);

        PdfPCell valueCell = new PdfPCell(new Phrase(value != null ? value : "", valueFont));
        valueCell.setPadding(5);
        table.addCell(valueCell);
    }

    /**
     * 添加表格行（三列）
     */
    private static void addTableRow(PdfPTable table, String col1, String col2, String col3, Font font) {
        PdfPCell cell1 = new PdfPCell(new Phrase(col1 != null ? col1 : "", font));
        cell1.setPadding(5);
        table.addCell(cell1);

        PdfPCell cell2 = new PdfPCell(new Phrase(col2 != null ? col2 : "", font));
        cell2.setPadding(5);
        table.addCell(cell2);

        PdfPCell cell3 = new PdfPCell(new Phrase(col3 != null ? col3 : "", font));
        cell3.setPadding(5);
        cell3.setHorizontalAlignment(Element.ALIGN_RIGHT);
        table.addCell(cell3);
    }

    /**
     * 添加表头
     */
    private static void addTableHeader(PdfPTable table, String[] headers, Font font) {
        for (String header : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(header, font));
            cell.setBackgroundColor(new Color(200, 200, 200));
            cell.setPadding(5);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(cell);
        }
    }

    /**
     * 格式化金额
     */
    private static String formatAmount(String value) {
        if (value == null || value.isEmpty()) {
            return "";
        }

        try {
            double amount = Double.parseDouble(value);
            return String.format("%.2f", amount);
        } catch (NumberFormatException e) {
            return value;
        }
    }
}